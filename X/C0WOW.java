package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WOW, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WOW {
    public static final void LIZ(Runnable runnable) {
        C0WOX c0wox;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        try {
            C1273370j8G.LIZ.getClass();
            if (C1273370j8G.LIZJ && (c0wox = C1273370j8G.LIZIZ) != null && c0wox.getEnable()) {
                runnable.run();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sca8.scenemanager.ut.UtilsKt", "runIfSceneSDKEnable", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
