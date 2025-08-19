package Y;

import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public class AObjectS40S0000000_33 implements Function0 {
    public final int $t;

    public static final Object invoke$2(AObjectS40S0000000_33 aObjectS40S0000000_33) {
        return "LoadMoreFrameLayoutstart onDraw";
    }

    public static final Object invoke$3(AObjectS40S0000000_33 aObjectS40S0000000_33) {
        return "LoadMoreFrameLayoutend onDraw";
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS40S0000000_33 aObjectS40S0000000_33) {
        return Boolean.FALSE;
    }

    public static final Object invoke$1(AObjectS40S0000000_33 aObjectS40S0000000_33) {
        return Boolean.TRUE;
    }

    public AObjectS40S0000000_33(int i) {
        this.$t = i;
    }
}
