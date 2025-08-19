package X;

import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.util.concurrent.AbstractFuture;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1GFr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2333481GFr extends AbstractFuture<Void> implements Runnable {
    public CallbackRunnable _d_p;
    public final Runnable h;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.h.run();
        } catch (Throwable th) {
            LJIIL(th);
            throw Throwables.propagate(th);
        }
    }

    public RunnableC2333481GFr(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        this.h = runnable;
    }
}
