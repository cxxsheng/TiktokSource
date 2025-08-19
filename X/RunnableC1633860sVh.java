package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.ExceptionHelper;

/* renamed from: X.0sVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1633860sVh implements Disposable, Runnable {
    public CallbackRunnable _d_p;
    public final Runnable a;
    public final AbstractC1633840sVf b;
    public volatile boolean c;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c = true;
        this.b.dispose();
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (!this.c) {
            try {
                this.a.run();
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.b.dispose();
                throw ExceptionHelper.wrapOrThrow(th);
            }
        }
    }

    public RunnableC1633860sVh(Runnable runnable, AbstractC1633840sVf abstractC1633840sVf) {
        this.a = runnable;
        this.b = abstractC1633840sVf;
    }
}
