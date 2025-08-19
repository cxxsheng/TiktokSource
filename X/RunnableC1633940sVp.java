package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0sVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1633940sVp implements Disposable, Runnable {
    public CallbackRunnable _d_p;
    public final Runnable a;
    public final AbstractC1633840sVf b;
    public Thread c;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c = ThreadMethodProxy.currentThread();
        try {
            this.a.run();
        } finally {
            dispose();
            this.c = null;
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (this.c == ThreadMethodProxy.currentThread()) {
            AbstractC1633840sVf abstractC1633840sVf = this.b;
            if (abstractC1633840sVf instanceof C1633960sVr) {
                C1633960sVr c1633960sVr = (C1633960sVr) abstractC1633840sVf;
                if (!c1633960sVr.b) {
                    c1633960sVr.b = true;
                    c1633960sVr.a.shutdown();
                    return;
                }
                return;
            }
        }
        this.b.dispose();
    }

    public RunnableC1633940sVp(Runnable runnable, AbstractC1633840sVf abstractC1633840sVf) {
        this.a = runnable;
        this.b = abstractC1633840sVf;
    }
}
