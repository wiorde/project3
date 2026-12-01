import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int choice=0;
        double[] params=new double[2];

        while (choice!=4) {
            System.out.println("1 - Выполнить расчет");
            System.out.println("2 - Информация о программе");
            System.out.println("3 - Информация о разработчике");
            System.out.println("4 - Выход");
            System.out.print("Выберите пункт: ");
            
            choice=readInt(sc);

            if (choice==1) {
                input(sc, params);
                if (check(params)) {
                    double e=calculate(params);
                    output(e);
                } else {
                    System.out.println("Ошибка: данные некорректны");
                }
            } else if (choice==2) {
                System.out.println("Программа вычисляет кинетическую энергию тела");
            } else if (choice==3) {
                System.out.println("Разработчик: студент 2 курса");
            } else if (choice==4) {
                System.out.println("Выход");
            } else {
                System.out.println("Неверный пункт меню");
            }
        }
    }

    static void input(Scanner sc, double[] p) {
        System.out.print("Введите массу (кг): ");
        p[0]=readDouble(sc);
        System.out.print("Введите скорость (м/с): ");
        p[1]=readDouble(sc);
    }

    static boolean check(double[] p) {
        if (p[0]<=0 || p[1]<0) {
            return false;
        }
        return true;
    }

    static double calculate(double[] p) {
        return p[0]*p[1]*p[1]/2;
    }
    
    static void output(double e) {
        System.out.println("Кинетическая энергия = "+e+" Дж");
    }
    
    static int readInt(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (Exception e) {
                System.out.print("Ошибка! Введите целое число: ");
                sc.next();
            }
        }
    }
    static double readDouble(Scanner sc) {
        while (true) {
            try {
                return sc.nextDouble();
            } catch (Exception e) {
                System.out.print("Ошибка! Введите число: ");
                sc.next();
            }
        }
    }
}
