package X;

import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.perf.monitor.EvilMethodTracer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.ListIterator;

/* renamed from: X.0jSh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286040jSh {
    public static volatile int LIZ;
    public static volatile boolean LIZIZ;
    public static final Object LIZJ;
    public static long[] LIZLLL;
    public static int LJ;
    public static boolean LJFF;
    public static volatile long LJI;
    public static volatile long LJII;
    public static final Thread LJIIIIZZ;
    public static volatile RunnableC1286100jSn LJIIIZ;
    public static final PthreadHandlerThreadV2 LJIIJ;
    public static final TransmitHandler LJIIJJI;
    public static long LJIIL;
    public static long LJIILIIL;
    public static final int LJIILJJIL;
    public static final C1249460iVh[] LJIILL;
    public static int LJIILLIIL;
    public static final Object LJIIZILJ;
    public static boolean LJIJ;
    public static RunnableC1286140jSr LJIJI;
    public static final C1286110jSo LJIJJ;
    public static C1286120jSp LJIJJLI;
    public static C1286120jSp LJIL;

    public static void LJIIIIZZ() {
        synchronized (LIZJ) {
            C1285850jSO.LJIIJ(LJIJJ);
            if (LIZ == 2) {
                LIZ = -1;
                LIZIZ = true;
            }
        }
    }

    public static void LJII() {
        synchronized (LIZJ) {
            C1285850jSO.LJI(LJIJJ);
            if (LIZ < 2 && LIZ >= -2) {
                QmiHandler.removeCallbacks2(LJIIJJI, LJIJI);
                if (LIZLLL != null) {
                    LIZ = 2;
                    LIZIZ = false;
                } else {
                    throw new RuntimeException("MethodCollector sBuffer == null");
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0jSr, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0jSY, X.0jSo] */
    static {
        LIZ = UserPublishActiveness.INVALID_VALUE;
        LIZIZ = false;
        Object obj = new Object();
        LIZJ = obj;
        LIZLLL = new long[600000];
        LJ = 0;
        LJFF = false;
        LJI = SystemClock.uptimeMillis();
        LJII = LJI;
        LJIIIIZZ = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        LJIIIZ = null;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("trace_time_update_thread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        LJIIJ = pthreadHandlerThreadV2;
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "MethodCollector_<clinit>_sHandler");
        TransmitHandler transmitHandler2 = transmitHandler;
        LJIIJJI = transmitHandler2;
        LJIILJJIL = 50;
        LJIILL = new C1249460iVh[50];
        LJIILLIIL = 0;
        LJIIZILJ = new Object();
        LJIJ = false;
        LJIJI = null;
        ?? r9 = new AbstractC1285950jSY() { // from class: X.0jSo
            @Override // X.AbstractC1285950jSY
            public final boolean LIZJ() {
                if (C1286040jSh.LJIIIZ != null) {
                    C1286040jSh.LJIIIZ.run();
                    C1286040jSh.LJIIIZ = null;
                }
                if (C1286040jSh.LIZ >= 1) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1285950jSY
            public final void LIZ(Message message) {
                this.LIZ = false;
                C1286040jSh.LJIJ = true;
            }

            @Override // X.AbstractC1285950jSY
            public final void LIZIZ(String str) {
                this.LIZ = true;
                C1286040jSh.LJI = AbstractC1285950jSY.LIZIZ - C1286040jSh.LJII;
                C1286040jSh.LJIJ = false;
                Object obj2 = C1286040jSh.LJIIZILJ;
                synchronized (obj2) {
                    obj2.notify();
                }
            }
        };
        LJIJJ = r9;
        Runnable runnable = new Runnable() { // from class: X.0jSm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                while (true) {
                    try {
                        if (!C1286040jSh.LJIJ && C1286040jSh.LIZ > -1) {
                            C1286040jSh.LJI = SystemClock.uptimeMillis() - C1286040jSh.LJII;
                            C1286040jSh.LJI &= 8796093022207L;
                            SystemClock.sleep(5L);
                        } else {
                            Object obj2 = C1286040jSh.LJIIZILJ;
                            synchronized (obj2) {
                                obj2.wait();
                            }
                        }
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MethodCollector$2", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                        return;
                    }
                }
            }
        };
        if (Build.VERSION.SDK_INT < 24) {
            LIZ = -4;
            LIZIZ = true;
        } else {
            if (LIZ == Integer.MAX_VALUE) {
                synchronized (obj) {
                    if (LIZ == Integer.MAX_VALUE) {
                        LJI = SystemClock.uptimeMillis() - LJII;
                        QmiHandler.removeCallbacksAndMessages2(transmitHandler2, null);
                        transmitHandler2.postDelayed(runnable, 5L);
                        ?? r0 = new Runnable() { // from class: X.0jSr
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                synchronized (C1286040jSh.LIZJ) {
                                    if (C1286040jSh.LIZ == Integer.MAX_VALUE || C1286040jSh.LIZ == 1) {
                                        C1286040jSh.LIZ = -2;
                                        C1286040jSh.LIZIZ = true;
                                    }
                                }
                            }
                        };
                        LJIJI = r0;
                        transmitHandler2.postDelayed(r0, 15000L);
                        C1285850jSO.LJI(r9);
                        LIZ = 1;
                    }
                }
            }
            LJ(1048574, 0L);
            LJFF(AbstractC1285950jSY.LIZIZ, "EvilMethodTracer#message_0");
        }
        transmitHandler2.postDelayed(new Runnable() { // from class: X.0jSq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (C1286040jSh.LIZJ) {
                    if (C1286040jSh.LIZ == Integer.MAX_VALUE || C1286040jSh.LIZ == -4) {
                        C1286040jSh.LIZ = -3;
                        C1286040jSh.LIZIZ = true;
                        C1286040jSh.LJIIIZ = new RunnableC1286100jSn();
                    }
                }
            }
        }, 15000L);
    }

    public static long[] LIZIZ(C1286120jSp c1286120jSp) {
        int i = LJ - 1;
        if (c1286120jSp != null && LIZ != -3) {
            long[] jArrLIZ = new long[0];
            try {
                jArrLIZ = LIZ(c1286120jSp.LIZ - 1, i);
                return jArrLIZ;
            } catch (OutOfMemoryError e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MethodCollector", "copyData", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                return jArrLIZ;
            }
        }
        return null;
    }

    public static long[] LIZ(int i, int i2) {
        long[] jArr = new long[0];
        int iMax = Math.max(0, i);
        int iMax2 = Math.max(0, i2);
        if (iMax2 > iMax) {
            int i3 = (iMax2 - iMax) + 1;
            long[] jArr2 = new long[i3];
            System.arraycopy(LIZLLL, iMax, jArr2, 0, i3);
            return jArr2;
        }
        if (iMax2 >= iMax) {
            return jArr;
        }
        int i4 = iMax2 + 1;
        long[] jArr3 = LIZLLL;
        long[] jArr4 = new long[(jArr3.length - iMax) + i4];
        System.arraycopy(jArr3, iMax, jArr4, 0, jArr3.length - iMax);
        long[] jArr5 = LIZLLL;
        System.arraycopy(jArr5, 0, jArr4, jArr5.length - iMax, i4);
        return jArr4;
    }

    public static String LIZJ(long j, long[] jArr) {
        if (jArr == null) {
            return "";
        }
        LinkedList linkedList = new LinkedList();
        C1287190jUY.LJFF(jArr, linkedList, j);
        ListIterator listIterator = linkedList.listIterator(linkedList.size());
        while (listIterator.hasPrevious()) {
            C1287210jUa c1287210jUa = (C1287210jUa) listIterator.previous();
            if (c1287210jUa != null && c1287210jUa.LIZIZ < 1) {
                listIterator.remove();
            }
        }
        StringBuilder sb = new StringBuilder();
        C1287190jUY.LJ(linkedList, sb);
        return sb.toString();
    }

    public static String LIZLLL(long j, long j2) {
        long[] jArrLIZ;
        C1286120jSp c1286120jSp;
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1286120jSp c1286120jSp2 = LJIJJLI;
        if (c1286120jSp2 == null || (c1286120jSp = LJIL) == null) {
            jArrLIZ = null;
        } else {
            while (c1286120jSp2 != c1286120jSp) {
                C1286120jSp c1286120jSp3 = c1286120jSp2.LIZJ;
                if (c1286120jSp3.LJFF > j2) {
                    c1286120jSp2 = c1286120jSp3;
                } else {
                    C1286120jSp c1286120jSp4 = c1286120jSp.LIZLLL;
                    if (c1286120jSp4.LJFF >= j) {
                        break;
                    }
                    c1286120jSp = c1286120jSp4;
                }
            }
            int i = c1286120jSp2.LIZIZ;
            if (i == 0) {
                i = LJ - 1;
            }
            jArrLIZ = LIZ(c1286120jSp.LIZ, i);
        }
        return LIZJ(jUptimeMillis, jArrLIZ);
    }

    public static C1286120jSp LJFF(long j, String str) {
        if (LJIJJLI == null) {
            C1286120jSp c1286120jSp = new C1286120jSp(LJ);
            LJIJJLI = c1286120jSp;
            if (j <= 0) {
                j = SystemClock.uptimeMillis();
            }
            c1286120jSp.LJFF = j;
            C1286120jSp c1286120jSp2 = LJIJJLI;
            c1286120jSp2.LJ = str;
            LJIL = c1286120jSp2;
            return c1286120jSp2;
        }
        int i = LJ;
        C1286120jSp c1286120jSp3 = new C1286120jSp(i);
        if (j <= 0) {
            j = SystemClock.uptimeMillis();
        }
        c1286120jSp3.LJFF = j;
        c1286120jSp3.LJ = str;
        C1286120jSp c1286120jSp4 = LJIJJLI;
        c1286120jSp3.LIZJ = c1286120jSp4;
        c1286120jSp4.LIZIZ = i - 1;
        c1286120jSp4.LIZLLL = c1286120jSp3;
        LJIJJLI = c1286120jSp3;
        return c1286120jSp3;
    }

    public static void LJ(int i, long j) {
        if (LIZIZ || !EvilMethodTracer.isEvilMethodTraceEnable || i >= 1048575 || ThreadMethodProxy.currentThread() != LJIIIIZZ || LJFF) {
            return;
        }
        LJFF = true;
        if (j != 0) {
            LJI = j - LJII;
            LJI &= 8796093022207L;
        }
        LJIIL = LJI;
        if (((HashSet) C1286350jTC.LIZ.LIZ).contains(Integer.valueOf(i))) {
            LJIILIIL = i;
            PerfMonitorManager.getInstance().setRecordSwitch(true);
        }
        long j2 = (i << 43) | Long.MIN_VALUE | LJI;
        long[] jArr = LIZLLL;
        int i2 = LJ;
        jArr[i2] = j2;
        int i3 = i2 + 1;
        LJ = i3;
        if (i3 == 600000) {
            LJ = 0;
        }
        LJFF = false;
        C1286120jSp c1286120jSp = LJIL;
        if (c1286120jSp != null && c1286120jSp.LIZ == LJ) {
            C1286120jSp c1286120jSp2 = c1286120jSp.LIZLLL;
            LJIL = c1286120jSp2;
            if (c1286120jSp2 != null) {
                c1286120jSp2.LIZJ = null;
            } else {
                LJIJJLI = null;
            }
        }
    }

    public static void LJI(int i, long j) {
        int i2;
        if (LIZIZ || !EvilMethodTracer.isEvilMethodTraceEnable || i >= 1048575) {
            return;
        }
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Thread thread = LJIIIIZZ;
        if (threadCurrentThread == thread) {
            if (j != 0) {
                LJI = j - LJII;
                LJI &= 8796093022207L;
            }
            long j2 = i;
            if (j2 == LJIILIIL) {
                if (LJI - LJIIL > 16 && (i2 = LJIILLIIL) < LJIILJJIL - 1) {
                    LJIILL[i2] = new C1249460iVh(thread.getStackTrace());
                    LJIILLIIL++;
                }
                LJIILIIL = 0L;
                PerfMonitorManager.getInstance().setRecordSwitch(false);
            }
            LJIIL = 0L;
            long j3 = (j2 << 43) | 0 | LJI;
            long[] jArr = LIZLLL;
            int i3 = LJ;
            jArr[i3] = j3;
            int i4 = i3 + 1;
            LJ = i4;
            if (i4 == 600000) {
                LJ = 0;
            }
            C1286120jSp c1286120jSp = LJIL;
            if (c1286120jSp != null && c1286120jSp.LIZ == LJ) {
                C1286120jSp c1286120jSp2 = c1286120jSp.LIZLLL;
                LJIL = c1286120jSp2;
                if (c1286120jSp2 != null) {
                    c1286120jSp2.LIZJ = null;
                } else {
                    LJIJJLI = null;
                }
            }
        }
    }
}
