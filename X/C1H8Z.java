package X;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1H8Z, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H8Z<T, R> extends Subscriber<T> {
    public static final Object f = new Object();
    public final Subscriber<? super R> a;
    public final InterfaceC2271421Dof<R> b;
    public final AtomicReferenceArray<Object> c;
    public final AtomicInteger d;
    public boolean e;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        if (this.e) {
            return;
        }
        this.e = true;
        unsubscribe();
        this.a.onCompleted();
    }

    @Override // rx.Subscriber
    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
        super.setProducer(interfaceC2355971H4e);
        this.a.setProducer(interfaceC2355971H4e);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        if (this.e) {
            C2356161H4x.LIZ(th);
            return;
        }
        this.e = true;
        unsubscribe();
        this.a.onError(th);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) throws Throwable {
        if (this.e) {
            return;
        }
        if (this.d.get() == 0) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.c;
            int length = atomicReferenceArray.length();
            atomicReferenceArray.lazySet(0, t2);
            Object[] objArr = new Object[atomicReferenceArray.length()];
            for (int i = 0; i < length; i++) {
                objArr[i] = atomicReferenceArray.get(i);
            }
            try {
                this.a.onNext(this.b.call(objArr));
                return;
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                onError(th);
                return;
            }
        }
        request(1L);
    }

    public C1H8Z(Subscriber<? super R> subscriber, InterfaceC2271421Dof<R> interfaceC2271421Dof, int i) {
        this.a = subscriber;
        this.b = interfaceC2271421Dof;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(i + 1);
        for (int i2 = 0; i2 <= i; i2++) {
            atomicReferenceArray.lazySet(i2, f);
        }
        this.c = atomicReferenceArray;
        this.d = new AtomicInteger(i);
        request(0L);
    }
}
