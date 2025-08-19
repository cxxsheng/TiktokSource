package Y;

import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public class AObjectS4S0001000_41 implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public AObjectS4S0001000_41(int i, int i2) {
        this.$t = i2;
        this.i0 = i;
    }

    public static final Object invoke$0(AObjectS4S0001000_41 aObjectS4S0001000_41, Object obj) {
        return Long.valueOf(aObjectS4S0001000_41.i0 - ((Long) obj).longValue());
    }

    public static final Object invoke$1(AObjectS4S0001000_41 aObjectS4S0001000_41, Object obj) {
        return Long.valueOf(aObjectS4S0001000_41.i0 - ((Long) obj).longValue());
    }
}
