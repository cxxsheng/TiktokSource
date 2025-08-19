package X;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicReference;
import rx.Scheduler;
import rx.internal.util.RxThreadFactory;

/* renamed from: X.1HAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357551HAg extends Scheduler implements InterfaceC2357691HAu {
    public static final int c;
    public static final C2357661HAr d;
    public static final C2357591HAk e;
    public final ThreadFactory a;
    public final AtomicReference<C2357591HAk> b = new AtomicReference<>(e);

    static {
        int iIntValue = Integer.getInteger("rx.scheduler.max-computation-threads", 0).intValue();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iIntValue <= 0 || iIntValue > iAvailableProcessors) {
            iIntValue = iAvailableProcessors;
        }
        c = iIntValue;
        C2357661HAr c2357661HAr = new C2357661HAr(RxThreadFactory.NONE);
        d = c2357661HAr;
        c2357661HAr.unsubscribe();
        e = new C2357591HAk(null, 0);
    }

    @Override // rx.Scheduler
    public final C1HAL createWorker() {
        C2357661HAr c2357661HAr;
        C2357591HAk c2357591HAk = this.b.get();
        int i = c2357591HAk.LIZ;
        if (i == 0) {
            c2357661HAr = d;
        } else {
            C2357661HAr[] c2357661HArArr = c2357591HAk.LIZIZ;
            long j = c2357591HAk.LIZJ;
            c2357591HAk.LIZJ = 1 + j;
            c2357661HAr = c2357661HArArr[(int) (j % i)];
        }
        return new C2357501HAb(c2357661HAr);
    }

    @Override // X.InterfaceC2357691HAu
    public final void shutdown() {
        while (true) {
            C2357591HAk c2357591HAk = this.b.get();
            C2357591HAk c2357591HAk2 = e;
            if (c2357591HAk == c2357591HAk2) {
                return;
            }
            AtomicReference<C2357591HAk> atomicReference = this.b;
            do {
                if (atomicReference.compareAndSet(c2357591HAk, c2357591HAk2)) {
                    for (C2357661HAr c2357661HAr : c2357591HAk.LIZIZ) {
                        c2357661HAr.unsubscribe();
                    }
                    return;
                }
            } while (atomicReference.get() == c2357591HAk);
        }
    }

    @Override // X.InterfaceC2357691HAu
    public final void start() {
        int i;
        C2357591HAk c2357591HAk = new C2357591HAk(this.a, c);
        AtomicReference<C2357591HAk> atomicReference = this.b;
        C2357591HAk c2357591HAk2 = e;
        do {
            if (atomicReference.compareAndSet(c2357591HAk2, c2357591HAk)) {
                return;
            }
        } while (atomicReference.get() == c2357591HAk2);
        for (C2357661HAr c2357661HAr : c2357591HAk.LIZIZ) {
            c2357661HAr.unsubscribe();
        }
    }

    public C2357551HAg(RxThreadFactory rxThreadFactory) {
        this.a = rxThreadFactory;
        start();
    }
}
