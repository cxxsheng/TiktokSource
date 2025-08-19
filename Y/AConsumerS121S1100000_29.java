package Y;

import X.C1358830lM6;
import io.reactivex.functions.Consumer;

/* loaded from: classes24.dex */
public class AConsumerS121S1100000_29 implements Consumer {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS121S1100000_29 aConsumerS121S1100000_29, Object obj) {
        ((C1358830lM6) aConsumerS121S1100000_29.l1).a.invoke(1, aConsumerS121S1100000_29.s0);
    }

    public static final void accept$1(AConsumerS121S1100000_29 aConsumerS121S1100000_29, Object obj) {
        ((C1358830lM6) aConsumerS121S1100000_29.l1).a.invoke(2, aConsumerS121S1100000_29.s0);
    }

    public AConsumerS121S1100000_29(C1358830lM6 c1358830lM6, String str, int i) {
        this.$t = i;
        this.l1 = c1358830lM6;
        this.s0 = str;
    }
}
