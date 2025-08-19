package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Executor;

/* renamed from: X.0zDA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1891450zDA implements InterfaceC1891230zCo {
    public InterfaceC1891570zDM LIZIZ;
    public InterfaceC1891430zD8 LIZJ;
    public final Executor LIZ = new SsHttpExecutor();
    public final C0HP3 LIZLLL = new C0HP3();

    public static String LIZ(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            String[] strArrSplit = th.getMessage().split("\\|");
            if (strArrSplit != null && strArrSplit.length >= 2) {
                Logger.debug();
                return strArrSplit[0];
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ima.bas127", "ghosadd", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
        return "";
    }
}
