package X;

import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Subscriber;
import rx.functions.Func0;
import rx.internal.operators.OperatorReplay;

/* renamed from: X.1H8L, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H8L implements Observable.OnSubscribe<Object> {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ Func0 b;

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        C1H8I c1h8i;
        Subscriber subscriber = (Subscriber) obj;
        loop0: while (true) {
            c1h8i = (C1H8I) this.a.get();
            if (c1h8i != null) {
                break;
            }
            C1H8I c1h8i2 = new C1H8I((InterfaceC2357091H8m) this.b.call());
            c1h8i2.add(new C1H9X(new C2357201H8x(c1h8i2)));
            AtomicReference atomicReference = this.a;
            while (!atomicReference.compareAndSet(c1h8i, c1h8i2)) {
                if (atomicReference.get() != c1h8i) {
                    break;
                }
            }
            c1h8i = c1h8i2;
            break loop0;
        }
        OperatorReplay.InnerProducer innerProducer = new OperatorReplay.InnerProducer(c1h8i, subscriber);
        if (!c1h8i.c) {
            synchronized (c1h8i.d) {
                if (!c1h8i.c) {
                    c1h8i.d.LIZ(innerProducer);
                    c1h8i.f++;
                }
            }
        }
        subscriber.add(innerProducer);
        c1h8i.a.replay(innerProducer);
        subscriber.setProducer(innerProducer);
    }

    public C1H8L(AtomicReference atomicReference, Func0 func0) {
        this.a = atomicReference;
        this.b = func0;
    }
}
