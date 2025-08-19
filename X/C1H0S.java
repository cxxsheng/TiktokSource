package X;

import Y.AContinuationS269S0000000_27;
import Y.AContinuationS272S0000000_50;
import Y.AContinuationS695S0100000_51;
import android.os.Process;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.alog.Alog;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.gc.GCMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.AnrThreadPriorityOptV2;
import com.bytedance.sysoptimizer.GetHeldByThreadOpt;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import com.bytedance.timon_monitor_impl.MonitorBusinessServiceImpl;
import com.ss.android.agilelogger.ALog;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.experiment.ANRFrescoDelayWriteDiskAB;
import com.ss.android.ugc.aweme.experiment.ANRTimonOptAB;
import com.ss.android.ugc.aweme.experiment.AnrLockThreadPriortyOpt;
import com.ss.android.ugc.aweme.experiment.AnrRestoreOpt;
import com.ss.android.ugc.aweme.experiment.AnrSoftOptAB;
import com.ss.android.ugc.aweme.lancet.ALogLancet;
import com.ss.android.ugc.aweme.legoImp.task.AnrOptTask;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppAnrOpt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;

/* renamed from: X.1H0S, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H0S implements AnrListener {
    public boolean a = AnrOptTask.k.booleanValue();
    public long b = 0;
    public final /* synthetic */ AnrOptTask c;

    public C1H0S(AnrOptTask anrOptTask) {
        this.c = anrOptTask;
    }

    @Override // com.bytedance.sysoptimizer.anr.AnrListener
    public final void onAnrChange(boolean z, int i, AnrManager.AnrReason anrReason) {
        int i2;
        try {
            if (z) {
                if (AnrOptTask.r && System.currentTimeMillis() - this.b > 2500) {
                    this.b = System.currentTimeMillis();
                    PerfLockBooster.boostByFrameworkPerfLock(AppContextManager.INSTANCE.getApplicationContext(), AnrOptTask.l.LIZIZ, null, 2500);
                }
                if (AnrOptTask.C) {
                    this.c.getClass();
                    try {
                        Process.setThreadPriority(Process.myPid(), -20);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.anr5", "maithopt", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
                if (AnrOptTask.z && !AnrOptTask.A) {
                    AnrOptTask.A = true;
                    C1889150z9S.setDelayWriteDisk(true, ((Number) ANRFrescoDelayWriteDiskAB.LIZ.getValue()).intValue());
                    Task.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT).continueWith(new Continuation() { // from class: X.1H0T
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            C1889150z9S.setDelayWriteDisk(false, 0L);
                            AnrOptTask.A = false;
                            return null;
                        }
                    });
                }
                if (this.c.b.getEnable() && i >= this.c.b.getAnrLevel() && !AnrOptTask.E) {
                    AnrOptTask.E = true;
                    Downloader.getInstance(this.c.a).sleepDownloadingTask();
                    Task.delay(this.c.b.getDelayTimeS() * Constants.ASSEMBLE_PUSH_RETRY_INTERVAL).continueWith(new AContinuationS695S0100000_51(this, 4));
                }
                if (this.c.c.getEnable()) {
                    AnrThreadPriorityOptV2.getInstance().setThreadPriority();
                }
                if (AnrOptTask.D) {
                    try {
                        GetHeldByThreadOpt.ThreadData threadDataForLockMonitor = GetHeldByThreadOpt.getThreadDataForLockMonitor(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
                        if (threadDataForLockMonitor.thread != null && !threadDataForLockMonitor.deadLock && !threadDataForLockMonitor.countException) {
                            int threadPriority = Process.getThreadPriority(threadDataForLockMonitor.tid);
                            AnrOptTask anrOptTask = this.c;
                            int i3 = anrOptTask.e;
                            if (i3 == -1 && i3 != (i2 = threadDataForLockMonitor.tid)) {
                                anrOptTask.d = threadPriority;
                                anrOptTask.e = i2;
                            }
                            if (threadPriority > -16) {
                                Process.setThreadPriority(anrOptTask.e, ((Number) AnrLockThreadPriortyOpt.LIZ.getValue()).intValue());
                                Task.delay(1000L).continueWith(new AContinuationS695S0100000_51(this, threadDataForLockMonitor, 5));
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.AnrOptTask$5", "onAnrChange", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                if (AnrOptTask.F && (((Number) AnrSoftOptAB.LIZ.getValue()).intValue() != 1 || anrReason.getReason() == 1 || anrReason.getReason() == 5 || anrReason.getReason() == 7 || anrReason.getReason() == 2)) {
                    GCMonitor.getInstance().setClearSoft(true);
                }
                if (AnrOptTask.x && i == AnrOptTask.y) {
                    MiniAppAnrOpt.INSTANCE.getClass();
                    MiniAppAnrOpt.LIZIZ = true;
                }
                if (AnrOptTask.G) {
                    System.gc();
                }
                if (AnrOptTask.B && i == ((Number) ANRTimonOptAB.LIZ.getValue()).intValue()) {
                    MonitorBusinessServiceImpl.LIZ().LJIIL(true);
                }
                Lazy lazy = AnrRestoreOpt.LIZ;
                if (((Number) lazy.getValue()).intValue() > 0 && i == ((Number) lazy.getValue()).intValue()) {
                    this.c.getClass();
                    AnrOptTask.LIZJ();
                }
                if (this.a == AnrOptTask.k.booleanValue()) {
                    if (AnrOptTask.p) {
                        ALog.e("AnrOptTask", "ANR coming...disableALogTemporarily");
                        ALogLancet.disableALogTemporarily();
                    }
                    if (AnrOptTask.q) {
                        ALog.e("AnrOptTask", "ANR coming...disableNativeALog");
                        Task.delay(100L).continueWith(new AContinuationS272S0000000_50(1));
                    }
                    if (AnrOptTask.s) {
                        JatoXL.lightJitBlockStart();
                        Task.delay(5000L).continueWith(new Continuation() { // from class: X.1BNQ
                            @Override // bolts.Continuation
                            public final Object then(Task task) {
                                JatoXL.lightJitBlockStop();
                                return null;
                            }
                        });
                    }
                    if (AnrOptTask.f10977t && ((int) (System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ)) > 300000) {
                        JatoXL.setDisableGcBlocker(true);
                    }
                    if (AnrOptTask.w) {
                        C1267510iyo.LIZ(AsyncTaskManagerType.IO).LIZIZ();
                        C1267510iyo.LIZ(AsyncTaskManagerType.CPU).LIZIZ();
                        C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT).LIZIZ();
                        Task.delay(50000L).continueWith(new AContinuationS269S0000000_27(1));
                    }
                    if (AnrOptTask.v) {
                        Npth.pause();
                        Task.delay(50000L).continueWith(new AContinuationS269S0000000_27(2));
                    }
                    this.a = AnrOptTask.j.booleanValue();
                    return;
                }
                return;
            }
            if (this.a == AnrOptTask.j.booleanValue()) {
                if (AnrOptTask.p) {
                    ALogLancet.enableALog();
                    ALog.e("AnrOptTask", "ANR restore...enableALog");
                }
                if (AnrOptTask.q) {
                    Alog.LJIILLIIL(0);
                    ALog.e("AnrOptTask", "ANR restore...enableNativeALog");
                }
                if (AnrOptTask.C) {
                    this.c.getClass();
                    try {
                        Process.setThreadPriority(Process.myPid(), -10);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.anr5", "maithopt", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    }
                }
                if (AnrOptTask.x) {
                    MiniAppAnrOpt.INSTANCE.getClass();
                    MiniAppAnrOpt.LIZ();
                }
                if (AnrOptTask.B) {
                    MonitorBusinessServiceImpl.LIZ().LJIIL(false);
                }
                if (AnrOptTask.f10977t) {
                    JatoXL.setDisableGcBlocker(false);
                }
                if (this.c.c.getEnable() && this.c.c.getRestore()) {
                    AnrThreadPriorityOptV2.getInstance().restoreThreadPriority();
                }
                this.a = AnrOptTask.k.booleanValue();
                return;
            }
            return;
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.le.ta.AnrOptTask$5", "onAnrChange", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
        }
        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.le.ta.AnrOptTask$5", "onAnrChange", "java/lang/Throwable", ProfileManager.VERSION);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
    }
}
