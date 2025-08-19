package Y;

import X.AnonymousClass1700;
import X.C0PO9;
import X.C0POA;
import X.C0Q6C;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public class AObjectS24S0000000_15 implements Function0 {
    public final int $t;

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

    public AObjectS24S0000000_15(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS24S0000000_15 aObjectS24S0000000_15) {
        return new C0PO9();
    }

    public static final Object invoke$1(AObjectS24S0000000_15 aObjectS24S0000000_15) {
        return new C0POA();
    }

    public static final Object invoke$2(AObjectS24S0000000_15 aObjectS24S0000000_15) {
        boolean z = false;
        if (AnonymousClass1700.LIZ.LJ() && ((Boolean) C0Q6C.LIZIZ.getValue(null, C0Q6C.LIZ[0])).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
