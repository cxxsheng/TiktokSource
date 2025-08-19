package X;

import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.producers.SingleDelayedProducer;

/* renamed from: X.1H3E, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H3E<T> implements InterfaceC2356021H4j<Boolean, T> {
    public final InterfaceC2214731BfQ<? super T, Boolean> a;

    public C1H3E(InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        this.a = interfaceC2214731BfQ;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        final SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(subscriber);
        Subscriber<Object> subscriber2 = new Subscriber<Object>() { // from class: X.1H38
            public boolean a;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                if (!this.a) {
                    this.a = true;
                    singleDelayedProducer.setValue(Boolean.TRUE);
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                if (!this.a) {
                    this.a = true;
                    subscriber.onError(th);
                } else {
                    C2356161H4x.LIZ(th);
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) throws Throwable {
                if (this.a) {
                    return;
                }
                try {
                    if (!this.d.a.call(obj2).booleanValue()) {
                        this.a = true;
                        singleDelayedProducer.setValue(Boolean.FALSE);
                        unsubscribe();
                    }
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, this, obj2);
                }
            }
        };
        subscriber.add(subscriber2);
        subscriber.setProducer(singleDelayedProducer);
        return subscriber2;
    }
}
