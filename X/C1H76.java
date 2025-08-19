package X;

import java.util.ArrayDeque;
import java.util.Deque;
import rx.Subscriber;
import rx.internal.operators.NotificationLite;

/* renamed from: X.1H76, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H76<T> implements InterfaceC2356021H4j<T, T> {
    public final int a;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        return new Subscriber<Object>(subscriber) { // from class: X.1H77
            public final Deque<Object> a = new ArrayDeque();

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
                if (this.c.a == 0) {
                    subscriber.onNext(obj2);
                    return;
                }
                if (((ArrayDeque) this.a).size() == this.c.a) {
                    Subscriber subscriber2 = subscriber;
                    Object objRemoveFirst = ((ArrayDeque) this.a).removeFirst();
                    if (objRemoveFirst == NotificationLite.LIZIZ) {
                        objRemoveFirst = null;
                    }
                    subscriber2.onNext(objRemoveFirst);
                } else {
                    request(1L);
                }
                Deque<Object> deque = this.a;
                if (obj2 == null) {
                    obj2 = NotificationLite.LIZIZ;
                }
                ((ArrayDeque) deque).offerLast(obj2);
            }
        };
    }

    public C1H76(int i) {
        if (i >= 0) {
            this.a = i;
            return;
        }
        throw new IndexOutOfBoundsException("count could not be negative");
    }
}
