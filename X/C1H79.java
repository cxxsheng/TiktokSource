package X;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.TimeUnit;
import rx.Scheduler;
import rx.Subscriber;

/* renamed from: X.1H79, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H79<T> implements InterfaceC2356021H4j<T, T> {
    public final long a;
    public final Scheduler b;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        return new Subscriber<Object>(subscriber) { // from class: X.1H78
            public final Deque<C20344014cF<Object>> a = new ArrayDeque();

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                LIZ(this.c.b.now());
                subscriber.onCompleted();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                subscriber.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                long jNow = this.c.b.now();
                LIZ(jNow);
                ((ArrayDeque) this.a).offerLast(new C20344014cF(jNow, obj2));
            }

            public final void LIZ(long j) {
                long j2 = j - this.c.a;
                while (!((ArrayDeque) this.a).isEmpty()) {
                    C20344014cF c20344014cF = (C20344014cF) ((ArrayDeque) this.a).getFirst();
                    if (c20344014cF.LIZ < j2) {
                        ((ArrayDeque) this.a).removeFirst();
                        subscriber.onNext(c20344014cF.LIZIZ);
                    } else {
                        return;
                    }
                }
            }
        };
    }

    public C1H79(long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.a = timeUnit.toMillis(j);
        this.b = scheduler;
    }
}
