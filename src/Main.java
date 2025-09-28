public class Main {
    public static void main(String[] args) {
        try {
            checkNumber(9);
        } catch (NegativeNumberException e) {
            System.out.println("Перехвачено исключение: " + e.getMessage());
            e.printStackTrace();
        } finally {
            {
                System.out.println("Проверка завершена");
            }
        }
    }

    public static void checkNumber(int number) throws NegativeNumberException {
        if (number < 0) {
            throw new NegativeNumberException("Число не может быть отрицательным: " + number);
        }
        System.out.println("Число корректное " + number);
    }
}