package Y;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class AFunctionS476S0100000_44 implements Function {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object apply$0(AFunctionS476S0100000_44 aFunctionS476S0100000_44, Object obj) {
        return ((Function1) aFunctionS476S0100000_44.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$1(AFunctionS476S0100000_44 aFunctionS476S0100000_44, Object obj) {
        return ((Function1) aFunctionS476S0100000_44.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$2(AFunctionS476S0100000_44 aFunctionS476S0100000_44, Object obj) {
        return ((Function1) aFunctionS476S0100000_44.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$3(AFunctionS476S0100000_44 aFunctionS476S0100000_44, Object obj) {
        return ((Function1) aFunctionS476S0100000_44.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$4(AFunctionS476S0100000_44 aFunctionS476S0100000_44, Object obj) {
        return ((Function1) aFunctionS476S0100000_44.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$5(AFunctionS476S0100000_44 aFunctionS476S0100000_44, Object obj) {
        return ((Function1) aFunctionS476S0100000_44.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$6(AFunctionS476S0100000_44 aFunctionS476S0100000_44, Object obj) {
        return ((Function1) aFunctionS476S0100000_44.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$7(AFunctionS476S0100000_44 aFunctionS476S0100000_44, Object obj) {
        return ((Function1) aFunctionS476S0100000_44.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$8(AFunctionS476S0100000_44 aFunctionS476S0100000_44, Object obj) {
        return ((Function1) aFunctionS476S0100000_44.l0).invoke(obj);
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
            default:
                return null;
        }
    }

    public AFunctionS476S0100000_44(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
