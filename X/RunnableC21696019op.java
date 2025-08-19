package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19op, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21696019op implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            TTWebContext.getInstance().getSdkSharedPrefs().LJIJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.DataUploadUtils$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
            C21704119q8.LIZIZ("onConfigLoaded", e.toString());
        }
    }
}
