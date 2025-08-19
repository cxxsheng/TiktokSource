package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicInteger;
import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H6U, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1H6U<T, R> extends Subscriber<T> {
    public final Subscriber<? super R> a;
    public boolean b;
    public R c;
    public final AtomicInteger d = new AtomicInteger();

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public void onCompleted() {
        if (this.b) {
            LIZ(this.c);
        } else {
            this.a.onCompleted();
        }
    }

    public C1H6U(Subscriber<? super R> subscriber) {
        this.a = subscriber;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public void onError(Throwable th) {
        this.c = null;
        this.a.onError(th);
    }

    @Override // rx.Subscriber
    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
        interfaceC2355971H4e.request(Long.MAX_VALUE);
    }

    public final void LIZIZ(Observable<? extends T> observable) {
        Subscriber<? super R> subscriber = this.a;
        subscriber.add(this);
        subscriber.setProducer(new InterfaceC2355971H4e(this) { // from class: X.1H6V
            public final C1H6U<?, ?> a;

            {
                this.a = this;
            }

            @Override // X.InterfaceC2355971H4e
            public final void request(long j) {
                C1H6U<?, ?> c1h6u = this.a;
                c1h6u.getClass();
                if (j >= 0) {
                    if (j != 0) {
                        Subscriber<? super Object> subscriber2 = c1h6u.a;
                        do {
                            int i = c1h6u.d.get();
                            if (i != 1 && i != 3 && !subscriber2.isUnsubscribed()) {
                                if (i == 2) {
                                    if (c1h6u.d.compareAndSet(2, 3)) {
                                        subscriber2.onNext(c1h6u.c);
                                        if (!subscriber2.isUnsubscribed()) {
                                            subscriber2.onCompleted();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            } else {
                                return;
                            }
                        } while (!c1h6u.d.compareAndSet(0, 1));
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("n >= 0 required but it was ");
                sb.append(j);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        });
        observable.unsafeSubscribe(this);
    }

    public final void LIZ(R r) {
        Subscriber<? super R> subscriber = this.a;
        do {
            int i = this.d.get();
            if (i != 2 && i != 3 && !subscriber.isUnsubscribed()) {
                if (i == 1) {
                    subscriber.onNext(r);
                    if (!subscriber.isUnsubscribed()) {
                        subscriber.onCompleted();
                    }
                    this.d.lazySet(3);
                    return;
                }
                this.c = r;
            } else {
                return;
            }
        } while (!this.d.compareAndSet(0, 2));
    }
}
