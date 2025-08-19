package X;

import rx.Subscriber;

/* renamed from: X.1H3z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355921H3z<T> extends Subscriber<T> implements InterfaceC2355911H3y<T> {
    public final C2355601H2t<T> a;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.a.onCompleted();
    }

    @Override // rx.Subscriber
    public final void onStart() {
        this.a.onStart();
    }

    public final String toString() {
        return this.a.toString();
    }

    public C2355921H3z(C2355601H2t<T> c2355601H2t) {
        this.a = c2355601H2t;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        this.a.onNext(t2);
    }

    @Override // rx.Subscriber
    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
        this.a.setProducer(interfaceC2355971H4e);
    }
}
