package X;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.functions.Func0;

/* renamed from: X.1H67, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H67<T, R> extends Subscriber<T> {
    public final Subscriber<? super R> a;
    public final InterfaceC2214731BfQ<? super T, ? extends R> b;
    public final InterfaceC2214731BfQ<? super Throwable, ? extends R> c;
    public final Func0<? extends R> d;
    public final AtomicLong e = new AtomicLong();
    public final AtomicLong f = new AtomicLong();
    public final AtomicReference<InterfaceC2355971H4e> g = new AtomicReference<>();
    public long h;
    public R i;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        long j = this.h;
        if (j != 0 && this.g.get() != null) {
            C2355771H3k.LJI(this.e, j);
        }
        try {
            this.i = this.d.call();
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, this.a);
        }
        LIZ();
    }

    public final void LIZ() {
        long j;
        do {
            j = this.e.get();
            if ((j & Long.MIN_VALUE) != 0) {
                return;
            }
        } while (!this.e.compareAndSet(j, Long.MIN_VALUE | j));
        if (j != 0 || this.g.get() == null) {
            if (!this.a.isUnsubscribed()) {
                this.a.onNext(this.i);
            }
            if (!this.a.isUnsubscribed()) {
                this.a.onCompleted();
            }
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) throws Throwable {
        try {
            this.h++;
            this.a.onNext(this.b.call(t2));
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, this.a, t2);
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) throws Throwable {
        long j = this.h;
        if (j != 0 && this.g.get() != null) {
            C2355771H3k.LJI(this.e, j);
        }
        try {
            this.i = this.c.call(th);
        } catch (Throwable th2) {
            Exceptions.throwOrReport(th2, this.a, th);
        }
        LIZ();
    }

    @Override // rx.Subscriber
    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
        AtomicReference<InterfaceC2355971H4e> atomicReference = this.g;
        while (!atomicReference.compareAndSet(null, interfaceC2355971H4e)) {
            if (atomicReference.get() != null) {
                throw new IllegalStateException("Producer already set!");
            }
        }
        long andSet = this.f.getAndSet(0L);
        if (andSet != 0) {
            interfaceC2355971H4e.request(andSet);
        }
    }

    public C1H67(Subscriber<? super R> subscriber, InterfaceC2214731BfQ<? super T, ? extends R> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super Throwable, ? extends R> interfaceC2214731BfQ2, Func0<? extends R> func0) {
        this.a = subscriber;
        this.b = interfaceC2214731BfQ;
        this.c = interfaceC2214731BfQ2;
        this.d = func0;
    }
}
