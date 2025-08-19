package Y;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class AFunctionS459S0100000_26 implements Function {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object apply$0(AFunctionS459S0100000_26 aFunctionS459S0100000_26, Object obj) {
        return ((Function1) aFunctionS459S0100000_26.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$1(AFunctionS459S0100000_26 aFunctionS459S0100000_26, Object obj) {
        return ((Function1) aFunctionS459S0100000_26.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$2(AFunctionS459S0100000_26 aFunctionS459S0100000_26, Object obj) {
        return ((Function1) aFunctionS459S0100000_26.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$3(AFunctionS459S0100000_26 aFunctionS459S0100000_26, Object obj) {
        return ((Function1) aFunctionS459S0100000_26.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$4(AFunctionS459S0100000_26 aFunctionS459S0100000_26, Object obj) {
        return ((Function1) aFunctionS459S0100000_26.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$5(AFunctionS459S0100000_26 aFunctionS459S0100000_26, Object obj) {
        return ((Function1) aFunctionS459S0100000_26.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$6(AFunctionS459S0100000_26 aFunctionS459S0100000_26, Object obj) {
        return ((Function1) aFunctionS459S0100000_26.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$7(AFunctionS459S0100000_26 aFunctionS459S0100000_26, Object obj) {
        return ((Function1) aFunctionS459S0100000_26.l0).invoke(obj);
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
            default:
                return null;
        }
    }

    public AFunctionS459S0100000_26(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
