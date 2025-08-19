package Y;

import X.C1371350lgI;
import X.C1371380lgL;
import X.C1371390lgM;
import X.C1371400lgN;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes24.dex */
public class AObjectS826S0100000_29 implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public AObjectS826S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS826S0100000_29 aObjectS826S0100000_29, Object obj, Object obj2, Object obj3) {
        ((C1371400lgN) aObjectS826S0100000_29.l0).LIZJ.LJIILLIIL((C1371380lgL) obj, ((Boolean) obj2).booleanValue(), (Exception) obj3);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS826S0100000_29 aObjectS826S0100000_29, Object obj, Object obj2, Object obj3) {
        ((C1371350lgI) aObjectS826S0100000_29.l0).LIZJ.LJIILLIIL((C1371380lgL) obj, ((Boolean) obj2).booleanValue(), (Exception) obj3);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS826S0100000_29 aObjectS826S0100000_29, Object obj, Object obj2, Object obj3) {
        ((C1371390lgM) aObjectS826S0100000_29.l0).LIZIZ.LJIILLIIL((C1371380lgL) obj, ((Boolean) obj2).booleanValue(), (Exception) obj3);
        return Unit.INSTANCE;
    }
}
