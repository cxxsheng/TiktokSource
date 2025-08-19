package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633230sUg<T> implements Observer<T> {
    public final Observer<? super T> a;
    public final AtomicReference<Disposable> b;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.a.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        this.a.onNext(t2);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        DisposableHelper.replace(this.b, disposable);
    }

    public C1633230sUg(Observer<? super T> observer, AtomicReference<Disposable> atomicReference) {
        this.a = observer;
        this.b = atomicReference;
    }
}
