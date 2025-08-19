package X;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import rx.Observable;
import rx.Scheduler;
import rx.Subscriber;

/* renamed from: X.1H9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357271H9e<T> implements InterfaceC2356021H4j<Observable<T>, T> {
    public static final Object f = new Object();
    public final long a;
    public final long b;
    public final TimeUnit c;
    public final Scheduler d;
    public final int e;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        C1HAL c1halCreateWorker = this.d.createWorker();
        if (this.a == this.b) {
            final C2357261H9d c2357261H9d = new C2357261H9d(this, subscriber, c1halCreateWorker);
            c2357261H9d.add(c1halCreateWorker);
            c2357261H9d.b.LIZLLL(new C1H48() { // from class: X.1H9i
                @Override // X.C1H48
                public final void call() throws Throwable {
                    boolean z;
                    List<Object> list;
                    C2357261H9d c2357261H9d2 = c2357261H9d;
                    synchronized (c2357261H9d2.c) {
                        if (c2357261H9d2.e) {
                            if (c2357261H9d2.d == null) {
                                c2357261H9d2.d = new ArrayList();
                            }
                            c2357261H9d2.d.add(C2357271H9e.f);
                            return;
                        }
                        c2357261H9d2.e = true;
                        if (!c2357261H9d2.LIZLLL()) {
                            synchronized (c2357261H9d2.c) {
                                c2357261H9d2.e = false;
                            }
                            return;
                        }
                        do {
                            synchronized (c2357261H9d2.c) {
                                try {
                                    list = c2357261H9d2.d;
                                    if (list == null) {
                                        c2357261H9d2.e = false;
                                        try {
                                            return;
                                        } catch (Throwable th) {
                                            th = th;
                                            z = true;
                                            while (true) {
                                                try {
                                                    break;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                            }
                                            throw th;
                                        }
                                    }
                                    c2357261H9d2.d = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    z = false;
                                }
                            }
                            break;
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                th = th4;
                                if (z) {
                                    throw th;
                                }
                                synchronized (c2357261H9d2.c) {
                                    c2357261H9d2.e = false;
                                }
                            }
                        } while (c2357261H9d2.LIZ(list));
                        synchronized (c2357261H9d2.c) {
                            c2357261H9d2.e = false;
                        }
                    }
                }
            }, 0L, this.a, this.c);
            return c2357261H9d;
        }
        final C2357281H9f c2357281H9f = new C2357281H9f(this, subscriber, c1halCreateWorker);
        c2357281H9f.add(c1halCreateWorker);
        c2357281H9f.LIZ();
        C1HAL c1hal = c2357281H9f.b;
        C1H48 c1h48 = new C1H48() { // from class: X.1H9s
            @Override // X.C1H48
            public final void call() {
                c2357281H9f.LIZ();
            }
        };
        long j = this.b;
        c1hal.LIZLLL(c1h48, j, j, this.c);
        return c2357281H9f;
    }

    public C2357271H9e(long j, long j2, TimeUnit timeUnit, int i, Scheduler scheduler) {
        this.a = j;
        this.b = j2;
        this.c = timeUnit;
        this.e = i;
        this.d = scheduler;
    }
}
