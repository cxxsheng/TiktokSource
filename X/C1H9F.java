package X;

import rx.exceptions.Exceptions;
import rx.internal.operators.NotificationLite;

/* renamed from: X.1H9F, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H9F<T> implements InterfaceC2355561H2p<T> {
    public final InterfaceC2355561H2p<? super T> a;
    public boolean b;
    public volatile boolean c;
    public C1H9L d;

    @Override // X.InterfaceC2355561H2p
    public final void onCompleted() {
        if (this.c) {
            return;
        }
        synchronized (this) {
            if (this.c) {
                return;
            }
            this.c = true;
            if (this.b) {
                C1H9L c1h9l = this.d;
                if (c1h9l == null) {
                    c1h9l = new C1H9L();
                    this.d = c1h9l;
                }
                c1h9l.LIZ(NotificationLite.LIZ);
                return;
            }
            this.b = true;
            this.a.onCompleted();
        }
    }

    public C1H9F(InterfaceC2355561H2p<? super T> interfaceC2355561H2p) {
        this.a = interfaceC2355561H2p;
    }

    @Override // X.InterfaceC2355561H2p
    public final void onError(Throwable th) throws Throwable {
        Exceptions.throwIfFatal(th);
        if (this.c) {
            return;
        }
        synchronized (this) {
            if (this.c) {
                return;
            }
            this.c = true;
            if (this.b) {
                C1H9L c1h9l = this.d;
                if (c1h9l == null) {
                    c1h9l = new C1H9L();
                    this.d = c1h9l;
                }
                c1h9l.LIZ(NotificationLite.LIZIZ(th));
                return;
            }
            this.b = true;
            this.a.onError(th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x002d, code lost:
    
        continue;
     */
    @Override // X.InterfaceC2355561H2p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNext(T r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r6.c
            if (r0 == 0) goto L5
            return
        L5:
            monitor-enter(r6)
            boolean r0 = r6.c     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto Lc
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L70
            return
        Lc:
            boolean r0 = r6.b     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L24
            X.1H9L r0 = r6.d     // Catch: java.lang.Throwable -> L70
            if (r0 != 0) goto L1b
            X.1H9L r0 = new X.1H9L     // Catch: java.lang.Throwable -> L70
            r0.<init>()     // Catch: java.lang.Throwable -> L70
            r6.d = r0     // Catch: java.lang.Throwable -> L70
        L1b:
            if (r7 != 0) goto L1f
            java.lang.Object r7 = rx.internal.operators.NotificationLite.LIZIZ     // Catch: java.lang.Throwable -> L70
        L1f:
            r0.LIZ(r7)     // Catch: java.lang.Throwable -> L70
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L70
            return
        L24:
            r5 = 1
            r6.b = r5     // Catch: java.lang.Throwable -> L70
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L70
            X.1H2p<? super T> r0 = r6.a     // Catch: java.lang.Throwable -> L67
            r0.onNext(r7)     // Catch: java.lang.Throwable -> L67
        L2d:
            monitor-enter(r6)
            X.1H9L r1 = r6.d     // Catch: java.lang.Throwable -> L64
            r4 = 0
            if (r1 != 0) goto L37
            r6.b = r4     // Catch: java.lang.Throwable -> L64
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L64
            goto L52
        L37:
            r0 = 0
            r6.d = r0     // Catch: java.lang.Throwable -> L64
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L64
            java.lang.Object[] r3 = r1.LIZ
            int r2 = r3.length
        L3e:
            if (r4 >= r2) goto L2d
            r1 = r3[r4]
            if (r1 == 0) goto L2d
            X.1H2p<? super T> r0 = r6.a     // Catch: java.lang.Throwable -> L54
            boolean r0 = rx.internal.operators.NotificationLite.LIZ(r0, r1)     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L4f
            r6.c = r5     // Catch: java.lang.Throwable -> L54
            goto L53
        L4f:
            int r4 = r4 + 1
            goto L3e
        L52:
            return
        L53:
            return
        L54:
            r0 = move-exception
            r6.c = r5
            rx.exceptions.Exceptions.throwIfFatal(r0)
            X.1H2p<? super T> r1 = r6.a
            java.lang.Throwable r0 = rx.exceptions.OnErrorThrowable.addValueAsLastCause(r0, r7)
            r1.onError(r0)
            return
        L64:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L64
            throw r0
        L67:
            r1 = move-exception
            r6.c = r5
            X.1H2p<? super T> r0 = r6.a
            rx.exceptions.Exceptions.throwOrReport(r1, r0, r7)
            return
        L70:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L70
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1H9F.onNext(java.lang.Object):void");
    }
}
