package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Executor;

/* renamed from: X.0IGK, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0IGK implements Executor {
    public final Queue<Runnable> a = new LinkedList();
    public Runnable b;

    public final synchronized void LIZ() {
        Runnable runnable = (Runnable) ((LinkedList) this.a).poll();
        this.b = runnable;
        if (runnable != null) {
            C0IGM.LIZ.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(final Runnable runnable) {
        ((LinkedList) this.a).offer(new Runnable() { // from class: X.0IGQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.run();
                } finally {
                    this.b.LIZ();
                }
            }
        });
        if (this.b == null) {
            LIZ();
        }
    }
}
