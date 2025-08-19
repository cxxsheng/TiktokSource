package X;

import rx.Subscriber;

/* renamed from: X.1H3J, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H3J {
    public static final C1H3H<?> LIZ = new InterfaceC2356021H4j<T, T>() { // from class: X.1H3H
        @Override // X.InterfaceC2214731BfQ
        public final Object call(Object obj) {
            final Subscriber subscriber = (Subscriber) obj;
            Subscriber<Object> subscriber2 = new Subscriber<Object>() { // from class: X.1H2w
                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(Object obj2) {
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    subscriber.onCompleted();
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    subscriber.onError(th);
                }
            };
            subscriber.add(subscriber2);
            return subscriber2;
        }
    };
}
