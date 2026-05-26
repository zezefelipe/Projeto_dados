import java.util.Scanner;

public class Dados {
    public static void main(String[] args) {
        String nome = "Maycon";
        String tipoConta = "corrente";
        Double saldo = 1599.99;
        int opcao = 0;

        System.out.println("*************************");
        System.out.println("\nNome do cliente: " + nome);
        System.out.println("Tipo Conta: " + tipoConta);
        System.out.println("Saldo atual: " + saldo);
        System.out.println("\n*************************");

        String menu = """
               \n*** Digite sua Opcão ***
               1- Consutar Saldo
               2- Transferir Saldo 
               3- Receber Valor
               4- Sair
                              
                """;
        Scanner leitura = new Scanner(System.in);
        while (opcao != 4){
            System.out.print(menu);
            opcao = leitura.nextInt();
            if (opcao == 1){
                System.out.print("o saldo atual é de R$ " +saldo );
            }else if (opcao == 2){
                System.out.println("qual o valor deseja transferir?");
                double valor = leitura.nextDouble();
                if (valor > saldo){
                    System.out.println("não há saldo para realizar a transferencia");
                } else {
                    saldo -= valor;
                    System.out.println("novo saldo: " + saldo);
                }
            } else if  (opcao == 3){
                 System.out.println("Valor Recebido: ");
                 double valor = leitura.nextDouble();
                 saldo += valor;
                System.out.println("novo saldo: " + saldo);
            } else if (opcao != 4){
                System.out.println("Opção Invalida");
            }

        }

    }
}
