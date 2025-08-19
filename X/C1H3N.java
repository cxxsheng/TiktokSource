package X;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.producers.SingleDelayedProducer;

/* renamed from: X.1H3N, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H3N {
    public static final C1H3K<Object> LIZ = new InterfaceC2356021H4j<List<T>, T>() { // from class: X.1H3K
        @Override // X.InterfaceC2214731BfQ
        public final Object call(Object obj) {
            final Subscriber subscriber = (Subscriber) obj;
            final SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(subscriber);
            Subscriber<Object> subscriber2 = new Subscriber<Object>() { // from class: X.1H31
                public boolean a;
                public List<Object> b = new LinkedList();

                @Override // rx.Subscriber
                public final void onStart() {
                    request(Long.MAX_VALUE);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    if (!this.a) {
                        this.a = true;
                        try {
                            ArrayList arrayList = new ArrayList(this.b);
                            this.b = null;
                            singleDelayedProducer.setValue(arrayList);
                        } catch (Throwable th) {
                            Exceptions.throwOrReport(th, this);
                        }
                    }
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    subscriber.onError(th);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(Object obj2) {
                    if (!this.a) {
                        ((LinkedList) this.b).add(obj2);
                    }
                }
            };
            subscriber.add(subscriber2);
            subscriber.setProducer(singleDelayedProducer);
            return subscriber2;
        }
    };
}
