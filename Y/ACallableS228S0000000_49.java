package Y;

import X.AbstractC2295951En8;
import java.util.concurrent.Callable;

/* loaded from: classes46.dex */
public class ACallableS228S0000000_49 implements Callable {
    public final int $t;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public ACallableS228S0000000_49(int i) {
        this.$t = i;
    }

    public static final Object call$0(ACallableS228S0000000_49 aCallableS228S0000000_49) {
        return Boolean.valueOf(AbstractC2295951En8.isActive());
    }

    public static final Object call$1(ACallableS228S0000000_49 aCallableS228S0000000_49) {
        return Boolean.valueOf(AbstractC2295951En8.isActive());
    }
}
