package X;

import rx.Subscriber;

/* renamed from: X.1H9I, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H9I<T> extends Subscriber<T> {
    public final C1H9F a;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.a.onCompleted();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) throws Throwable {
        this.a.onError(th);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) throws Throwable {
        this.a.onNext(t2);
    }

    public C1H9I(Subscriber<? super T> subscriber, boolean z) {
        super(subscriber, z);
        this.a = new C1H9F(subscriber);
    }
}
