package X;

import java.util.concurrent.atomic.AtomicReference;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1H4D, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H4D<T> extends Subscriber<T> implements C1H48 {
    public static final Object c = new Object();
    public final Subscriber<? super T> a;
    public final AtomicReference<Object> b = new AtomicReference<>(c);

    @Override // rx.Subscriber
    public final void onStart() {
        request(Long.MAX_VALUE);
    }

    @Override // X.C1H48
    public final void call() {
        AtomicReference<Object> atomicReference = this.b;
        Object obj = c;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != obj) {
            try {
                this.a.onNext(andSet);
            } catch (Throwable th) {
                Exceptions.throwOrReport(th, this);
            }
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        AtomicReference<Object> atomicReference = this.b;
        Object obj = c;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != obj) {
            try {
                this.a.onNext(andSet);
            } catch (Throwable th) {
                Exceptions.throwOrReport(th, this);
            }
        }
        this.a.onCompleted();
        unsubscribe();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        this.b.set(t2);
    }

    public C1H4D(C1H9I c1h9i) {
        this.a = c1h9i;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.a.onError(th);
        unsubscribe();
    }
}
