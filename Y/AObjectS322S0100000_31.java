package Y;

import X.C1569470qpq;
import androidx.fragment.app.Fragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class AObjectS322S0100000_31 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public AObjectS322S0100000_31(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS322S0100000_31 aObjectS322S0100000_31, Object obj) {
        ((C1569470qpq) aObjectS322S0100000_31.l0).uV((Fragment) obj);
        return null;
    }

    public static final Object invoke$1(AObjectS322S0100000_31 aObjectS322S0100000_31, Object it) {
        Function1 function1 = (Function1) aObjectS322S0100000_31.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.INSTANCE;
    }
}
