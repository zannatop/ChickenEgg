public class Main {
    public static void main(String[] args) {
        System.out.println("Спор курицы и яйца начинается!");

        GameController controller = new GameController();

        Thread eggThread = new Thread(new Runnable() {
            @Override
            public void run() {
                controller.speakEgg();
            }
        });

        Thread chickenThread = new Thread(new Runnable() {
            @Override
            public void run() {
                controller.speakChicken();
            }
        });

        eggThread.start();
        chickenThread.start();

        try {
            eggThread.join();
            chickenThread.join();
        } catch (InterruptedException e) {
            System.out.println("Программу прервали!");
        }

        System.out.println("\nСпор окончен!");
        System.out.println("Победитель: " + controller.getWinner());
    }
}

class GameController {
    private boolean eggTurn = true;
    private String last = "";

    public synchronized void speakEgg() {
        for (int i = 0; i < 5; i++) {
            while (!eggTurn) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    return;
                }
            }

            System.out.println("Яйцо");
            last = "Яйцо";
            eggTurn = false;

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                return;
            }

            notify();
        }
    }

    public synchronized void speakChicken() {
        for (int i = 0; i < 5; i++) {
            while (eggTurn) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    return;
                }
            }

            System.out.println("Курица");
            last = "Курица";
            eggTurn = true;

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                return;
            }

            notify();
        }
    }

    public String getWinner() {
        return last;
    }
}