package Y;

import X.AbstractC1268270j02;
import X.C0CYR;
import io.reactivex.functions.Function;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class AFunctionS460S0100000_27 implements Function {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object apply$1(AFunctionS460S0100000_27 aFunctionS460S0100000_27, Object obj) {
        return ((Function1) aFunctionS460S0100000_27.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$2(AFunctionS460S0100000_27 aFunctionS460S0100000_27, Object obj) {
        return ((Function1) aFunctionS460S0100000_27.l0).invoke(obj);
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
            default:
                return null;
        }
    }

    public AFunctionS460S0100000_27(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final Object apply$3(AFunctionS460S0100000_27 aFunctionS460S0100000_27, Object p0) {
        Function1 function1 = (Function1) aFunctionS460S0100000_27.l0;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return function1.invoke(p0);
    }

    public static final Object apply$4(AFunctionS460S0100000_27 aFunctionS460S0100000_27, Object p0) {
        Function1 function1 = (Function1) aFunctionS460S0100000_27.l0;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return function1.invoke(p0);
    }

    public AFunctionS460S0100000_27(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object apply$0(AFunctionS460S0100000_27 aFunctionS460S0100000_27, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((AbstractC1268270j02) aFunctionS460S0100000_27.l0).LIZ().LIZJ(Unit.INSTANCE, it);
    }

    public static final Object apply$5(AFunctionS460S0100000_27 aFunctionS460S0100000_27, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Map<String, Object> map = ((C0CYR) aFunctionS460S0100000_27.l0).LIZIZ;
        if (map != null) {
            return map.get(it);
        }
        return null;
    }
}
