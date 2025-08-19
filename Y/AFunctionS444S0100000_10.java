package Y;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class AFunctionS444S0100000_10 implements Function {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object apply$0(AFunctionS444S0100000_10 aFunctionS444S0100000_10, Object obj) {
        return ((Function1) aFunctionS444S0100000_10.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$1(AFunctionS444S0100000_10 aFunctionS444S0100000_10, Object obj) {
        return ((Function1) aFunctionS444S0100000_10.l0).invoke(obj);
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

    public AFunctionS444S0100000_10(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
