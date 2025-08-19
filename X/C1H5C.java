package X;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H5C, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H5C<T> extends Subscriber<T> implements C1H48 {
    public final Subscriber<? super T> a;
    public final boolean b;
    public final C1HAL c;
    public Observable<T> d;
    public Thread e;

    @Override // X.C1H48
    public final void call() {
        Observable<T> observable = this.d;
        this.d = null;
        this.e = ThreadMethodProxy.currentThread();
        observable.unsafeSubscribe(this);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        try {
            this.a.onCompleted();
        } finally {
            this.c.unsubscribe();
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        this.a.onNext(t2);
    }

    @Override // rx.Subscriber
    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
        this.a.setProducer(new C1H5D(this, interfaceC2355971H4e));
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        try {
            this.a.onError(th);
        } finally {
            this.c.unsubscribe();
        }
    }

    public C1H5C(Subscriber<? super T> subscriber, boolean z, C1HAL c1hal, Observable<T> observable) {
        this.a = subscriber;
        this.b = z;
        this.c = c1hal;
        this.d = observable;
    }
}
