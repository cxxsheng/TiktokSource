package X;

import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357071H8k implements C1H48 {
    public final /* synthetic */ Observable a;
    public final /* synthetic */ C2356971H8a b;

    @Override // X.C1H48
    public final void call() {
        this.b.f.incrementAndGet();
        Subscriber<Object> subscriber = new Subscriber<Object>() { // from class: X.1H8b
            public boolean a;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                if (!this.a) {
                    this.a = true;
                    this.c.b.a.onCompleted();
                }
            }

            @Override // rx.Subscriber
            public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                this.c.b.e.LIZJ(interfaceC2355971H4e);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj) {
                if (!this.a) {
                    this.c.b.a.onNext(obj);
                    this.c.b.e.LIZIZ(1L);
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                if (!this.a) {
                    this.a = true;
                    C2356971H8a c2356971H8a = this.c.b;
                    if (c2356971H8a.b.call(Integer.valueOf(c2356971H8a.f.get()), th).booleanValue() && !this.c.b.c.isUnsubscribed()) {
                        this.c.b.c.LIZIZ(this);
                    } else {
                        this.c.b.a.onError(th);
                    }
                }
            }
        };
        this.b.d.LIZ(subscriber);
        this.a.unsafeSubscribe(subscriber);
    }

    public C2357071H8k(C2356971H8a c2356971H8a, Observable observable) {
        this.b = c2356971H8a;
        this.a = observable;
    }
}
