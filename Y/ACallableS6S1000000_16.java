package Y;

import X.C2317371Fga;
import X.C953170ano;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativePausableMob;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes9.dex */
public class ACallableS6S1000000_16 implements Callable {
    public final int $t;
    public String s0;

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

    public ACallableS6S1000000_16(int i) {
        this.$t = i;
        this.s0 = "go_record";
    }

    public static final Object call$0(ACallableS6S1000000_16 aCallableS6S1000000_16) {
        C953170ano c953170anoLIZ = CreativePausableMob.LIZ();
        if (c953170anoLIZ != null) {
            c953170anoLIZ.LIZIZ(aCallableS6S1000000_16.s0);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$1(ACallableS6S1000000_16 aCallableS6S1000000_16) {
        try {
            return C2317371Fga.LIZLLL.LJ(aCallableS6S1000000_16.s0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.sca3", "lam15cha14det13", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static final Object call$2(ACallableS6S1000000_16 aCallableS6S1000000_16) {
        try {
            return C2317371Fga.LIZLLL.LJ(aCallableS6S1000000_16.s0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.avt", "lambda$fetchChallengesDetails$22", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public ACallableS6S1000000_16(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
