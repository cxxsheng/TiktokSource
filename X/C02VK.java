package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.02VK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02VK implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        try {
            throw null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pla.god.cr.deadsystemexception.ViewRootImplHandlerHook$1", "ovatt1twi", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
