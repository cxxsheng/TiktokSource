package X;

import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.producers.SingleDelayedProducer;

/* renamed from: X.1H3D, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H3D<T> implements InterfaceC2356021H4j<Boolean, T> {
    public final InterfaceC2214731BfQ<? super T, Boolean> a;
    public final boolean b;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        final SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(subscriber);
        Subscriber<Object> subscriber2 = new Subscriber<Object>() { // from class: X.1H39
            public boolean a;
            public boolean b;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                if (!this.b) {
                    this.b = true;
                    if (this.a) {
                        singleDelayedProducer.setValue(Boolean.FALSE);
                    } else {
                        singleDelayedProducer.setValue(Boolean.valueOf(this.e.b));
                    }
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                if (!this.b) {
                    this.b = true;
                    subscriber.onError(th);
                } else {
                    C2356161H4x.LIZ(th);
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) throws Throwable {
                if (this.b) {
                    return;
                }
                this.a = true;
                try {
                    if (this.e.a.call(obj2).booleanValue()) {
                        this.b = true;
                        singleDelayedProducer.setValue(Boolean.valueOf(true ^ this.e.b));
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

    public C1H3D(InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ, boolean z) {
        this.a = interfaceC2214731BfQ;
        this.b = z;
    }
}
