package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.operators.observable.ObservableZip;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0sUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633210sUe<T, R> implements Observer<T> {
    public final ObservableZip.ZipCoordinator<T, R> a;
    public final C1632780sTx<T> b;
    public volatile boolean c;
    public Throwable d;
    public final AtomicReference<Disposable> e = new AtomicReference<>();

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.c = true;
        this.a.drain();
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        DisposableHelper.setOnce(this.e, disposable);
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.d = th;
        this.c = true;
        this.a.drain();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        this.b.offer(t2);
        this.a.drain();
    }

    public C1633210sUe(ObservableZip.ZipCoordinator<T, R> zipCoordinator, int i) {
        this.a = zipCoordinator;
        this.b = new C1632780sTx<>(i);
    }
}
