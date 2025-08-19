package X;

import rx.Subscriber;

/* renamed from: X.1H40, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H40<T> extends Subscriber<T> implements C1H48 {
    public final Subscriber<? super T> a;

    @Override // X.C1H48
    public final void call() {
        onCompleted();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.a.onCompleted();
        unsubscribe();
    }

    public C1H40(C1H9I c1h9i) {
        super(c1h9i);
        this.a = c1h9i;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        this.a.onNext(t2);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.a.onError(th);
        unsubscribe();
    }
}
