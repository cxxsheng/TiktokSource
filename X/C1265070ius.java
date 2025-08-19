package X;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.entity.Header;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.lang.reflect.Field;
import java.util.List;

/* renamed from: X.0ius, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265070ius {
    public static C1265070ius LJII = null;
    public static long LJIIIIZZ = 0;
    public static boolean LJIIIZ = true;
    public static boolean LJIIJ = false;
    public static volatile boolean LJIIJJI = true;
    public AbstractC1265210iv6 LIZ;
    public final C1266890ixo LIZIZ = new Object() { // from class: X.0ixo
    };
    public final C1265100iuv LIZJ;
    public final C1266710ixW LIZLLL;
    public boolean LJ;
    public final File LJFF;
    public long LJI;

    public static void LIZLLL(AbstractC1265210iv6 abstractC1265210iv6) {
        C1265070ius c1265070ius = LJII;
        if (c1265070ius != null) {
            synchronized (c1265070ius) {
                C1265070ius c1265070ius2 = LJII;
                if (c1265070ius2.LIZ == abstractC1265210iv6) {
                    c1265070ius2.LIZ = null;
                }
            }
        }
    }

    public static synchronized void LJ(final Context context, final File file) {
        HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iur
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C1265070ius.LJII == null) {
                    C1265070ius.LJII = new C1265070ius(context, file);
                }
                C1265070ius c1265070ius = C1265070ius.LJII;
                if (!c1265070ius.LJ) {
                    c1265070ius.LJ = true;
                    c1265070ius.LIZIZ.getClass();
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "AnrSignalMonitor_initOnMainThread");
                    transmitHandler.post(new Runnable() { // from class: X.0iuq
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            NativeBridge.LJII();
                        }
                    });
                    HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0iup
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0iuo
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    NativeBridge.LJJJJI(Header.is64BitDevice());
                                    NativeBridge.LJJJJJ(C1264620iu9.LIZLLL);
                                    NativeBridge.LJI();
                                }
                            }, "NPTH-AnrMonitor"));
                        }
                    });
                    final C1265100iuv c1265100iuv = c1265070ius.LIZJ;
                    if (!c1265100iuv.LIZ) {
                        c1265100iuv.LIZ = true;
                        c1265100iuv.LIZIZ.startWatching();
                        if (!C1264740iuL.LIZIZ) {
                            final File file2 = c1265100iuv.LIZLLL;
                            ThreadMethodProxy.start(new TransmitThread(file2) { // from class: X.0iux
                                public CallbackRunnable _d_p;
                                public final File u;

                                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                                public final void run() {
                                    try {
                                        StackCarrier.replay((IContextGetter) this);
                                        LIZLLL();
                                    } finally {
                                        StackCarrier.restore((IContextGetter) this);
                                    }
                                }

                                public final void LIZLLL() {
                                    boolean z;
                                    C442860HIb.LIZJ();
                                    int iLJIIZILJ = NativeBridge.LJIIZILJ(this.u.getAbsolutePath());
                                    C442860HIb.LIZJ();
                                    ActivityManager activityManager = (ActivityManager) this.v.LIZJ.getSystemService("activity");
                                    long j = C1264610iu8.LIZIZ;
                                    ActivityManager.ProcessErrorStateInfo processErrorStateInfo = null;
                                    while (this.v.LIZ) {
                                        SystemClock.sleep(j);
                                        if (activityManager == null) {
                                            activityManager = (ActivityManager) this.v.LIZJ.getSystemService("activity");
                                        }
                                        if (activityManager != null) {
                                            try {
                                                List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
                                                if (processesInErrorState != null) {
                                                    for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo2 : processesInErrorState) {
                                                        if (processErrorStateInfo2.condition == 2 && (processErrorStateInfo == null || !C1265260ivB.LJFF(processErrorStateInfo, processErrorStateInfo2))) {
                                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                                            int i = processErrorStateInfo2.pid;
                                                            if (Process.myPid() == processErrorStateInfo2.pid) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            File file3 = new File(this.v.LIZLLL, C1265100iuv.LIZIZ(i, jCurrentTimeMillis, z));
                                                            C1265480ivX.LJI(file3, C1265260ivB.LIZLLL(processErrorStateInfo2));
                                                            if (file3.exists()) {
                                                                try {
                                                                    if (Process.myPid() == processErrorStateInfo2.pid) {
                                                                        C1265070ius.LIZIZ(file3, jCurrentTimeMillis);
                                                                    }
                                                                    SystemClock.sleep(20 * j);
                                                                    processErrorStateInfo = processErrorStateInfo2;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    processErrorStateInfo = processErrorStateInfo2;
                                                                    CatcherTrace.reportThrowable(th, "c.b.cr.anr1.anr6", "thloo1", "java/lang/Throwable", ProfileManager.VERSION);
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        }
                                    }
                                    if (iLJIIZILJ != -1) {
                                        try {
                                            NativeBridge.LJJLIIIJ(iLJIIZILJ);
                                        } catch (Throwable th3) {
                                            CatcherTrace.reportThrowable(th3, "c.b.cr.anr1.anr6", "com_bytedance_crash_anr_AnrInfoMonitor$AnrInfoWriter_fork_by_async_run", "java/lang/Throwable", ProfileManager.VERSION);
                                        }
                                    }
                                }

                                {
                                    super("NPTH-AnrInfoPolling");
                                    this.u = C1265480ivX.LIZLLL(file2, "monitor.lock");
                                }
                            });
                        } else {
                            C1265090iuu c1265090iuu = new C1265090iuu(c1265100iuv);
                            c1265100iuv.LJ = c1265090iuu;
                            ThreadMethodProxy.start(c1265090iuu);
                        }
                    }
                    final C1266710ixW c1266710ixW = c1265070ius.LIZLLL;
                    c1266710ixW.getClass();
                    HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0itr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (C1264460itt.LJFF()) {
                                return;
                            }
                            c1266710ixW.LIZ = NativeBridge.nAnrNativeProfilerStart();
                            HandlerThreadC1252510iac.postDelayed(new Runnable() { // from class: X.0itq
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    synchronized (C1266710ixW.class) {
                                        try {
                                            Thread looperThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                            Field declaredField = Thread.class.getDeclaredField("nativePeer");
                                            declaredField.setAccessible(true);
                                            NativeBridge.nAnrNativeProfilerJvmStart(declaredField.getLong(looperThread));
                                            int iLJIL = NativeBridge.LJIL();
                                            int iLJIJ = NativeBridge.LJIJ();
                                            C1265600ivj appMonitor = MonitorManager.getAppMonitor();
                                            if (appMonitor != null) {
                                                appMonitor.addTag("jvm_monitor_state", String.valueOf(iLJIL));
                                                appMonitor.addTag("apex_version", String.valueOf(iLJIJ));
                                            }
                                            C1264610iu8.LIZ();
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrProfiler", "setMonitorJvm", "java/lang/Throwable", ProfileManager.VERSION);
                                        }
                                    }
                                }
                            }, PageSessionHandleDelay.DEFAULT);
                        }
                    });
                    C1265080iut c1265080iut = C1265080iut.LJIIIZ;
                    int i = 0;
                    do {
                        c1265080iut.LIZ[i] = new C1266660ixR();
                        i++;
                    } while (i < 10);
                    HandlerThreadC1252510iac.postDelayed(c1265080iut.LJIIIIZZ, PageSessionHandleDelay.DEFAULT);
                    c1265080iut.LJII = true;
                    if (C1264740iuL.LIZJ) {
                        C1268740j0n.LIZJ.LJFF();
                    }
                }
            }
        });
    }

    public static void LIZIZ(File file, long j) {
        C1265070ius c1265070ius = LJII;
        if (c1265070ius != null && c1265070ius.LJ) {
            try {
                c1265070ius.LIZ(j, false, file, 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrManager", "onAnrInfoDetected", "java/lang/Throwable", ProfileManager.VERSION);
                C1265110iuw.LIZJ(th);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ixo] */
    public C1265070ius(Context context, File file) {
        File fileLIZIZ = C1265480ivX.LIZIZ(file, "anr");
        this.LJFF = fileLIZIZ;
        this.LIZJ = new C1265100iuv(context, fileLIZIZ);
        this.LIZLLL = new C1266710ixW();
    }

    public final void LIZJ(int i, long j) {
        if (!C1264740iuL.LIZ) {
            if (j - this.LJI < 5000) {
                return;
            } else {
                this.LJI = j;
            }
        }
        if ((LJIIJJI || i <= 200) && Math.abs(LJIIIIZZ - j) >= 120000) {
            if (Build.VERSION.SDK_INT >= 34 && C1264740iuL.LIZ) {
                int i2 = 0;
                do {
                    i2++;
                    try {
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.anr1.ANRUtils", "isANRProcess34", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (!C1265110iuw.LIZIZ()) {
                        Thread.sleep(20L);
                    }
                } while (i2 < 100);
                return;
            }
            if (!C1265110iuw.LIZIZ()) {
                return;
            }
            LJIIIIZZ = j;
            C1265090iuu c1265090iuu = LJII.LIZJ.LJ;
            if (C1264740iuL.LIZ) {
                c1265090iuu.getClass();
                C1265480ivX.LJI(new File(c1265090iuu.v.LIZLLL, C1265100iuv.LIZIZ(Process.myPid(), j, true)), "silent anr no anr info");
            }
            c1265090iuu.u.add(Long.valueOf(j));
            LJII.LIZ(j, true, null, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0078 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final X.C1265600ivj r23, long r24) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1265070ius.LJFF(X.0ivj, long):void");
    }

    public final void LIZ(long j, boolean z, File file, int i) {
        AbstractC1265210iv6 c1265180iv3;
        synchronized (this) {
            AbstractC1265210iv6 abstractC1265210iv6 = this.LIZ;
            if (abstractC1265210iv6 == null) {
                C1265100iuv c1265100iuv = this.LIZJ;
                File file2 = this.LJFF;
                if (C1264740iuL.LIZIZ) {
                    c1265180iv3 = new C1265190iv4(c1265100iuv, file2, j, z);
                } else {
                    c1265180iv3 = new C1265180iv3(c1265100iuv, file2, j, z);
                }
                this.LIZ = c1265180iv3;
            } else if (abstractC1265210iv6.LIZIZ(z)) {
                return;
            }
            AbstractC1265210iv6 abstractC1265210iv62 = this.LIZ;
            if (abstractC1265210iv62 != null) {
                abstractC1265210iv62.LJ(j, z, file, i);
            }
        }
    }
}
