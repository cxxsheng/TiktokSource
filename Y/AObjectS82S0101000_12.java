package Y;

import X.C540020Kzt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public class AObjectS82S0101000_12 implements Function2 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS82S0101000_12(C540020Kzt c540020Kzt, int i, int i2) {
        this.$t = i2;
        this.l0 = c540020Kzt;
        this.i1 = i;
    }

    public static final Object invoke$0(AObjectS82S0101000_12 aObjectS82S0101000_12, Object obj, Object obj2) {
        ((C540020Kzt) aObjectS82S0101000_12.l0).LJIIJ(aObjectS82S0101000_12.i1);
        return null;
    }

    public static final Object invoke$1(AObjectS82S0101000_12 aObjectS82S0101000_12, Object obj, Object obj2) {
        ((C540020Kzt) aObjectS82S0101000_12.l0).LJIIJJI(aObjectS82S0101000_12.i1);
        return null;
    }
}
