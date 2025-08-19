package Y;

import X.AbstractC1859050yMu;
import X.C1754790vek;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class AObjectS341S0200000_36 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS341S0200000_36 aObjectS341S0200000_36) {
        ((C1754790vek) aObjectS341S0200000_36.l0).LJLLI((AbstractC1859050yMu) aObjectS341S0200000_36.l1, "slide_left");
        return null;
    }

    public static final Object invoke$1(AObjectS341S0200000_36 aObjectS341S0200000_36) {
        ACListenerS109S0300000_36 aCListenerS109S0300000_36 = (ACListenerS109S0300000_36) aObjectS341S0200000_36.l0;
        ((C1754790vek) aCListenerS109S0300000_36.l2).LJLLI((AbstractC1859050yMu) aObjectS341S0200000_36.l1, "long_press");
        return null;
    }

    public AObjectS341S0200000_36(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
