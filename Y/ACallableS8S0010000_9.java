package Y;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.notification.api.PushSettingsApiManager;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* loaded from: classes2.dex */
public class ACallableS8S0010000_9 implements Callable {
    public final int $t;
    public boolean z0;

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

    public static final Object call$0(ACallableS8S0010000_9 aCallableS8S0010000_9) {
        int i;
        try {
            if (aCallableS8S0010000_9.z0) {
                i = 1;
            } else {
                i = 0;
            }
            return PushSettingsApiManager.LIZ("block_urge", i);
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.UrgeDetailMenuBottomSheet$setUrgeBlockStatus$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static final Object call$1(ACallableS8S0010000_9 aCallableS8S0010000_9) {
        int i;
        try {
            if (aCallableS8S0010000_9.z0) {
                i = 0;
            } else {
                i = 1;
            }
            return PushSettingsApiManager.LIZ("block_urge", i);
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.UrgeDetailActivity$2", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public ACallableS8S0010000_9(boolean z, int i) {
        this.$t = i;
        this.z0 = z;
    }
}
