package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sO9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629180sO9<T> implements SingleObserver<T>, Disposable {
    public final SingleObserver<? super T> a;
    public final Action b;
    public Disposable c;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) throws Throwable {
        this.a.onError(th);
        try {
            this.b.run();
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            RxJavaPlugins.LIZJ(th2);
        }
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(T t2) throws Throwable {
        this.a.onSuccess(t2);
        try {
            this.b.run();
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            RxJavaPlugins.LIZJ(th);
        }
    }

    public C1629180sO9(SingleObserver<? super T> singleObserver, Action action) {
        this.a = singleObserver;
        this.b = action;
    }
}
