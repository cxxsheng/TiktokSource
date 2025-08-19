package X;

import android.os.Process;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Executor;

/* renamed from: X.0iG2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class ExecutorC1239750iG2 implements Executor {
    public final Executor a;
    public final int b;

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        Executor executor = this.a;
        final int i = this.b;
        executor.execute(new Runnable(runnable, i) { // from class: X.0iG1
            public CallbackRunnable _d_p;
            public final Runnable a;
            public final int b;

            @Override // java.lang.Runnable
            public final void run() throws SecurityException, IllegalArgumentException {
                int threadPriority = Process.getThreadPriority(Process.myTid());
                int i2 = this.b;
                if (threadPriority == i2) {
                    this.a.run();
                    return;
                }
                Process.setThreadPriority(i2);
                this.a.run();
                Process.setThreadPriority(threadPriority);
            }

            {
                this.a = runnable;
                this.b = i;
            }
        });
    }

    public ExecutorC1239750iG2(int i, Executor executor) {
        this.a = executor;
        this.b = i;
    }
}
