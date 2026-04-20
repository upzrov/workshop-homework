package org.example;

class LabTask implements Runnable {

    private final int numberToPrint;
    private final int sleepDurationMs;

    public LabTask(int numberToPrint, int sleepDurationMs) {
        this.numberToPrint = numberToPrint;
        this.sleepDurationMs = sleepDurationMs;
    }

    @Override
    public String toString() {
        return String.valueOf(numberToPrint);
    }

    @Override
    public void run() {
        try {
            // Безкінечний цикл для постійного виведення цифр
            while (true) {
                System.out.println(this.toString());

                Thread.sleep(sleepDurationMs);
            }
        } catch (InterruptedException e) {
            System.out.println("Thread " + this.toString() + "was interrupted");
            Thread.currentThread().interrupt(); // dідновлюємо статус переривання
        }
    }
}
