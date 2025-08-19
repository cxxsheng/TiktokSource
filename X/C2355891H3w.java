package X;

import rx.Subscriber;

/* renamed from: X.1H3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355891H3w extends Subscriber<Object> {
    public final /* synthetic */ Subscriber a;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.a.onCompleted();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(Object obj) {
        this.a.onNext(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2355891H3w(Subscriber subscriber, Subscriber subscriber2) {
        super(subscriber);
        this.a = subscriber2;
    }
}
