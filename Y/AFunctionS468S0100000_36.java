package Y;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AFunctionS468S0100000_36 implements Function {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object apply$0(AFunctionS468S0100000_36 aFunctionS468S0100000_36, Object obj) {
        return ((Function1) aFunctionS468S0100000_36.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$1(AFunctionS468S0100000_36 aFunctionS468S0100000_36, Object obj) {
        return ((Function1) aFunctionS468S0100000_36.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$10(AFunctionS468S0100000_36 aFunctionS468S0100000_36, Object obj) {
        return ((Function1) aFunctionS468S0100000_36.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$11(AFunctionS468S0100000_36 aFunctionS468S0100000_36, Object obj) {
        return ((Function1) aFunctionS468S0100000_36.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$2(AFunctionS468S0100000_36 aFunctionS468S0100000_36, Object obj) {
        return ((Function1) aFunctionS468S0100000_36.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$3(AFunctionS468S0100000_36 aFunctionS468S0100000_36, Object obj) {
        return ((Function1) aFunctionS468S0100000_36.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$4(AFunctionS468S0100000_36 aFunctionS468S0100000_36, Object obj) {
        return ((Function1) aFunctionS468S0100000_36.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$5(AFunctionS468S0100000_36 aFunctionS468S0100000_36, Object obj) {
        return ((Function1) aFunctionS468S0100000_36.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$6(AFunctionS468S0100000_36 aFunctionS468S0100000_36, Object obj) {
        return ((Function1) aFunctionS468S0100000_36.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$7(AFunctionS468S0100000_36 aFunctionS468S0100000_36, Object obj) {
        return ((Function1) aFunctionS468S0100000_36.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$8(AFunctionS468S0100000_36 aFunctionS468S0100000_36, Object obj) {
        return ((Function1) aFunctionS468S0100000_36.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$9(AFunctionS468S0100000_36 aFunctionS468S0100000_36, Object obj) {
        return ((Function1) aFunctionS468S0100000_36.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Function
    public final /* synthetic */ Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            case 2:
                return apply$2(this, obj);
            case 3:
                return apply$3(this, obj);
            case 4:
                return apply$4(this, obj);
            case 5:
                return apply$5(this, obj);
            case 6:
                return apply$6(this, obj);
            case 7:
                return apply$7(this, obj);
            case 8:
                return apply$8(this, obj);
            case 9:
                return apply$9(this, obj);
            case 10:
                return apply$10(this, obj);
            case 11:
                return apply$11(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS468S0100000_36(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
