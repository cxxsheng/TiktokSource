package Y;

import X.C1560420qbF;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PitayaProxy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes21.dex */
public class ACallableS6S2000000_27 implements Callable {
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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS6S2000000_27 aCallableS6S2000000_27) {
        PitayaProxy.onAppLogEvent(aCallableS6S2000000_27.s0, aCallableS6S2000000_27.s1);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS6S2000000_27 aCallableS6S2000000_27) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(GeckoUtils.getContext());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("offlineX");
        String str = File.separator;
        sb.append(str);
        sb.append(aCallableS6S2000000_27.s0);
        sb.append(str);
        sb.append(aCallableS6S2000000_27.s1);
        try {
            C1560420qbF.LIZJ(new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb)));
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.GeckoUtils$2", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public ACallableS6S2000000_27(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
