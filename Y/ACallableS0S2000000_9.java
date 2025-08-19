package Y;

import X.C2268221DjV;
import X.C411840Fyd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.duet.model.DuetAwemeApi;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public class ACallableS0S2000000_9 implements Callable {
    public final int $t;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS0S2000000_9 aCallableS0S2000000_9) {
        return DuetAwemeApi.LIZ.queryDuetDetail(aCallableS0S2000000_9.s0, aCallableS0S2000000_9.s1);
    }

    public static final Object call$0(ACallableS0S2000000_9 aCallableS0S2000000_9) {
        try {
            C411840Fyd.LIZ.reportShort2LongResult(aCallableS0S2000000_9.s0, aCallableS0S2000000_9.s1);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lin.sho113", "rsho18lonres", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object call$1(ACallableS0S2000000_9 aCallableS0S2000000_9) {
        try {
            C411840Fyd.LIZ.reportShort2LongResult(aCallableS0S2000000_9.s0, aCallableS0S2000000_9.s1);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lin.sho113", "rsho18lonres", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object call$3(ACallableS0S2000000_9 aCallableS0S2000000_9) {
        return C2268221DjV.LIZ().getAccountService().queryUser(aCallableS0S2000000_9.s0, aCallableS0S2000000_9.s1);
    }

    public ACallableS0S2000000_9(String str, String str2, int i) {
        this.$t = i;
        switch (i) {
            case 0:
            case 1:
                this.s0 = str;
                this.s1 = str2;
                break;
            default:
                this.s0 = str;
                this.s1 = str2;
                break;
        }
    }
}
