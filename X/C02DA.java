package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02DA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02DA {
    public static final C02DA LIZ = new C02DA();
    public static final CopyOnWriteArrayList<String> LIZIZ = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<String> LIZJ = new CopyOnWriteArrayList<>();

    public C02DA() {
        try {
            C01Z8 c01z8 = C01Z8.LIZIZ;
            List<String> ttnetInterceptWebviewBlackList = c01z8.LIZ.getTtnetInterceptWebviewBlackList();
            List<String> ttnetInterceptWebviewWhiteList = c01z8.LIZ.getTtnetInterceptWebviewWhiteList();
            if (!C619602Nb.LIZ(ttnetInterceptWebviewWhiteList)) {
                Intrinsics.checkNotNull(ttnetInterceptWebviewWhiteList);
                if (!C619602Nb.LIZ(ttnetInterceptWebviewWhiteList)) {
                    LIZIZ.addAll(ttnetInterceptWebviewWhiteList);
                }
            }
            if (!C619602Nb.LIZ(ttnetInterceptWebviewBlackList)) {
                Intrinsics.checkNotNull(ttnetInterceptWebviewBlackList);
                if (!C619602Nb.LIZ(ttnetInterceptWebviewBlackList)) {
                    LIZJ.addAll(ttnetInterceptWebviewBlackList);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cro1.pla.we.web63", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
