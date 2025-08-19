package Y;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes17.dex */
public class AObjectS314S0100000_23 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public AObjectS314S0100000_23(Object[] objArr, int i) {
        this.$t = i;
        this.l0 = objArr;
    }

    public static final Object invoke$0(AObjectS314S0100000_23 aObjectS314S0100000_23, Object it) {
        Object[] objArr = (Object[]) aObjectS314S0100000_23.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(it, 1);
        return ((Function1) it).invoke(objArr[0]);
    }

    public static final Object invoke$1(AObjectS314S0100000_23 aObjectS314S0100000_23, Object it) {
        Object[] objArr = (Object[]) aObjectS314S0100000_23.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(it, 2);
        return ((Function2) it).invoke(objArr[0], objArr[1]);
    }

    public static final Object invoke$2(AObjectS314S0100000_23 aObjectS314S0100000_23, Object it) {
        Object[] objArr = (Object[]) aObjectS314S0100000_23.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(it, 3);
        return ((Function3) it).invoke(objArr[0], objArr[1], objArr[2]);
    }

    public static final Object invoke$3(AObjectS314S0100000_23 aObjectS314S0100000_23, Object it) {
        Object[] objArr = (Object[]) aObjectS314S0100000_23.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(it, 4);
        return ((Function4) it).invoke(objArr[0], objArr[1], objArr[2], objArr[3]);
    }

    public static final Object invoke$4(AObjectS314S0100000_23 aObjectS314S0100000_23, Object it) {
        Object[] objArr = (Object[]) aObjectS314S0100000_23.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(it, 5);
        return ((Function5) it).invoke(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
    }

    public static final Object invoke$5(AObjectS314S0100000_23 aObjectS314S0100000_23, Object it) {
        Object[] objArr = (Object[]) aObjectS314S0100000_23.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(it, 6);
        return ((Function6) it).invoke(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
    }
}
