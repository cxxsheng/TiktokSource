package X;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.operators.NotificationLite;

/* renamed from: X.1H7Y, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H7Y<R> implements InterfaceC2355971H4e, InterfaceC2355561H2p<R> {
    public final Subscriber<? super R> a;
    public final Queue<Object> b;
    public boolean c;
    public boolean d;
    public long e;
    public final AtomicLong f;
    public volatile InterfaceC2355971H4e g;
    public volatile boolean h;
    public Throwable i;

    @Override // X.InterfaceC2355561H2p
    public final void onCompleted() throws Throwable {
        this.h = true;
        LIZ();
    }

    public final void LIZ() throws Throwable {
        synchronized (this) {
            if (this.c) {
                this.d = true;
            } else {
                this.c = true;
                LIZIZ();
            }
        }
    }

    public final void LIZIZ() throws Throwable {
        boolean z;
        Subscriber<? super R> subscriber = this.a;
        Queue<Object> queue = this.b;
        AtomicLong atomicLong = this.f;
        long jLJI = atomicLong.get();
        while (true) {
            boolean z2 = this.h;
            boolean zIsEmpty = queue.isEmpty();
            if (!subscriber.isUnsubscribed()) {
                if (z2) {
                    Throwable th = this.i;
                    if (th != null) {
                        subscriber.onError(th);
                        return;
                    } else if (zIsEmpty) {
                        subscriber.onCompleted();
                        return;
                    }
                }
                long j = 0;
                while (j != jLJI) {
                    boolean z3 = this.h;
                    Object objPoll = queue.poll();
                    if (objPoll == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!subscriber.isUnsubscribed()) {
                        if (z3) {
                            Throwable th2 = this.i;
                            if (th2 != null) {
                                subscriber.onError(th2);
                                return;
                            } else if (z) {
                                subscriber.onCompleted();
                                return;
                            }
                        } else if (z) {
                            break;
                        }
                        if (objPoll == NotificationLite.LIZIZ) {
                            objPoll = null;
                        }
                        try {
                            subscriber.onNext(objPoll);
                            j++;
                        } catch (Throwable th3) {
                            Exceptions.throwOrReport(th3, subscriber, objPoll);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (j != 0 && jLJI != Long.MAX_VALUE) {
                    jLJI = C2355771H3k.LJI(atomicLong, j);
                }
                synchronized (this) {
                    if (!this.d) {
                        this.c = false;
                        return;
                    }
                    this.d = false;
                }
            } else {
                return;
            }
        }
    }

    @Override // X.InterfaceC2355561H2p
    public final void onError(Throwable th) throws Throwable {
        this.i = th;
        this.h = true;
        LIZ();
    }

    @Override // X.InterfaceC2355561H2p
    public final void onNext(R r) throws Throwable {
        Queue<Object> queue = this.b;
        if (r == null) {
            r = (R) NotificationLite.LIZIZ;
        }
        queue.offer(r);
        LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0027 A[PHI: r3
      0x0027: PHI (r3v1 X.1H4e) = (r3v0 X.1H4e), (r3v2 X.1H4e) binds: [B:6:0x000f, B:17:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC2355971H4e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void request(long r5) throws java.lang.Throwable {
        /*
            r4 = this;
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 < 0) goto L2e
            if (r0 == 0) goto L2d
            java.util.concurrent.atomic.AtomicLong r0 = r4.f
            X.C2355771H3k.LIZIZ(r0, r5)
            X.1H4e r3 = r4.g
            if (r3 != 0) goto L27
            java.util.concurrent.atomic.AtomicLong r2 = r4.f
            monitor-enter(r2)
            X.1H4e r3 = r4.g     // Catch: java.lang.Throwable -> L22
            if (r3 != 0) goto L20
            long r0 = r4.e     // Catch: java.lang.Throwable -> L22
            long r0 = X.C2355771H3k.LIZ(r0, r5)     // Catch: java.lang.Throwable -> L22
            r4.e = r0     // Catch: java.lang.Throwable -> L22
        L20:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            goto L25
        L22:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            throw r0
        L25:
            if (r3 == 0) goto L2a
        L27:
            r3.request(r5)
        L2a:
            r4.LIZ()
        L2d:
            return
        L2e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "n >= required but it was "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1H7Y.request(long):void");
    }

    public C1H7Y(Subscriber subscriber, Object obj) {
        Queue<Object> c1hcb;
        this.a = subscriber;
        if (C2357711HAw.LIZIZ()) {
            c1hcb = new C1HCD<>();
        } else {
            c1hcb = new C1HCB<>();
        }
        this.b = c1hcb;
        c1hcb.offer(obj == null ? NotificationLite.LIZIZ : obj);
        this.f = new AtomicLong();
    }
}
