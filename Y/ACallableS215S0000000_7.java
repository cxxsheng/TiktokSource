package Y;

import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes53.dex */
public class ACallableS215S0000000_7 implements Callable {
    public final int $t;

    public static final Object call$0(ACallableS215S0000000_7 aCallableS215S0000000_7) {
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS215S0000000_7 aCallableS215S0000000_7) {
        return Unit.INSTANCE;
    }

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

    public ACallableS215S0000000_7(int i) {
        this.$t = i;
    }
}
