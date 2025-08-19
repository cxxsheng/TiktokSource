package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1252110iZy implements Runnable {
    public CallbackRunnable _d_p;
    public final long a;
    public final BlockingQueueC1276250jCu<Runnable> b;

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            Runnable runnablePoll = this.b.poll();
            if (runnablePoll != null) {
                runnablePoll.run();
            } else {
                return;
            }
        }
    }

    public RunnableC1252110iZy(long j, BlockingQueueC1276250jCu<Runnable> successor) {
        Intrinsics.checkNotNullParameter(successor, "successor");
        this.a = j;
        this.b = successor;
    }
}
