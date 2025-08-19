package X;

import rx.Subscriber;

/* renamed from: X.1H33, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H33 extends Subscriber<Object> {
    public final /* synthetic */ InterfaceC2355561H2p a;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.a.onCompleted();
    }

    public C1H33(InterfaceC2355561H2p interfaceC2355561H2p) {
        this.a = interfaceC2355561H2p;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(Object obj) {
        this.a.onNext(obj);
    }
}
