package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.13CJ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13CJ implements InterfaceC20049113Py {
    public static final Lock LJIIIIZZ = new ReentrantLock();
    public C13CF LJ;
    public C13CI LJI;
    public final C13CG LJII;
    public double LIZ = -1.0d;
    public double LIZIZ = -1.0d;
    public Queue<C13CF> LIZJ = new ArrayBlockingQueue(C20049013Px.LIZJ);
    public C13CF[] LIZLLL = new C13CF[C20049013Px.LIZJ];
    public final List<C13CV> LJFF = new ArrayList();

    public C13CJ() {
        C13CG c13cg = new C13CG();
        this.LJII = c13cg;
        this.LJI = c13cg;
    }

    @Override // X.InterfaceC20049113Py
    public final void LIZ() {
        this.LIZ = -1.0d;
        synchronized (this.LJFF) {
            Iterator it = ((ArrayList) this.LJFF).iterator();
            while (it.hasNext()) {
                ((C13CV) it.next()).onChange();
            }
        }
    }

    @Override // X.InterfaceC20049113Py
    public final double calculateSpeed() {
        double dLIZ;
        ((ReentrantLock) LJIIIIZZ).lock();
        try {
            dLIZ = this.LJI.LIZ(this.LIZJ, this.LIZLLL);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.net17.spe5", "cal2spe1", "java/lang/Throwable", ProfileManager.VERSION);
                dLIZ = -1.0d;
            } catch (Throwable th2) {
                th = th2;
                dLIZ = -1.0d;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.net17.spe5", "cal2spe1", "java/lang/Throwable", ProfileManager.VERSION);
                    return dLIZ;
                } finally {
                    ((ReentrantLock) LJIIIIZZ).unlock();
                }
            }
        }
        if (-1.0d == dLIZ) {
            try {
                C13CG c13cg = this.LJII;
                if (c13cg != this.LJI) {
                    dLIZ = c13cg.LIZ(this.LIZJ, this.LIZLLL);
                }
            } catch (Throwable th3) {
                th = th3;
                CatcherTrace.reportThrowable(th, "c.s.a.u.net17.spe5", "cal2spe1", "java/lang/Throwable", ProfileManager.VERSION);
                return dLIZ;
            }
        }
        return dLIZ;
    }

    @Override // X.InterfaceC20049213Pz
    public final double getSpeed() {
        C13CG c13cg;
        double dLIZIZ = this.LIZ;
        if (dLIZIZ == -1.0d) {
            ReentrantLock reentrantLock = (ReentrantLock) LJIIIIZZ;
            reentrantLock.lock();
            try {
                dLIZIZ = this.LIZ;
                if (dLIZIZ == -1.0d) {
                    dLIZIZ = this.LJI.LIZIZ(this.LIZJ, this.LIZLLL);
                    if (dLIZIZ == -1.0d && (c13cg = this.LJII) != this.LJI) {
                        dLIZIZ = c13cg.LIZ(this.LIZJ, this.LIZLLL);
                    }
                    this.LIZ = dLIZIZ;
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                ((ReentrantLock) LJIIIIZZ).unlock();
                throw th;
            }
        }
        if (dLIZIZ <= 0.001d) {
            double d = this.LIZIZ;
            if (d > 0.001d) {
                return d;
            }
        }
        return dLIZIZ;
    }

    @Override // X.InterfaceC20049113Py
    public final void LIZIZ(double d) {
        this.LIZIZ = d;
    }

    @Override // X.InterfaceC20049113Py
    public final void LIZJ(C13CV c13cv) {
        synchronized (this.LJFF) {
            ((ArrayList) this.LJFF).add(c13cv);
        }
    }

    @Override // X.InterfaceC20049113Py
    public final void setSpeedQueueSize(int i) {
        if (i >= 1 && i != this.LIZJ.size()) {
            Lock lock = LJIIIIZZ;
            ((ReentrantLock) lock).lock();
            try {
                try {
                    ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i);
                    arrayBlockingQueue.addAll(this.LIZJ);
                    this.LIZLLL = new C13CF[i];
                    this.LIZJ = arrayBlockingQueue;
                    ((ReentrantLock) lock).unlock();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.net17.spe5", "sespe1qusi", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    ((ReentrantLock) LJIIIIZZ).unlock();
                }
            } catch (Throwable th) {
                ((ReentrantLock) LJIIIIZZ).unlock();
                throw th;
            }
        }
    }

    @Override // X.InterfaceC20049113Py
    public final void monitorVideoSpeed(double d, double d2, long j) {
        ReentrantLock reentrantLock = (ReentrantLock) LJIIIIZZ;
        reentrantLock.lock();
        try {
            C13CF c13cf = this.LJ;
            if (c13cf != null) {
                c13cf.a = d;
                c13cf.b = d2;
                c13cf.c = j;
                c13cf.d = SystemClock.elapsedRealtime();
            } else {
                c13cf = new C13CF(d, d2, j, SystemClock.elapsedRealtime());
            }
            if (!((ArrayBlockingQueue) this.LIZJ).offer(c13cf)) {
                this.LJ = (C13CF) ((ArrayBlockingQueue) this.LIZJ).poll();
                ((ArrayBlockingQueue) this.LIZJ).offer(c13cf);
            }
            LIZ();
            reentrantLock.unlock();
        } catch (Throwable th) {
            LIZ();
            ((ReentrantLock) LJIIIIZZ).unlock();
            throw th;
        }
    }
}
