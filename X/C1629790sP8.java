package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sP8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629790sP8<T> implements InterfaceC1629370sOS<T>, Disposable {
    public final InterfaceC1629370sOS<? super T> a;
    public final C1629800sP9<T> b;
    public Disposable c;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() throws Throwable {
        try {
            this.b.g.run();
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            RxJavaPlugins.LIZJ(th);
        }
        this.c.dispose();
        this.c = DisposableHelper.DISPOSED;
    }

    @Override // X.InterfaceC1629370sOS
    public final void onComplete() throws Throwable {
        Disposable disposable = this.c;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (disposable == disposableHelper) {
            return;
        }
        try {
            this.b.e.run();
            this.c = disposableHelper;
            this.a.onComplete();
            try {
                this.b.f.run();
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                RxJavaPlugins.LIZJ(th);
            }
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            LIZ(th2);
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onError(Throwable th) throws Throwable {
        if (this.c == DisposableHelper.DISPOSED) {
            RxJavaPlugins.LIZJ(th);
        } else {
            LIZ(th);
        }
    }

    public final void LIZ(Throwable th) throws Throwable {
        try {
            this.b.d.accept(th);
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            th = new CompositeException(th, th2);
        }
        this.c = DisposableHelper.DISPOSED;
        this.a.onError(th);
        try {
            this.b.f.run();
        } catch (Throwable th3) {
            C19882812k3.LIZ(th3);
            RxJavaPlugins.LIZJ(th3);
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onSubscribe(Disposable disposable) throws Throwable {
        if (DisposableHelper.validate(this.c, disposable)) {
            try {
                this.b.b.accept(disposable);
                this.c = disposable;
                this.a.onSubscribe(this);
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                disposable.dispose();
                this.c = DisposableHelper.DISPOSED;
                EmptyDisposable.error(th, this.a);
            }
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onSuccess(T t2) throws Throwable {
        Disposable disposable = this.c;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (disposable == disposableHelper) {
            return;
        }
        try {
            this.b.c.accept(t2);
            this.c = disposableHelper;
            this.a.onSuccess(t2);
            try {
                this.b.f.run();
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                RxJavaPlugins.LIZJ(th);
            }
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            LIZ(th2);
        }
    }

    public C1629790sP8(InterfaceC1629370sOS<? super T> interfaceC1629370sOS, C1629800sP9<T> c1629800sP9) {
        this.a = interfaceC1629370sOS;
        this.b = c1629800sP9;
    }
}
