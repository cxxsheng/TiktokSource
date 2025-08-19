package X;

import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1H6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356651H6u<T> implements InterfaceC2356021H4j<T, T> {
    public final C1H48 a;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        return new Subscriber<Object>(subscriber) { // from class: X.1H6v
            public final void LIZ() throws Throwable {
                try {
                    this.b.a.call();
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    C2356161H4x.LIZ(th);
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() throws Throwable {
                try {
                    subscriber.onCompleted();
                } finally {
                    LIZ();
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                subscriber.onNext(obj2);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) throws Throwable {
                try {
                    subscriber.onError(th);
                } finally {
                    LIZ();
                }
            }
        };
    }

    public C2356651H6u(C1H48 c1h48) {
        if (c1h48 != null) {
            this.a = c1h48;
            return;
        }
        throw new NullPointerException("Action can not be null");
    }
}
