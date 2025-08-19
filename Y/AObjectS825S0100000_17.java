package Y;

import X.C0T37;
import X.C0T38;
import X.C1371380lgL;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes10.dex */
public class AObjectS825S0100000_17 implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public AObjectS825S0100000_17(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS825S0100000_17 aObjectS825S0100000_17, Object obj, Object obj2, Object obj3) {
        ((C0T37) aObjectS825S0100000_17.l0).LIZIZ.LJIILLIIL((C1371380lgL) obj, ((Boolean) obj2).booleanValue(), (Exception) obj3);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS825S0100000_17 aObjectS825S0100000_17, Object obj, Object obj2, Object obj3) {
        ((C0T38) aObjectS825S0100000_17.l0).LIZ.LJIILLIIL((C1371380lgL) obj, ((Boolean) obj2).booleanValue(), (Exception) obj3);
        return Unit.INSTANCE;
    }
}
