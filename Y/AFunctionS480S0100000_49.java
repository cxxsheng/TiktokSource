package Y;

import X.C2284211EMe;
import X.C2284801EOl;
import X.C2284821EOn;
import X.C288390BBy;
import io.reactivex.functions.Function;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class AFunctionS480S0100000_49 implements Function {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object apply$0(AFunctionS480S0100000_49 aFunctionS480S0100000_49, Object obj) {
        return ((Function1) aFunctionS480S0100000_49.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$1(AFunctionS480S0100000_49 aFunctionS480S0100000_49, Object obj) {
        return ((Function1) aFunctionS480S0100000_49.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$10(AFunctionS480S0100000_49 aFunctionS480S0100000_49, Object obj) {
        return ((Function1) aFunctionS480S0100000_49.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$11(AFunctionS480S0100000_49 aFunctionS480S0100000_49, Object obj) {
        return ((Function1) aFunctionS480S0100000_49.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$2(AFunctionS480S0100000_49 aFunctionS480S0100000_49, Object obj) {
        return ((Function1) aFunctionS480S0100000_49.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$6(AFunctionS480S0100000_49 aFunctionS480S0100000_49, Object obj) {
        return ((Function1) aFunctionS480S0100000_49.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$7(AFunctionS480S0100000_49 aFunctionS480S0100000_49, Object obj) {
        return ((Function1) aFunctionS480S0100000_49.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$8(AFunctionS480S0100000_49 aFunctionS480S0100000_49, Object obj) {
        return ((Function1) aFunctionS480S0100000_49.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$9(AFunctionS480S0100000_49 aFunctionS480S0100000_49, Object obj) {
        return ((Function1) aFunctionS480S0100000_49.l0).invoke(obj);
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

    public AFunctionS480S0100000_49(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final Object apply$5(AFunctionS480S0100000_49 aFunctionS480S0100000_49, Object obj) {
        List<C2284211EMe> list = (List) obj;
        if (!((C2284821EOn) aFunctionS480S0100000_49.l0).LIZ.LIZ(list)) {
            return null;
        }
        return list;
    }

    public AFunctionS480S0100000_49(C2284821EOn c2284821EOn, int i) {
        this.$t = i;
        this.l0 = c2284821EOn;
    }

    public static final Object apply$3(AFunctionS480S0100000_49 aFunctionS480S0100000_49, Object obj) {
        C2284821EOn c2284821EOn = (C2284821EOn) aFunctionS480S0100000_49.l0;
        C288390BBy c288390BBy = (C288390BBy) obj;
        c2284821EOn.getClass();
        R r = c288390BBy.LIZJ;
        if (r != 0) {
            c2284821EOn.LIZ.LIZIZ((C2284801EOl) r);
        }
        return c288390BBy.LIZIZ;
    }

    public static final Object apply$4(AFunctionS480S0100000_49 aFunctionS480S0100000_49, Object obj) {
        C2284821EOn c2284821EOn = (C2284821EOn) aFunctionS480S0100000_49.l0;
        C288390BBy c288390BBy = (C288390BBy) obj;
        c2284821EOn.getClass();
        R r = c288390BBy.LIZJ;
        if (r != 0) {
            c2284821EOn.LIZ.LIZIZ((C2284801EOl) r);
        }
        return c288390BBy.LIZIZ;
    }
}
