package Y;

import X.C1843710xyA;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public class AObjectS128S0000000_36 implements Function1 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public AObjectS128S0000000_36(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS128S0000000_36 aObjectS128S0000000_36, Object obj) {
        return Boolean.TRUE;
    }

    public static final Object invoke$1(AObjectS128S0000000_36 aObjectS128S0000000_36, Object obj) {
        ((C1843710xyA) obj).LIZ = true;
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS128S0000000_36 aObjectS128S0000000_36, Object obj) {
        ((C1843710xyA) obj).LIZ = true;
        return Unit.INSTANCE;
    }
}
