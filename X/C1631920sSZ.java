package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import org.reactivestreams.Subscription;

/* renamed from: X.0sSZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631920sSZ<T> implements Observer<T>, Subscription {
    public final InterfaceC1631510sRu<? super T> a;
    public Disposable b;

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        this.b.dispose();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.a.onComplete();
    }

    public C1631920sSZ(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.a = interfaceC1631510sRu;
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
        this.b = disposable;
        this.a.onSubscribe(this);
    }
}
