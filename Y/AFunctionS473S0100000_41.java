package Y;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class AFunctionS473S0100000_41 implements Function {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object apply$1(AFunctionS473S0100000_41 aFunctionS473S0100000_41, Object obj) {
        return ((Function1) aFunctionS473S0100000_41.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$2(AFunctionS473S0100000_41 aFunctionS473S0100000_41, Object obj) {
        return ((Function1) aFunctionS473S0100000_41.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$3(AFunctionS473S0100000_41 aFunctionS473S0100000_41, Object obj) {
        return ((Function1) aFunctionS473S0100000_41.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$4(AFunctionS473S0100000_41 aFunctionS473S0100000_41, Object obj) {
        return ((Function1) aFunctionS473S0100000_41.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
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
            default:
                return null;
        }
    }

    public AFunctionS473S0100000_41(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object apply$0(AFunctionS473S0100000_41 aFunctionS473S0100000_41, Object p0) {
        Function1 function1 = (Function1) aFunctionS473S0100000_41.l0;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return function1.invoke(p0);
    }

    public static final Object apply$5(AFunctionS473S0100000_41 aFunctionS473S0100000_41, Object p0) {
        Function1 function1 = (Function1) aFunctionS473S0100000_41.l0;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return function1.invoke(p0);
    }

    public static final Object apply$6(AFunctionS473S0100000_41 aFunctionS473S0100000_41, Object p0) {
        Function1 function1 = (Function1) aFunctionS473S0100000_41.l0;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return function1.invoke(p0);
    }

    public static final Object apply$7(AFunctionS473S0100000_41 aFunctionS473S0100000_41, Object p0) {
        Function1 function1 = (Function1) aFunctionS473S0100000_41.l0;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return function1.invoke(p0);
    }

    public static final Object apply$8(AFunctionS473S0100000_41 aFunctionS473S0100000_41, Object p0) {
        Function1 function1 = (Function1) aFunctionS473S0100000_41.l0;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return function1.invoke(p0);
    }

    public AFunctionS473S0100000_41(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
