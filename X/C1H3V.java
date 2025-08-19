package X;

import rx.Subscriber;

/* renamed from: X.1H3V, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H3V {
    public static final C1H3T<Object> LIZ = new InterfaceC2356021H4j<T, T>() { // from class: X.1H3T
        @Override // X.InterfaceC2214731BfQ
        public final Object call(Object obj) {
            final Subscriber subscriber = (Subscriber) obj;
            return new C1H9I(new Subscriber<Object>(subscriber) { // from class: X.1H2q
                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    subscriber.onCompleted();
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    subscriber.onError(th);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(Object obj2) {
                    subscriber.onNext(obj2);
                }
            }, true);
        }
    };
}
