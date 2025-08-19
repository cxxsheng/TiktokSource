package X;

import java.util.HashSet;
import java.util.Set;
import rx.Subscriber;

/* renamed from: X.1H3G, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H3G<T, U> implements InterfaceC2356021H4j<T, T> {
    public final InterfaceC2214731BfQ<? super T, ? extends U> a;

    public C1H3G(InterfaceC2214731BfQ<? super T, ? extends U> interfaceC2214731BfQ) {
        this.a = interfaceC2214731BfQ;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        return new Subscriber<Object>(subscriber) { // from class: X.1H3B
            public Set<Object> a = new HashSet();

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                this.a = null;
                subscriber.onCompleted();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                this.a = null;
                subscriber.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                if (this.a.add(this.c.a.call(obj2))) {
                    subscriber.onNext(obj2);
                } else {
                    request(1L);
                }
            }
        };
    }
}
