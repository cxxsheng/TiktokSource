package X;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import rx.Subscriber;
import rx.internal.util.BackpressureDrainManager;

/* renamed from: X.1H7s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356891H7s<T> extends Subscriber<T> implements C1H89 {
    public final AtomicLong b;
    public final Subscriber<? super T> c;
    public final BackpressureDrainManager e;
    public final C1H48 f;
    public final C1H86 g;
    public final ConcurrentLinkedQueue<Object> a = new ConcurrentLinkedQueue<>();
    public final AtomicBoolean d = new AtomicBoolean(false);

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        if (!this.d.get()) {
            this.e.terminateAndDrain();
        }
    }

    @Override // rx.Subscriber
    public final void onStart() {
        request(Long.MAX_VALUE);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        if (!this.d.get()) {
            this.e.terminateAndDrain(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNext(T r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicLong r0 = r8.b
            r7 = 1
            if (r0 != 0) goto L14
        L5:
            java.util.concurrent.ConcurrentLinkedQueue<java.lang.Object> r0 = r8.a
            if (r9 != 0) goto Lb
            java.lang.Object r9 = rx.internal.operators.NotificationLite.LIZIZ
        Lb:
            r0.offer(r9)
            rx.internal.util.BackpressureDrainManager r0 = r8.e
            r0.drain()
            return
        L14:
            java.util.concurrent.atomic.AtomicLong r0 = r8.b
            long r4 = r0.get()
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 > 0) goto L59
            r2 = 0
            X.1H86 r0 = r8.g     // Catch: rx.exceptions.MissingBackpressureException -> L39
            boolean r0 = r0.LIZ()     // Catch: rx.exceptions.MissingBackpressureException -> L39
            if (r0 == 0) goto L4a
            java.util.concurrent.ConcurrentLinkedQueue<java.lang.Object> r0 = r8.a     // Catch: rx.exceptions.MissingBackpressureException -> L39
            java.lang.Object r1 = r0.poll()     // Catch: rx.exceptions.MissingBackpressureException -> L39
            java.util.concurrent.atomic.AtomicLong r0 = r8.b     // Catch: rx.exceptions.MissingBackpressureException -> L39
            if (r0 == 0) goto L4c
            if (r1 == 0) goto L4a
            r0.incrementAndGet()     // Catch: rx.exceptions.MissingBackpressureException -> L39
            goto L4e
        L39:
            r1 = move-exception
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.d
            boolean r0 = r0.compareAndSet(r2, r7)
            if (r0 == 0) goto L4a
            r8.unsubscribe()
            rx.Subscriber<? super T> r0 = r8.c
            r0.onError(r1)
        L4a:
            r1 = 0
            goto L4f
        L4c:
            if (r1 == 0) goto L4a
        L4e:
            r1 = 1
        L4f:
            X.1H48 r0 = r8.f
            if (r0 == 0) goto L56
            r0.call()     // Catch: java.lang.Throwable -> L66
        L56:
            if (r1 != 0) goto L59
            return
        L59:
            java.util.concurrent.atomic.AtomicLong r6 = r8.b
            r2 = 1
            long r0 = r4 - r2
            boolean r0 = r6.compareAndSet(r4, r0)
            if (r0 == 0) goto L14
            goto L5
        L66:
            r1 = move-exception
            rx.exceptions.Exceptions.throwIfFatal(r1)
            rx.internal.util.BackpressureDrainManager r0 = r8.e
            r0.terminateAndDrain(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2356891H7s.onNext(java.lang.Object):void");
    }

    public C2356891H7s(Subscriber<? super T> subscriber, Long l, C1H48 c1h48, C1H86 c1h86) {
        AtomicLong atomicLong;
        this.c = subscriber;
        if (l != null) {
            atomicLong = new AtomicLong(l.longValue());
        } else {
            atomicLong = null;
        }
        this.b = atomicLong;
        this.f = c1h48;
        this.e = new BackpressureDrainManager(this);
        this.g = c1h86;
    }
}
