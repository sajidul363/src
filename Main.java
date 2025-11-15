import java.util.Scanner;

class Main {
    public static void main(String args[]) {

        int d, a;
        int arr[] = new int[5];
        Scanner input = new Scanner(System.in);

        System.out.println("enter two number:");

        try {
            d = input.nextInt();
            a = input.nextInt();
            int result = d / a;
            System.out.println("There is no problem and the result is :" + result);

            arr[10] = 25;
            System.out.println("The value of 10th index is :" + arr[10]);

        } catch (ArithmeticException e) {

            System.out.println("You can't divide by zero! " + e);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Invalid array index! " + e);
        }

        input.close();
    }
}
