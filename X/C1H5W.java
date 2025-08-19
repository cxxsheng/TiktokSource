package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* renamed from: X.1H5W, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H5W implements Executor {
    public final Executor a;
    public final ArrayDeque<Runnable> b = new ArrayDeque<>();
    public Runnable c;

    public final synchronized void LIZ() {
        Runnable runnablePoll = this.b.poll();
        this.c = runnablePoll;
        if (runnablePoll != null) {
            this.a.execute(runnablePoll);
        }
    }

    public C1H5W(Executor executor) {
        this.a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(final Runnable runnable) {
        this.b.offer(new Runnable() { // from class: X.1H5X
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
        if (this.c == null) {
            LIZ();
        }
    }
}
