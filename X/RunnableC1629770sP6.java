package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sP6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1629770sP6 implements InterfaceC1629260sOH, Disposable, Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC1629260sOH a;
    public final Scheduler b;
    public Disposable c;
    public volatile boolean d;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.d = true;
        this.b.scheduleDirect(this);
    }

    @Override // X.InterfaceC1629260sOH
    public final void onComplete() {
        if (this.d) {
            return;
        }
        this.a.onComplete();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.dispose();
        this.c = DisposableHelper.DISPOSED;
    }

    @Override // X.InterfaceC1629260sOH
    public final void onError(Throwable th) {
        if (this.d) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.a.onError(th);
        }
    }

    @Override // X.InterfaceC1629260sOH
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.a.onSubscribe(this);
        }
    }

    public RunnableC1629770sP6(InterfaceC1629260sOH interfaceC1629260sOH, Scheduler scheduler) {
        this.a = interfaceC1629260sOH;
        this.b = scheduler;
    }
}
