package X;

import java.util.ArrayList;
import java.util.List;
import rx.Subscriber;
import rx.internal.operators.NotificationLite;

/* renamed from: X.1H9N, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H9N<T> implements InterfaceC2355561H2p<T> {
    public final Subscriber<? super T> a;
    public boolean b = true;
    public boolean c;
    public List<Object> d;
    public boolean e;

    @Override // X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.a.onCompleted();
    }

    @Override // X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        this.a.onNext(t2);
    }

    public C1H9N(Subscriber<? super T> subscriber) {
        this.a = subscriber;
    }

    public final void LIZIZ(Object obj) {
        if (!this.e) {
            synchronized (this) {
                this.b = false;
                if (this.c) {
                    if (this.d == null) {
                        this.d = new ArrayList();
                    }
                    ((ArrayList) this.d).add(obj);
                    return;
                }
                this.e = true;
            }
        }
        NotificationLite.LIZ(this.a, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:5:0x0007, B:6:0x000b, B:8:0x0011, B:10:0x0017, B:12:0x001f, B:13:0x0025), top: B:47:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            r6 = 0
            r5 = 1
            r0 = r6
            r4 = 1
        L4:
            r3 = 0
            if (r0 == 0) goto L1d
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L44
        Lb:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L44
            if (r0 == 0) goto L1d
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L44
            if (r1 == 0) goto Lb
            rx.Subscriber<? super T> r0 = r7.a     // Catch: java.lang.Throwable -> L44
            rx.internal.operators.NotificationLite.LIZ(r0, r1)     // Catch: java.lang.Throwable -> L44
            goto Lb
        L1d:
            if (r4 == 0) goto L25
            rx.Subscriber<? super T> r0 = r7.a     // Catch: java.lang.Throwable -> L44
            rx.internal.operators.NotificationLite.LIZ(r0, r8)     // Catch: java.lang.Throwable -> L44
            r4 = 0
        L25:
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L44
            java.util.List<java.lang.Object> r0 = r7.d     // Catch: java.lang.Throwable -> L37
            r7.d = r6     // Catch: java.lang.Throwable -> L37
            if (r0 != 0) goto L2d
            goto L2f
        L2d:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L37
            goto L4
        L2f:
            r7.c = r3     // Catch: java.lang.Throwable -> L37
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L33
            goto L36
        L33:
            r0 = move-exception
            r1 = r7
            goto L3a
        L36:
            return
        L37:
            r0 = move-exception
            r1 = r7
            r5 = 0
        L3a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3c
            goto L3e
        L3c:
            r0 = move-exception
            goto L3a
        L3e:
            throw r0     // Catch: java.lang.Throwable -> L3f
        L3f:
            r0 = move-exception
            if (r5 != 0) goto L43
            goto L46
        L43:
            throw r0
        L44:
            r0 = move-exception
            r1 = r7
        L46:
            monitor-enter(r1)
            r7.c = r3     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4b
            throw r0
        L4b:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1H9N.LIZ(java.lang.Object):void");
    }
}
