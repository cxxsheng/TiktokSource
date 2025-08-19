package X;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.Subscriber;
import rx.internal.operators.OnSubscribeDetach;

/* renamed from: X.1H91, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H91<T> extends Subscriber<T> {
    public final AtomicReference<Subscriber<? super T>> a;
    public final AtomicReference<InterfaceC2355971H4e> b = new AtomicReference<>();
    public final AtomicLong c = new AtomicLong();

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.b.lazySet(OnSubscribeDetach.TerminatedProducer.INSTANCE);
        Subscriber<? super T> andSet = this.a.getAndSet(null);
        if (andSet != null) {
            andSet.onCompleted();
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        Subscriber<? super T> subscriber = this.a.get();
        if (subscriber != null) {
            subscriber.onNext(t2);
        }
    }

    public C1H91(Subscriber<? super T> subscriber) {
        this.a = new AtomicReference<>(subscriber);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.b.lazySet(OnSubscribeDetach.TerminatedProducer.INSTANCE);
        Subscriber<? super T> andSet = this.a.getAndSet(null);
        if (andSet != null) {
            andSet.onError(th);
        } else {
            C2356161H4x.LIZ(th);
        }
    }

    @Override // rx.Subscriber
    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
        AtomicReference<InterfaceC2355971H4e> atomicReference = this.b;
        while (!atomicReference.compareAndSet(null, interfaceC2355971H4e)) {
            if (atomicReference.get() != null) {
                if (this.b.get() == OnSubscribeDetach.TerminatedProducer.INSTANCE) {
                    return;
                } else {
                    throw new IllegalStateException("Producer already set!");
                }
            }
        }
        interfaceC2355971H4e.request(this.c.getAndSet(0L));
    }
}
