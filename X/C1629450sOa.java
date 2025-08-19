package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629450sOa<T> implements Observer<T>, Disposable {
    public final InterfaceC1629370sOS<? super T> a;
    public Disposable b;
    public T c;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b.dispose();
        this.b = DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        if (this.b == DisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.b = DisposableHelper.DISPOSED;
        T t2 = this.c;
        if (t2 != null) {
            this.c = null;
            this.a.onSuccess(t2);
        } else {
            this.a.onComplete();
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        this.c = t2;
    }

    public C1629450sOa(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        this.a = interfaceC1629370sOS;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.b = DisposableHelper.DISPOSED;
        this.c = null;
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.b, disposable)) {
            this.b = disposable;
            this.a.onSubscribe(this);
        }
    }
}
