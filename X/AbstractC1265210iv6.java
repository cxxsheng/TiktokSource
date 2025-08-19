package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.dumper.LocaleInfo;
import com.bytedance.crash.dumper.MemoryInfo;
import com.bytedance.crash.dumper.Scraps;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0iv6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1265210iv6 {
    public final C1265100iuv LIZ;
    public final File LIZIZ;
    public final long LIZJ;
    public final C1265430ivS LIZLLL;

    public abstract boolean LIZIZ(boolean z);

    public abstract void LJ(long j, boolean z, File file, int i);

    public final long LIZJ(File file) {
        if (file != null && file.exists()) {
            long jLIZJ = C1265100iuv.LIZJ(file.getName());
            file.renameTo(new File(this.LIZIZ, "anr_info.txt"));
            return jLIZJ;
        }
        return 0L;
    }

    public static void LIZ(File file) {
        List<ICrashCallback> list;
        String strLJFF = C1265480ivX.LJFF(file);
        if (TextUtils.isEmpty(strLJFF)) {
            return;
        }
        Iterator<C1265510iva> it = MonitorManager.getCrashListenerList().iterator();
        while (it.hasNext()) {
            C1264590iu6 userDataCenter = it.next().getUserDataCenter();
            CrashType crashType = CrashType.ANR;
            synchronized (userDataCenter.LJ) {
                list = userDataCenter.LJ.getList(crashType);
            }
            Iterator<ICrashCallback> it2 = list.iterator();
            while (it2.hasNext()) {
                try {
                    it2.next().onCrash(CrashType.ANR, strLJFF, null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrHandler", "handleMonitorCallbacks", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    public final void LIZLLL(int i) {
        InterfaceC1264110itK bodyDumper;
        C1265600ivj appMonitor;
        List<InterfaceC1266760ixb> list;
        C1266710ixW c1266710ixW;
        C1265430ivS c1265430ivS = this.LIZLLL;
        c1265430ivS.getClass();
        if (!C1265070ius.LJIIJ && !C1264990iuk.LJIIIIZZ) {
            try {
                if (c1265430ivS.LJ.compareAndSet(false, true)) {
                    C1265240iv9.LIZJ(c1265430ivS.LIZIZ, c1265430ivS.LIZ, c1265430ivS.LIZJ);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrDumper", "dumpSummary", "java/lang/Throwable", ProfileManager.VERSION);
                C1263980it7.LIZIZ("dumpSummary", th);
            }
            try {
                if (c1265430ivS.LJII.compareAndSet(false, true)) {
                    C1265530ivc.LIZ(c1265430ivS.LIZ);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.cr.anr1.AnrDumper", "dumpAppVersion", "java/lang/Throwable", ProfileManager.VERSION);
                C1263980it7.LIZIZ("dumpAppVersion", th2);
            }
            try {
                if (c1265430ivS.LJIIIZ.compareAndSet(false, true)) {
                    File file = c1265430ivS.LIZ;
                    long j = c1265430ivS.LIZLLL;
                    C1265070ius c1265070ius = C1265070ius.LJII;
                    if (c1265070ius != null && c1265070ius.LJ && (c1266710ixW = c1265070ius.LIZLLL) != null) {
                        long j2 = c1266710ixW.LIZ;
                        if (j2 != 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(file);
                            sb.append("/anr_profiler");
                            sb.append(".inf");
                            NativeBridge.nAnrNativeProfilerDump(j2, StringBuilderCache.release(sb), j);
                        }
                    }
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.cr.anr1.AnrDumper", "dumpProfileInfoAndNativeInfo", "java/lang/Throwable", ProfileManager.VERSION);
                C1263980it7.LIZIZ("dumpProfileInfo", th3);
            }
            try {
                if (c1265430ivS.LJIIJ.compareAndSet(false, true)) {
                    C1265080iut.LJIIIZ.LIZIZ(c1265430ivS.LIZ);
                }
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.b.cr.anr1.AnrDumper", "dumpProcessState", "java/lang/Throwable", ProfileManager.VERSION);
                C1263980it7.LIZIZ("dumpProfileInfo", th4);
            }
            c1265430ivS.LIZ(true);
            try {
                if (c1265430ivS.LJJIIJ.compareAndSet(false, true) && (appMonitor = MonitorManager.getAppMonitor()) != null) {
                    C1264590iu6 userDataCenter = appMonitor.getUserDataCenter();
                    CrashType crashType = CrashType.ANR;
                    synchronized (userDataCenter.LJIIIZ) {
                        list = userDataCenter.LJIIIZ.getList(crashType);
                    }
                    Iterator<InterfaceC1266760ixb> it = list.iterator();
                    while (it.hasNext()) {
                        try {
                            it.next().LIZ(c1265430ivS.LIZIZ, CrashType.ANR);
                        } catch (Throwable th5) {
                            CatcherTrace.reportThrowable(th5, "c.b.cr.anr1.AnrDumper", "hcal1", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            } catch (Throwable th6) {
                CatcherTrace.reportThrowable(th6, "c.b.cr.anr1.AnrDumper", "hcal1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                if (C1265070ius.LJIIIZ && c1265430ivS.LJI.compareAndSet(false, true)) {
                    try {
                        FileUtils.LJI(C1265480ivX.LIZLLL(c1265430ivS.LIZ, "main_stack.txt"), new C07Z1(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getStackTrace()).LIZ, false);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.cr.uti.FileSystemUtils", "wrfi", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            } catch (Throwable th7) {
                CatcherTrace.reportThrowable(th7, "c.b.cr.anr1.AnrDumper", "dumpMainStack", "java/lang/Throwable", ProfileManager.VERSION);
                C1263980it7.LIZIZ("dumpMainStack", th7);
            }
            if (C1265070ius.LJIIIZ) {
                try {
                    if (c1265430ivS.LJIIL.compareAndSet(false, true)) {
                        NativeBridge.LJ(new File(c1265430ivS.LIZ, "trace.txt").getAbsolutePath());
                    }
                } catch (Throwable th8) {
                    CatcherTrace.reportThrowable(th8, "c.b.cr.anr1.AnrDumper", "dumpAnrAllThreadTrace", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZIZ("dumpAnrTrace", th8);
                }
            }
            if (C1265070ius.LJIIIZ) {
                try {
                    if (c1265430ivS.LJFF.compareAndSet(false, true) && i != Integer.MAX_VALUE) {
                        C1265570ivg.LIZ(i, c1265430ivS.LIZ);
                    }
                } catch (Throwable th9) {
                    CatcherTrace.reportThrowable(th9, "c.b.cr.anr1.AnrDumper", "dumpAdj", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZIZ("dumpAdj", th9);
                }
                try {
                    c1265430ivS.LJJI.compareAndSet(false, true);
                } catch (Throwable th10) {
                    CatcherTrace.reportThrowable(th10, "c.b.cr.anr1.AnrDumper", "dumpEvilMethodFile", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZIZ("dumpCustomFile", th10);
                }
                c1265430ivS.LIZ(false);
                if (!c1265430ivS.LJJII) {
                    NativeBridge.LIZJ(c1265430ivS.LIZLLL);
                    c1265430ivS.LJJII = true;
                }
                try {
                    if (c1265430ivS.LJIIIIZZ.compareAndSet(false, true)) {
                        C1265500ivZ.LIZ(c1265430ivS.LIZ);
                    }
                } catch (Throwable th11) {
                    CatcherTrace.reportThrowable(th11, "c.b.cr.anr1.AnrDumper", "dumpCommonParams", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZIZ("dumpCommonParams", th11);
                }
                try {
                    if (c1265430ivS.LJIILL.compareAndSet(false, true)) {
                        MemoryInfo.LIZ(c1265430ivS.LIZ);
                    }
                } catch (Throwable th12) {
                    CatcherTrace.reportThrowable(th12, "c.b.cr.anr1.AnrDumper", "dumpMemoryInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZIZ("dumpMemoryInfo", th12);
                }
                try {
                    if (c1265430ivS.LJIILIIL.compareAndSet(false, true)) {
                        LocaleInfo.dump(c1265430ivS.LIZ);
                    }
                } catch (Throwable th13) {
                    CatcherTrace.reportThrowable(th13, "c.b.cr.anr1.AnrDumper", "dumpLocaleInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZIZ("dumpLocaleInfo", th13);
                }
                try {
                    if (c1265430ivS.LJIILJJIL.compareAndSet(false, true)) {
                        C1265360ivL.LIZ(c1265430ivS.LIZ);
                        C1265360ivL.LIZIZ(c1265430ivS.LIZ);
                    }
                } catch (Throwable th14) {
                    CatcherTrace.reportThrowable(th14, "c.b.cr.anr1.AnrDumper", "dumpCustomFilter", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZIZ("dumpCustomFilter", th14);
                }
                try {
                    if (c1265430ivS.LJIILLIIL.compareAndSet(false, true)) {
                        Scraps.dump(c1265430ivS.LIZ);
                    }
                } catch (Throwable th15) {
                    CatcherTrace.reportThrowable(th15, "c.b.cr.anr1.AnrDumper", "dumpScraps", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZIZ("dumpScraps", th15);
                }
                try {
                    if (c1265430ivS.LJIIZILJ.compareAndSet(false, true)) {
                        C1265400ivP.LIZ(c1265430ivS.LIZ);
                    }
                } catch (Throwable th16) {
                    CatcherTrace.reportThrowable(th16, "c.b.cr.anr1.AnrDumper", "dumpSdkInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZIZ("dumpSdkInfo", th16);
                }
                try {
                    if (c1265430ivS.LJIJ.compareAndSet(false, true)) {
                        C1265440ivT.LIZ(c1265430ivS.LIZ);
                    }
                } catch (Throwable th17) {
                    CatcherTrace.reportThrowable(th17, "c.b.cr.anr1.AnrDumper", "dumpActivityLifecycle", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZIZ("dumpActivityLifecycle", th17);
                }
                try {
                    if (c1265430ivS.LJIJI.compareAndSet(false, true)) {
                        C1265620ivl.LIZ(c1265430ivS.LIZ);
                    }
                } catch (Throwable th18) {
                    CatcherTrace.reportThrowable(th18, "c.b.cr.anr1.AnrDumper", "dumpGfxInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZIZ("dumpGfxInfo", th18);
                }
                if (C1265430ivS.LJJIIJZLJL) {
                    try {
                        if (c1265430ivS.LJIJJLI.compareAndSet(false, true)) {
                            C1265630ivm.LIZ(c1265430ivS.LIZ);
                        }
                    } catch (Throwable th19) {
                        CatcherTrace.reportThrowable(th19, "c.b.cr.anr1.AnrDumper", "dumpViewTree", "java/lang/Throwable", ProfileManager.VERSION);
                        C1263980it7.LIZIZ("dumpViewTree", th19);
                    }
                }
                try {
                    if (MonitorManager.getAppMonitor() != null && (bodyDumper = MonitorManager.getAppMonitor().getBodyDumper()) != null && c1265430ivS.LJJIII.compareAndSet(false, true)) {
                        ((C1265380ivN) bodyDumper).LIZ(c1265430ivS.LIZ);
                    }
                } catch (Throwable th20) {
                    CatcherTrace.reportThrowable(th20, "c.b.cr.anr1.AnrDumper", "dumpExtension", "java/lang/Throwable", ProfileManager.VERSION);
                }
                try {
                    if (c1265430ivS.LJJIFFI.compareAndSet(false, true)) {
                        C1264940iuf.LIZIZ();
                    }
                } catch (Throwable th21) {
                    CatcherTrace.reportThrowable(th21, "c.b.cr.anr1.AnrDumper", "dumpALog", "java/lang/Throwable", ProfileManager.VERSION);
                }
                try {
                    if (c1265430ivS.LJIL.compareAndSet(false, true)) {
                        C1265350ivK.LIZIZ(c1265430ivS.LIZ, CrashType.ANR, 0);
                    }
                } catch (Throwable th22) {
                    CatcherTrace.reportThrowable(th22, "c.b.cr.anr1.AnrDumper", "dumpCustomData", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZIZ("dumpCustomData", th22);
                }
                try {
                    if (c1265430ivS.LJJ.compareAndSet(false, true)) {
                        C1264600iu7.LIZ(c1265430ivS.LIZ, CrashType.ANR);
                    }
                } catch (Throwable th23) {
                    CatcherTrace.reportThrowable(th23, "c.b.cr.anr1.AnrDumper", "dumpCustomFile", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZIZ("dumpCustomFile", th23);
                }
                try {
                    if (c1265430ivS.LJIJJ.compareAndSet(false, true)) {
                        C1264480itv.LIZ(c1265430ivS.LIZ);
                    }
                } catch (Throwable th24) {
                    CatcherTrace.reportThrowable(th24, "c.b.cr.anr1.AnrDumper", "dumpRepairInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    C1263980it7.LIZIZ("dumpRepairInfo", th24);
                }
            }
        }
    }

    public AbstractC1265210iv6(C1265100iuv c1265100iuv, File file, long j, boolean z) {
        this.LIZ = c1265100iuv;
        this.LIZJ = j;
        File fileLIZIZ = C1265480ivX.LIZIZ(C1265480ivX.LIZIZ(file, C1265010ium.LIZ()), String.valueOf(j));
        this.LIZIZ = fileLIZIZ;
        this.LIZLLL = new C1265430ivS(j, fileLIZIZ, z);
    }
}
