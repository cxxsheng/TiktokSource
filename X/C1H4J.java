package X;

import rx.Subscriber;

/* renamed from: X.1H4J, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H4J<T> extends Subscriber<T> {
    public final C1H4I<? super T> a;
    public final C1H4I<Throwable> b;
    public final C1H48 c;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.c.call();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.b.call(th);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        this.a.call(t2);
    }

    public C1H4J(C1H4I<? super T> c1h4i, C1H4I<Throwable> c1h4i2, C1H48 c1h48) {
        this.a = c1h4i;
        this.b = c1h4i2;
        this.c = c1h48;
    }
}
