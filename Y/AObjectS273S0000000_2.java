package Y;

import X.C04WQ;
import kotlin.jvm.functions.Function2;

/* loaded from: classes23.dex */
public class AObjectS273S0000000_2 implements Function2 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS273S0000000_2(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS273S0000000_2 aObjectS273S0000000_2, Object obj, Object obj2) {
        C04WQ.LJ = ((Boolean) obj).booleanValue();
        return null;
    }

    public static final Object invoke$2(AObjectS273S0000000_2 aObjectS273S0000000_2, Object obj, Object obj2) {
        C04WQ.LIZLLL = ((Boolean) obj).booleanValue();
        return null;
    }

    public static final Object invoke$1(AObjectS273S0000000_2 aObjectS273S0000000_2, Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        String str = (String) obj2;
        C04WQ.LIZJ = bool.booleanValue();
        if (bool.booleanValue()) {
            C04WQ.LIZIZ = str;
            return null;
        }
        return null;
    }
}
