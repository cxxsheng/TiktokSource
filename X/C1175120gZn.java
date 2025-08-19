package X;

import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0gZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175120gZn implements Observer<Boolean> {
    public RunnableC1175090gZk a;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Boolean bool) {
        try {
            this.a.run();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.FirstFrameObserver", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
