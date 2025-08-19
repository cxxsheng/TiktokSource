package Y;

import X.C540020Kzt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public class AObjectS84S0101000_12 implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static final Object invoke$0(AObjectS84S0101000_12 aObjectS84S0101000_12) {
        ((C540020Kzt) aObjectS84S0101000_12.l0).LJIIJJI(aObjectS84S0101000_12.i1);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS84S0101000_12 aObjectS84S0101000_12) {
        ((C540020Kzt) aObjectS84S0101000_12.l0).LJIIJ(aObjectS84S0101000_12.i1);
        return Unit.INSTANCE;
    }

    public AObjectS84S0101000_12(C540020Kzt c540020Kzt, int i, int i2) {
        this.$t = i2;
        this.l0 = c540020Kzt;
        this.i1 = i;
    }
}
