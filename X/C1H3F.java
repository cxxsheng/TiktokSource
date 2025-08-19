package X;

import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1H3F, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H3F<T> implements InterfaceC2356021H4j<T, T> {
    public final InterfaceC2214731BfQ<? super T, Boolean> a;

    public C1H3F(InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        this.a = interfaceC2214731BfQ;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        final Subscriber<T> subscriber2 = new Subscriber<T>(subscriber) { // from class: X.1H3A
            public final Subscriber<? super T> a;
            public boolean b;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                if (!this.b) {
                    this.a.onCompleted();
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                if (!this.b) {
                    this.a.onError(th);
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(T t2) throws Throwable {
                this.a.onNext(t2);
                try {
                    if (this.c.a.call(t2).booleanValue()) {
                        this.b = true;
                        this.a.onCompleted();
                        unsubscribe();
                    }
                } catch (Throwable th) {
                    this.b = true;
                    Exceptions.throwOrReport(th, this.a, t2);
                    unsubscribe();
                }
            }

            {
                this.a = subscriber;
            }
        };
        subscriber.add(subscriber2);
        subscriber.setProducer(new InterfaceC2355971H4e() { // from class: X.1H3I
            @Override // X.InterfaceC2355971H4e
            public final void request(long j) {
                request(j);
            }
        });
        return subscriber2;
    }
}
