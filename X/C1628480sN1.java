package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sN1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628480sN1 implements Observer<Object>, Disposable {
    public final Observer<? super Long> a;
    public Disposable b;
    public long c;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.a.onNext(Long.valueOf(this.c));
        this.a.onComplete();
    }

    public C1628480sN1(Observer<? super Long> observer) {
        this.a = observer;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onNext(Object obj) {
        this.c++;
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.b, disposable)) {
            this.b = disposable;
            this.a.onSubscribe(this);
        }
    }
}
