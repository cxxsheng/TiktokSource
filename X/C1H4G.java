package X;

import rx.Subscriber;

/* renamed from: X.1H4G, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H4G<T> implements InterfaceC2356021H4j<T, T> {
    public final C1H4I<? super Long> a;

    public C1H4G(C1H4I<? super Long> c1h4i) {
        this.a = c1h4i;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        final Subscriber<T> subscriber2 = new Subscriber<T>(subscriber) { // from class: X.1H2v
            public final Subscriber<? super T> a;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                this.a.onCompleted();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                this.a.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(T t2) {
                this.a.onNext(t2);
            }

            {
                this.a = subscriber;
                request(0L);
            }
        };
        subscriber.setProducer(new InterfaceC2355971H4e() { // from class: X.1H4H
            @Override // X.InterfaceC2355971H4e
            public final void request(long j) {
                this.b.a.call(Long.valueOf(j));
                request(j);
            }
        });
        subscriber.add(subscriber2);
        return subscriber2;
    }
}
