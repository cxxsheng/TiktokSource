package Y;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public class AObjectS53S0110000_8 implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS53S0110000_8 aObjectS53S0110000_8) {
        boolean z = aObjectS53S0110000_8.z1;
        Function0 function0 = (Function0) aObjectS53S0110000_8.l0;
        if (z) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS53S0110000_8 aObjectS53S0110000_8) {
        ((Function1) aObjectS53S0110000_8.l0).invoke(Boolean.valueOf(!aObjectS53S0110000_8.z1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS53S0110000_8 aObjectS53S0110000_8) {
        ((Function1) aObjectS53S0110000_8.l0).invoke(Boolean.valueOf(!aObjectS53S0110000_8.z1));
        return Unit.INSTANCE;
    }

    public AObjectS53S0110000_8(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
