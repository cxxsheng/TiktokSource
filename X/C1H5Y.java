package X;

import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.Subscriber;
import rx.exceptions.MissingBackpressureException;
import rx.internal.operators.NotificationLite;
import rx.internal.util.ExceptionsUtils;

/* renamed from: X.1H5Y, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H5Y<T, R> extends Subscriber<T> {
    public final Subscriber<? super R> a;
    public final InterfaceC2214731BfQ<? super T, ? extends Iterable<? extends R>> b;
    public final long c;
    public final Queue<Object> d;
    public volatile boolean h;
    public long i;
    public Iterator<? extends R> j;
    public final AtomicReference<Throwable> e = new AtomicReference<>();
    public final AtomicInteger g = new AtomicInteger();
    public final AtomicLong f = new AtomicLong();

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() throws Throwable {
        this.h = true;
        LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x000e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x000e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00a3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1H5Y.LIZIZ():void");
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) throws Throwable {
        if (ExceptionsUtils.addThrowable(this.e, th)) {
            this.h = true;
            LIZIZ();
        } else {
            C2356161H4x.LIZ(th);
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) throws Throwable {
        Queue<Object> queue = this.d;
        if (t2 == null) {
            t2 = (T) NotificationLite.LIZIZ;
        }
        if (!queue.offer(t2)) {
            unsubscribe();
            onError(new MissingBackpressureException());
        } else {
            LIZIZ();
        }
    }

    public C1H5Y(Subscriber<? super R> subscriber, InterfaceC2214731BfQ<? super T, ? extends Iterable<? extends R>> interfaceC2214731BfQ, int i) {
        this.a = subscriber;
        this.b = interfaceC2214731BfQ;
        if (i == Integer.MAX_VALUE) {
            this.c = Long.MAX_VALUE;
            this.d = new C1634290sWO(C1H6A.c);
        } else {
            this.c = i - (i >> 2);
            if (C2357711HAw.LIZIZ()) {
                this.d = new C1HB3(i);
            } else {
                this.d = new C1634330sWS(i);
            }
        }
        request(i);
    }

    public final boolean LIZ(boolean z, boolean z2, Subscriber<?> subscriber, Queue<?> queue) {
        if (subscriber.isUnsubscribed()) {
            queue.clear();
            this.j = null;
            return true;
        }
        if (z) {
            if (this.e.get() != null) {
                Throwable thTerminate = ExceptionsUtils.terminate(this.e);
                unsubscribe();
                queue.clear();
                this.j = null;
                subscriber.onError(thTerminate);
                return true;
            }
            if (z2) {
                subscriber.onCompleted();
                return true;
            }
            return false;
        }
        return false;
    }
}
