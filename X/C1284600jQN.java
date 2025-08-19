package X;

import android.app.Application;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.PerfConfig;
import com.bytedance.apm.block.evil.EvilMethodSwitcher;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.monitor.collector.LockMonitorManager;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.bytedance.perf.monitor.EvilMethodTracer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0jQN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284600jQN {
    public static C1286050jSi LIZ;
    public static boolean LIZIZ;

    public static void LIZIZ() {
        C1286050jSi c1286050jSi = new C1286050jSi("start_trace", "launch_stats");
        LIZ = c1286050jSi;
        c1286050jSi.LIZ = System.currentTimeMillis();
        if (ApmContext.isMainProcessSimple()) {
            boolean zIsOpenLaunchEvilMethod = EvilMethodSwitcher.isOpenLaunchEvilMethod();
            LIZIZ = zIsOpenLaunchEvilMethod;
            if (zIsOpenLaunchEvilMethod) {
                synchronized (C1285200jRL.class) {
                    if (!C1285200jRL.LIZ) {
                        C1285200jRL.LIZ = true;
                        if (!C1285200jRL.LIZIZ) {
                            C1285200jRL.LIZIZ = true;
                            EvilMethodTracer.setEvilThresholdMs(EvilMethodSwitcher.getLaunchEvilThresholdMs());
                            EvilMethodTracer.setIsEvilMethodTraceEnable(true);
                            if (EvilMethodSwitcher.isMessageKeyEnable()) {
                                PerfConfig.setReportMessage();
                            }
                            MainThreadMonitor.LJJII.LJI();
                            C1286040jSh.LJII();
                            EvilMethodTracer.isMethodTraced = true;
                            EvilMethodTracer evilMethodTracer = new EvilMethodTracer(EvilMethodSwitcher.isLaunchLimitEvilMethodDepth(), true);
                            C1285200jRL.LIZJ = evilMethodTracer;
                            evilMethodTracer.startTrace();
                            C1285850jSO.LIZLLL(true, "launch", null);
                            TransmitHandler transmitHandler = new TransmitHandler();
                            QmiHandler.setName2(transmitHandler, "LaunchEvilMethodManager_startMonitorEvilMethod");
                            transmitHandler.postDelayed(new Runnable() { // from class: X.0jS9
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1285200jRL.LIZIZ();
                                }
                            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                        }
                        FpsTracer.addScene("app_launch_evil_method_scene_apm_2");
                    }
                }
            }
        }
    }

    public static synchronized void LIZ(long j) {
        if (!PerfMonitorManager.getInstance().hasInited()) {
            Application application = C1284350jPy.LIZIZ;
            if (application == null) {
                return;
            }
            C464340I2r.LIZIZ(application);
            C1285290jRU c1285290jRU = new C1285290jRU();
            c1285290jRU.LJFF = C464340I2r.LJ;
            c1285290jRU.LIZ = true;
            c1285290jRU.LIZJ = true;
            PerfMonitorManager.getInstance().init(application, new C1284740jQb(c1285290jRU));
        }
        LockMonitorManager.startLockDetect(j);
    }
}
