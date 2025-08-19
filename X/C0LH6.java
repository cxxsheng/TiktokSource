package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0LH6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LH6 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C544080LFj a;

    public C0LH6(C544080LFj c544080LFj) {
        this.a = c544080LFj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            PopupToast popupToast = this.a.LIZLLL;
            if (popupToast != null) {
                popupToast.onDestroy();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.sha.OpenJSBShareMethod$hideLoading$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
