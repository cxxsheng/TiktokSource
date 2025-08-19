package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle;

/* renamed from: X.0sUJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633000sUJ<T> implements Observer<T> {
    public final ObservableSequenceEqualSingle.EqualCoordinator<T> a;
    public final C1632780sTx<T> b;
    public final int c;
    public volatile boolean d;
    public Throwable e;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.d = true;
        this.a.drain();
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        this.a.setDisposable(disposable, this.c);
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.e = th;
        this.d = true;
        this.a.drain();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        this.b.offer(t2);
        this.a.drain();
    }

    public C1633000sUJ(ObservableSequenceEqualSingle.EqualCoordinator<T> equalCoordinator, int i, int i2) {
        this.a = equalCoordinator;
        this.c = i;
        this.b = new C1632780sTx<>(i2);
    }
}
