package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.Setting;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.19ov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21696619ov implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = Setting.LJIIIZ;
        try {
            if (TTWebContext.LJI()) {
                AtomicBoolean atomicBoolean = Setting.LJIILIIL;
                if (atomicBoolean.get() && atomicBoolean.compareAndSet(true, false)) {
                    C21704119q8.LIZLLL("tt_webview", "notifyAppInfoGetterAvailable in setAppInfoGetter.");
                    TTWebContext.getInstance().LIZIZ.LJIIJJI.notifyAppInfoGetterAvailable();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.Setting", "notifyAppInfoBridge", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
