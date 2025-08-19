package Y;

import X.C19363210iR;
import X.C20222813xn;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.Callable;

/* loaded from: classes17.dex */
public class ACallableS220S0000000_23 implements Callable {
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

    public ACallableS220S0000000_23(int i) {
        this.$t = i;
    }

    public static final Object call$0(ACallableS220S0000000_23 aCallableS220S0000000_23) {
        C19363210iR.LIZIZ.LJIIL().LJ();
        return null;
    }

    public static final Object call$1(ACallableS220S0000000_23 aCallableS220S0000000_23) {
        EventBusWrapper.post(new C20222813xn("HOME"));
        return null;
    }
}
