package Y;

import com.bytedance.android.live.misc.LiveService$$livesdk;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import java.util.concurrent.Callable;

/* loaded from: classes25.dex */
public class ACallableS223S0000000_30 implements Callable {
    public final int $t;

    public static final Object call$0(ACallableS223S0000000_30 aCallableS223S0000000_30) {
        return LiveService$$livesdk.lambda$semisugar$$init$$0();
    }

    public static final Object call$1(ACallableS223S0000000_30 aCallableS223S0000000_30) {
        return LiveService$$livesdk.lambda$semisugar$$init$$1();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public ACallableS223S0000000_30(int i) {
        this.$t = i;
    }

    public static final Object call$2(ACallableS223S0000000_30 aCallableS223S0000000_30) {
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).startPushStreamMonitor("game");
        return null;
    }
}
