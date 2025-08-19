package Y;

import X.C441820HEb;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public class AObjectS735S0100000_10 implements Function2 {
    public final int $t;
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

    public AObjectS735S0100000_10(C441820HEb c441820HEb, int i) {
        this.$t = i;
        this.l0 = c441820HEb;
    }

    public static final Object invoke$0(AObjectS735S0100000_10 aObjectS735S0100000_10, Object obj, Object obj2) {
        ((C441820HEb) aObjectS735S0100000_10.l0).LIZJ(((Long) obj).longValue(), (String) obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS735S0100000_10 aObjectS735S0100000_10, Object obj, Object obj2) {
        ((C441820HEb) aObjectS735S0100000_10.l0).LIZJ(((Long) obj).longValue(), (String) obj2);
        return Unit.INSTANCE;
    }
}
