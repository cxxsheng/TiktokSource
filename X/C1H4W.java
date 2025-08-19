package X;

import java.util.NoSuchElementException;
import rx.Subscriber;
import rx.internal.producers.SingleProducer;

/* renamed from: X.1H4W, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H4W<T> implements InterfaceC2356021H4j<T, T> {
    public final boolean a;
    public final T b;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        final boolean z = this.a;
        final T t2 = this.b;
        Subscriber<T> subscriber2 = new Subscriber<T>(subscriber, z, t2) { // from class: X.1H4V
            public final Subscriber<? super T> a;
            public final boolean b;
            public final T c;
            public T d;
            public boolean e;
            public boolean f;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                if (!this.f) {
                    if (this.e) {
                        this.a.setProducer(new SingleProducer(this.a, this.d));
                    } else if (this.b) {
                        this.a.setProducer(new SingleProducer(this.a, this.c));
                    } else {
                        this.a.onError(new NoSuchElementException("Sequence contains no elements"));
                    }
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                if (this.f) {
                    C2356161H4x.LIZ(th);
                } else {
                    this.a.onError(th);
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(T t3) {
                if (!this.f) {
                    if (this.e) {
                        this.f = true;
                        this.a.onError(new IllegalArgumentException("Sequence contains too many elements"));
                        unsubscribe();
                    } else {
                        this.d = t3;
                        this.e = true;
                    }
                }
            }

            {
                this.a = subscriber;
                this.b = z;
                this.c = t2;
                request(2L);
            }
        };
        subscriber.add(subscriber2);
        return subscriber2;
    }

    public C1H4W(boolean z, T t2) {
        this.a = z;
        this.b = t2;
    }
}
