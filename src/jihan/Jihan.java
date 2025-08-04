package jihan;

class Jihan {

  public static void main( String... args ) {

    int len = args.length;
    int total = 0;
    int price = 0;

    if ( len == 0 ) {
      System.out.println( "コインを入れてください" );
      return;
    } else {
      for ( String str: args ) {
        System.out.print( str + " " );
      }
      System.out.println();
    }

    for ( int i = 0; i < len; i++ ) {
      try {
        int coin = Integer.parseInt( args[ i ] );
        if ( i == ( len - 1 ) ) {
          price = coin;
        } else {
          switch ( coin ) {
            case 1:
            case 5:
              System.out.println( "警告：" + coin + "円玉は使えません" );
              break;
            case 10:
            case 50:
            case 100:
            case 500:
              total += coin;
              break;
            default:
              throw new NumberFormatException();
          }
        }
      } catch( NumberFormatException e ) {
        if ( i == ( len - 1 ) ) {
          System.out.println( "エラー：" + args[ i ] + "は購入金額として適切な値ではありません" );
          e.printStackTrace();
          return;
        } else {
          System.out.println( "警告：" + args[ i ] + "は硬貨として適切な値ではありません" );
        }
      }
    }

    System.out.println( "お会計は" + price + "円になります" );
    System.out.println( "お預かりは" + total + "円になります" );
    if ( total >= price ) {
      System.out.println( ( total - price ) + "円のお釣りです。ありがとうございました。" );
    } else {
      System.out.println( "投入金額が" + ( price - total ) + "円足りません" );
    }
  }

}
