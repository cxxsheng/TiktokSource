package X;

import java.util.concurrent.atomic.AtomicLong;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1H7j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356801H7j<T> implements InterfaceC2356021H4j<T, T> {
    public final C1H4I<? super T> a;

    public C2356801H7j(C1H4I<? super T> c1h4i) {
        this.a = c1h4i;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        final AtomicLong atomicLong = new AtomicLong();
        subscriber.setProducer(new InterfaceC2355971H4e() { // from class: X.1H7o
            @Override // X.InterfaceC2355971H4e
            public final void request(long j) {
                C2355771H3k.LIZIZ(atomicLong, j);
            }
        });
        return new Subscriber<Object>(subscriber) { // from class: X.1H7k
            public boolean a;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                if (!this.a) {
                    this.a = true;
                    subscriber.onCompleted();
                }
            }

            @Override // rx.Subscriber
            public final void onStart() {
                request(Long.MAX_VALUE);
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
                if (atomicLong.get() > 0) {
                    subscriber.onNext(obj2);
                    atomicLong.decrementAndGet();
                    return;
                }
                C1H4I<? super T> c1h4i = this.d.a;
                if (c1h4i == 0) {
                    return;
                }
                try {
                    c1h4i.call(obj2);
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, this, obj2);
                }
            }
        };
    }
}
