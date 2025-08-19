package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0I1k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464010I1k implements InterfaceC464020I1l {
    public boolean LIZ;
    public final Object LIZIZ = new Object();

    public final void LIZ() {
        if (!"ActionReaper".equals(ThreadMethodProxy.currentThread().getName())) {
            synchronized (this.LIZIZ) {
                if (!this.LIZ) {
                    try {
                        Thread.sleep(1500L);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.new3.log5.app63", "otrin", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    this.LIZ = true;
                }
            }
        }
    }
}
