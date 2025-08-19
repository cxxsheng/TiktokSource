package X;

import com.google.common.util.concurrent.AbstractFuture;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: X.1GFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class ExecutorC2333551GFy implements Executor {
    public boolean a = true;
    public final /* synthetic */ Executor b;
    public final /* synthetic */ AbstractFuture c;

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        try {
            this.b.execute(new Runnable() { // from class: X.1GFz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.a = false;
                    runnable.run();
                }
            });
        } catch (RejectedExecutionException e) {
            if (this.a) {
                this.c.LJIIL(e);
            }
        }
    }

    public ExecutorC2333551GFy(Executor executor, AbstractC2333461GFp abstractC2333461GFp) {
        this.b = executor;
        this.c = abstractC2333461GFp;
    }
}
