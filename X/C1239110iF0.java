package X;

import Y.ARunnableS363S0100000_27;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0iF0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239110iF0 {
    public static final C1239110iF0 LJ;
    public Boolean LIZ;
    public Throwable LIZIZ;
    public final List<Runnable> LIZJ = new ArrayList();
    public final Object LIZLLL = new Object();

    public final Throwable LIZIZ() {
        Throwable th;
        synchronized (this.LIZLLL) {
            th = this.LIZIZ;
        }
        return th;
    }

    static {
        C1239110iF0 c1239110iF0 = new C1239110iF0();
        c1239110iF0.LJ();
        LJ = c1239110iF0;
        new C1239110iF0().LIZ(null);
    }

    public final void LJ() {
        synchronized (this.LIZLLL) {
            if (this.LIZ == null) {
                this.LIZ = Boolean.TRUE;
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        }
    }

    public final void LJFF(Runnable runnable) {
        boolean z;
        synchronized (this.LIZLLL) {
            if (this.LIZ != null) {
                z = true;
            } else {
                ((ArrayList) this.LIZJ).add(runnable);
                z = false;
            }
        }
        if (z) {
            runnable.run();
        }
    }

    public static C1239110iF0 LIZLLL(Collection<C1239110iF0> collection) {
        ArrayList arrayList = (ArrayList) collection;
        if (arrayList.isEmpty()) {
            return LJ;
        }
        final C1239110iF0 c1239110iF0 = new C1239110iF0();
        final AtomicInteger atomicInteger = new AtomicInteger(arrayList.size());
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        final AtomicReference atomicReference = new AtomicReference();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final C1239110iF0 c1239110iF02 = (C1239110iF0) it.next();
            c1239110iF02.LJFF(new Runnable() { // from class: X.0iF1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    C1239110iF0 c1239110iF03 = this.a;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    AtomicReference atomicReference2 = atomicReference;
                    AtomicInteger atomicInteger2 = atomicInteger;
                    C1239110iF0 c1239110iF04 = c1239110iF0;
                    synchronized (c1239110iF03.LIZLLL) {
                        Boolean bool = c1239110iF03.LIZ;
                        if (bool != null && bool.booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (!z) {
                        atomicBoolean2.set(true);
                        Throwable thLIZIZ = c1239110iF03.LIZIZ();
                        if (thLIZIZ != null) {
                            while (!atomicReference2.compareAndSet(null, thLIZIZ) && atomicReference2.get() == null) {
                            }
                        }
                    }
                    if (atomicInteger2.decrementAndGet() == 0) {
                        if (atomicBoolean2.get()) {
                            c1239110iF04.LIZ((Throwable) atomicReference2.get());
                        } else {
                            c1239110iF04.LJ();
                        }
                    }
                }
            });
        }
        return c1239110iF0;
    }

    public final void LIZ(Throwable th) {
        synchronized (this.LIZLLL) {
            if (this.LIZ == null) {
                this.LIZ = Boolean.FALSE;
                this.LIZIZ = th;
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        }
    }

    public final void LIZJ(TimeUnit timeUnit) {
        boolean z;
        synchronized (this.LIZLLL) {
            if (this.LIZ != null) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        LJFF(new ARunnableS363S0100000_27(countDownLatch, 0));
        try {
            countDownLatch.await(10L, timeUnit);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.ecg_engine.sd.com.CompletableResultCode", "join", "java/lang/InterruptedException", ProfileManager.VERSION);
            ThreadMethodProxy.currentThread().interrupt();
        }
    }
}
