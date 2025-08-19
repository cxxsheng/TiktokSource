package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0Otu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class RunnableC638230Otu implements Runnable {
    public CallbackRunnable _d_p;
    public final Queue<Runnable> a = new ConcurrentLinkedQueue();
    public final AtomicBoolean b = new AtomicBoolean(false);

    public final boolean LIZ() {
        if (!this.b.get() && !((ConcurrentLinkedQueue) this.a).isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.b.compareAndSet(false, true)) {
            return;
        }
        while (!((ConcurrentLinkedQueue) this.a).isEmpty()) {
            try {
                ((Runnable) ((ConcurrentLinkedQueue) this.a).poll()).run();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.ttw11", "ru", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.b.set(false);
    }
}
