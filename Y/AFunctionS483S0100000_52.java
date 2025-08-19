package Y;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class AFunctionS483S0100000_52 implements Function {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object apply$0(AFunctionS483S0100000_52 aFunctionS483S0100000_52, Object obj) {
        return ((Function1) aFunctionS483S0100000_52.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$1(AFunctionS483S0100000_52 aFunctionS483S0100000_52, Object obj) {
        return ((Function1) aFunctionS483S0100000_52.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Function
    public final /* synthetic */ Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS483S0100000_52(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
