package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sTk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632650sTk implements InterfaceC1629260sOH, Disposable {
    public final InterfaceC1629260sOH a;
    public Disposable b;
    public final /* synthetic */ C1632640sTj c;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() throws Throwable {
        try {
            this.c.g.run();
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            RxJavaPlugins.LIZJ(th);
        }
        this.b.dispose();
    }

    @Override // X.InterfaceC1629260sOH
    public final void onComplete() throws Throwable {
        if (this.b == DisposableHelper.DISPOSED) {
            return;
        }
        try {
            this.c.d.run();
            this.c.e.run();
            this.a.onComplete();
            try {
                this.c.f.run();
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                RxJavaPlugins.LIZJ(th);
            }
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            this.a.onError(th2);
        }
    }

    @Override // X.InterfaceC1629260sOH
    public final void onSubscribe(Disposable disposable) throws Throwable {
        try {
            this.c.b.accept(disposable);
            if (DisposableHelper.validate(this.b, disposable)) {
                this.b = disposable;
                this.a.onSubscribe(this);
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            disposable.dispose();
            this.b = DisposableHelper.DISPOSED;
            EmptyDisposable.error(th, this.a);
        }
    }

    @Override // X.InterfaceC1629260sOH
    public final void onError(Throwable th) throws Throwable {
        if (this.b == DisposableHelper.DISPOSED) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        try {
            this.c.c.accept(th);
            this.c.e.run();
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            th = new CompositeException(th, th2);
        }
        this.a.onError(th);
        try {
            this.c.f.run();
        } catch (Throwable th3) {
            C19882812k3.LIZ(th3);
            RxJavaPlugins.LIZJ(th3);
        }
    }

    public C1632650sTk(C1632640sTj c1632640sTj, InterfaceC1629260sOH interfaceC1629260sOH) {
        this.c = c1632640sTj;
        this.a = interfaceC1629260sOH;
    }
}
