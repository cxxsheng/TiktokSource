package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0qvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1572780qvB implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1572770qvA a;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            final Object objLIZ = ((C1572760qv9) this.a.LIZ).LIZ();
            if (this.a.LIZIZ != null) {
                Worker.postMain(new Runnable() { // from class: X.0qvD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.a.getClass();
                        this.b.a.LIZIZ.LIZIZ(objLIZ);
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.NetworkWorker$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            if (this.a.LIZIZ != null) {
                Worker.postMain(new Runnable() { // from class: X.0qvC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.a.getClass();
                        this.b.a.LIZIZ.LIZ(e);
                    }
                });
            }
        }
    }

    public RunnableC1572780qvB(C1572770qvA c1572770qvA) {
        this.a = c1572770qvA;
    }
}
