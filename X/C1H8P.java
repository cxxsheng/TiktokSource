package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.operators.OperatorEagerConcatMap;

/* renamed from: X.1H8P, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H8P<T, R> extends Subscriber<T> {
    public final InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> a;
    public final int b;
    public final Subscriber<? super R> c;
    public volatile boolean e;
    public Throwable f;
    public volatile boolean g;
    public OperatorEagerConcatMap.EagerOuterProducer i;
    public final Queue<C1H8O<R>> d = new LinkedList();
    public final AtomicInteger h = new AtomicInteger();

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.e = true;
        LIZIZ();
    }

    public final void LIZ() {
        ArrayList arrayList;
        synchronized (this.d) {
            arrayList = new ArrayList(this.d);
            ((LinkedList) this.d).clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC2356081H4p) it.next()).unsubscribe();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0010 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r18 = this;
            r7 = r18
            java.util.concurrent.atomic.AtomicInteger r0 = r7.h
            int r0 = r0.getAndIncrement()
            if (r0 == 0) goto Lb
            return
        Lb:
            rx.internal.operators.OperatorEagerConcatMap$EagerOuterProducer r6 = r7.i
            rx.Subscriber<? super R> r5 = r7.c
            r8 = 1
        L10:
            boolean r0 = r7.g
            if (r0 == 0) goto L18
            r7.LIZ()
            return
        L18:
            boolean r2 = r7.e
            java.util.Queue<X.1H8O<R>> r1 = r7.d
            monitor-enter(r1)
            java.util.Queue<X.1H8O<R>> r0 = r7.d     // Catch: java.lang.Throwable -> Lbf
            java.util.LinkedList r0 = (java.util.LinkedList) r0     // Catch: java.lang.Throwable -> Lbf
            java.lang.Object r9 = r0.peek()     // Catch: java.lang.Throwable -> Lbf
            X.1H8O r9 = (X.C1H8O) r9     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lbf
            r17 = 0
            if (r9 != 0) goto L3a
            r1 = 1
        L2d:
            if (r2 == 0) goto L42
            java.lang.Throwable r0 = r7.f
            if (r0 == 0) goto L3c
            r7.LIZ()
            r5.onError(r0)
            return
        L3a:
            r1 = 0
            goto L2d
        L3c:
            if (r1 == 0) goto L44
            r5.onCompleted()
            return
        L42:
            if (r1 != 0) goto La9
        L44:
            long r15 = r6.get()
            java.util.Queue<java.lang.Object> r12 = r9.b
            r13 = 0
            r1 = 0
        L4e:
            boolean r0 = r9.c
            java.lang.Object r11 = r12.peek()
            if (r11 != 0) goto L82
            r10 = 1
        L57:
            r3 = 1
            if (r0 == 0) goto L6c
            java.lang.Throwable r0 = r9.d
            if (r0 == 0) goto L66
            r7.LIZ()
            r5.onError(r0)
            return
        L66:
            if (r10 == 0) goto L6f
            java.util.Queue<X.1H8O<R>> r10 = r7.d
            monitor-enter(r10)
            goto L84
        L6c:
            if (r10 == 0) goto L6f
            goto L94
        L6f:
            int r0 = (r15 > r1 ? 1 : (r15 == r1 ? 0 : -1))
            if (r0 == 0) goto L94
            r12.poll()
            java.lang.Object r0 = rx.internal.operators.NotificationLite.LIZIZ     // Catch: java.lang.Throwable -> Lba
            if (r11 != r0) goto L7c
            r0 = 0
            goto L7d
        L7c:
            r0 = r11
        L7d:
            r5.onNext(r0)     // Catch: java.lang.Throwable -> Lba
            long r1 = r1 + r3
            goto L4e
        L82:
            r10 = 0
            goto L57
        L84:
            java.util.Queue<X.1H8O<R>> r0 = r7.d     // Catch: java.lang.Throwable -> Lb7
            java.util.LinkedList r0 = (java.util.LinkedList) r0     // Catch: java.lang.Throwable -> Lb7
            r0.poll()     // Catch: java.lang.Throwable -> Lb7
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lb7
            r9.unsubscribe()
            r7.request(r3)
            r17 = 1
        L94:
            int r0 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r0 == 0) goto Lb3
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
            if (r0 == 0) goto La4
            X.C2355771H3k.LJI(r6, r1)
        La4:
            if (r17 != 0) goto L10
            r9.request(r1)
        La9:
            java.util.concurrent.atomic.AtomicInteger r1 = r7.h
            int r0 = -r8
            int r8 = r1.addAndGet(r0)
            if (r8 != 0) goto L10
            return
        Lb3:
            if (r17 == 0) goto La9
            goto L10
        Lb7:
            r0 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> Lb7
            throw r0
        Lba:
            r0 = move-exception
            rx.exceptions.Exceptions.throwOrReport(r0, r5, r11)
            return
        Lbf:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lbf
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1H8P.LIZIZ():void");
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.f = th;
        this.e = true;
        LIZIZ();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) throws Throwable {
        try {
            Observable<? extends R> observableCall = this.a.call(t2);
            if (this.g) {
                return;
            }
            C1H8O c1h8o = new C1H8O(this, this.b);
            synchronized (this.d) {
                if (this.g) {
                    return;
                }
                ((LinkedList) this.d).add(c1h8o);
                if (this.g) {
                    return;
                }
                observableCall.unsafeSubscribe(c1h8o);
                LIZIZ();
            }
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, this.c, t2);
        }
    }

    public C1H8P(int i, int i2, Subscriber subscriber, InterfaceC2214731BfQ interfaceC2214731BfQ) {
        long j;
        this.a = interfaceC2214731BfQ;
        this.b = i;
        this.c = subscriber;
        if (i2 == Integer.MAX_VALUE) {
            j = Long.MAX_VALUE;
        } else {
            j = i2;
        }
        request(j);
    }
}
