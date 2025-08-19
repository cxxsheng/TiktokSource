package Y;

import X.C0ET8;
import X.C0EUM;
import X.C0EV2;
import X.C0EVR;
import X.C0EVS;
import X.C0EX9;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class AObjectS75S0400000_8 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final Object invoke$0(AObjectS75S0400000_8 aObjectS75S0400000_8, Object it) {
        Function4 function4 = (Function4) aObjectS75S0400000_8.l0;
        Object obj = aObjectS75S0400000_8.l1;
        C0ET8 c0et8 = (C0ET8) aObjectS75S0400000_8.l2;
        C0EX9 c0ex9 = (C0EX9) aObjectS75S0400000_8.l3;
        Intrinsics.checkNotNullParameter(it, "it");
        return function4.invoke(obj, c0et8, c0ex9, it);
    }

    public static final Object invoke$1(AObjectS75S0400000_8 aObjectS75S0400000_8, Object obj) {
        C0EVR c0evr = (C0EVR) aObjectS75S0400000_8.l0;
        C0ET8<? extends Object> c0et8 = (C0ET8) aObjectS75S0400000_8.l1;
        C0EX9 c0ex9 = (C0EX9) aObjectS75S0400000_8.l2;
        C0EV2 c0ev2 = (C0EV2) aObjectS75S0400000_8.l3;
        C0EV2 it = (C0EV2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object objLIZ = c0evr.LIZ.LIZ(c0et8, c0ex9, c0ev2);
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type io.github.alexzhirkevich.compottie.internal.layers.Layer");
        return c0evr.LIZJ((C0EUM) objLIZ, c0evr.LIZIZ.LIZ(c0et8, c0ex9, c0ev2), it);
    }

    public static final Object invoke$2(AObjectS75S0400000_8 aObjectS75S0400000_8, Object obj) {
        C0EVS c0evs = (C0EVS) aObjectS75S0400000_8.l0;
        C0ET8<? extends Object> c0et8 = (C0ET8) aObjectS75S0400000_8.l1;
        C0EX9 c0ex9 = (C0EX9) aObjectS75S0400000_8.l2;
        C0EV2 c0ev2 = (C0EV2) aObjectS75S0400000_8.l3;
        C0EV2 it = (C0EV2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object objLIZ = c0evs.LIZ.LIZ(c0et8, c0ex9, c0ev2);
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type io.github.alexzhirkevich.compottie.internal.layers.Layer");
        return c0evs.LIZJ((C0EUM) objLIZ, c0evs.LIZIZ.LIZ(c0et8, c0ex9, c0ev2), it);
    }

    public AObjectS75S0400000_8(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
