package X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.producers.SingleDelayedProducer;

/* renamed from: X.1H3L, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H3L<T> implements InterfaceC2356021H4j<List<T>, T> {
    public static final C20301614Pb c = new Comparator<Object>() { // from class: X.14Pb
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    };
    public final Comparator<? super T> a;
    public final int b;

    public C1H3L(int i) {
        this.a = c;
        this.b = i;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        final SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(subscriber);
        Subscriber<Object> subscriber2 = new Subscriber<Object>() { // from class: X.1H32
            public List<Object> a;
            public boolean b;

            @Override // rx.Subscriber
            public final void onStart() {
                request(Long.MAX_VALUE);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                if (!this.b) {
                    this.b = true;
                    List<Object> list = this.a;
                    this.a = null;
                    try {
                        Collections.sort(list, this.e.a);
                        singleDelayedProducer.setValue(list);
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
                if (!this.b) {
                    ((ArrayList) this.a).add(obj2);
                }
            }

            {
                this.a = new ArrayList(this.e.b);
            }
        };
        subscriber.add(subscriber2);
        subscriber.setProducer(singleDelayedProducer);
        return subscriber2;
    }

    public C1H3L(final InterfaceC1358280lLD<? super T, ? super T, Integer> interfaceC1358280lLD, int i) {
        this.b = i;
        this.a = new Comparator<T>() { // from class: X.1H3M
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ((Integer) interfaceC1358280lLD.call(t2, t3)).intValue();
            }
        };
    }
}
