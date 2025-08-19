package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.trace.PushTraceSceneType;
import com.bytedance.common.process.cross.CrossProcessHelper;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.push.client.intelligence.FeatureCollectionHelper;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0HWh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446560HWh {
    public static volatile C446560HWh LIZJ;
    public boolean LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static C446560HWh LIZIZ() {
        if (LIZJ == null) {
            synchronized (C446560HWh.class) {
                if (LIZJ == null) {
                    LIZJ = new C446560HWh();
                }
            }
        }
        return LIZJ;
    }

    public final void LJFF() {
        if (PushCommonSupport.getInstance().getPushConfigurationService().keepOldInitTimeCost()) {
            LJII(C447790HaQ.LJJJJIZL.LIZ);
        } else {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HY8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C446560HWh c446560HWh = this.a;
                    Application application = C447790HaQ.LJJJJIZL.LIZ;
                    c446560HWh.getClass();
                    C446560HWh.LJII(application);
                }
            });
        }
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HYO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeatureCollectionHelper.getInstance(C447790HaQ.LJJJJIZL.LIZ);
            }
        });
    }

    public static void LIZLLL() {
        C0HZA.LIZIZ("ProcessLifeCycleObserver", "[onInitOnProcessIsolationProtectedMode]");
        if (C0HVG.a == null) {
            synchronized (C0HVG.class) {
                if (C0HVG.a == null) {
                    C0HVG.a = new C0HVG();
                }
            }
        }
        C0HVG c0hvg = C0HVG.a;
        Application application = C447790HaQ.LJJJJIZL.LIZ;
        c0hvg.getClass();
        if (ToolUtils.LJJIFFI(application) || ToolUtils.LJJIIZ(application)) {
            CrossProcessHelper.getInstance().registerMethodObserver(c0hvg);
        }
        if (!C447790HaQ.LJJJJIZL.LJJJI) {
            LJ();
        }
    }

    public static void LJ() {
        C0HZA.LIZIZ("ProcessLifeCycleObserver", "[onInitOnProcessIsolationProtectedMode]");
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HYV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CrossProcessHelper.getInstance();
            }
        });
        if (PushCommonSupport.getInstance().getPushConfigurationService().keepOldInitTimeCostV2()) {
            C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
            if (c0hz3.LJIIL == null) {
                synchronized (c0hz3) {
                    if (c0hz3.LJIIL == null) {
                        c0hz3.LJIIL = new C449670HdS();
                    }
                }
            }
            c0hz3.LJIIL.LIZJ(C447790HaQ.LJJJJIZL.LIZ);
        } else {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HY0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0HZ3 c0hz32 = C0HZ3.LJIJJLI;
                    if (c0hz32.LJIIL == null) {
                        synchronized (c0hz32) {
                            if (c0hz32.LJIIL == null) {
                                c0hz32.LJIIL = new C449670HdS();
                            }
                        }
                    }
                    c0hz32.LJIIL.LIZJ(C447790HaQ.LJJJJIZL.LIZ);
                }
            });
        }
        if (PushCommonSupport.getInstance().getPushConfigurationService().keepOldInitTimeCostV2()) {
            PushServiceManager.get().getIAllianceService().onInitOnProcessIsolationProtectedMode();
        } else {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HYC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PushServiceManager.get().getIAllianceService().onInitOnProcessIsolationProtectedMode();
                }
            });
        }
    }

    public final void LIZ() {
        if (this.LIZIZ.getAndSet(true)) {
            return;
        }
        PushServiceManager.get().getPushTraceExternalService().getTraceScene(PushTraceSceneType.ALLIANCE_WAKEUP).enterNode("do_on_worker_process", "The logic of the worker process is executed");
        C0HZA.LIZIZ("NON_MAIN_PROCESS_START_CONTROL", "ProcessLifeCycleObserver--> doOnWorkerProcess:start alliance");
        PushServiceManager.get().getIAllianceService().onWorkerApplicationStart();
        C0HZA.LIZIZ("NON_MAIN_PROCESS_START_CONTROL", "ProcessLifeCycleObserver--> doOnWorkerProcess:start old red badge");
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HA9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PushServiceManager.get().getIRedBadgeExternalService().startOnWorkerProcess(C0HA3.LIZ);
            }
        });
    }

    public static void LIZJ() {
        C447790HaQ c447790HaQ = C447790HaQ.LJJJJIZL;
        if (!c447790HaQ.LJJIL) {
            C0HIB c0hib = c447790HaQ.LJIL;
            if (c0hib != null) {
                C0HKM.LIZIZ(C0HIB.class, c0hib);
                C447790HaQ.LJJJJIZL.LJIL.LJJJJIZL();
            }
            PushServiceManager.get().getPushExternalService().getIMultiProcessMonitor().init(C447790HaQ.LJJJJIZL.LIZ);
            PushServiceManager.get().getPushTraceExternalService().getTraceScene(PushTraceSceneType.ALLIANCE_WAKEUP).enterNode("process_start", "process start");
        }
        C0HKW.LJ().a = C447790HaQ.LJJJJIZL.LJIIJJI;
        C0HKW.LJ().LIZJ(C447790HaQ.LJJJJIZL.LIZ);
        PushServiceManager.get().getIAllianceService().onApplicationInit(String.valueOf(C447790HaQ.LJJJJIZL.LIZIZ), C447790HaQ.LJJJJIZL.LIZ);
        if (!ToolUtils.LJJIIZ(C447790HaQ.LJJJJIZL.LIZ)) {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HWT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PushServiceManager.get().getAliveMonitorService().monitorAssociationStart(C447790HaQ.LJJJJIZL.LIZ);
                }
            });
        }
        C0HBG.LIZ();
    }

    public static void LJII(Context context) {
        ToolUtils.LJJIJLIJ(context, "com.xiaomi.push.service.receivers.MIPushMessageHandler", true);
        ToolUtils.LJJIJLIJ(context, "com.xiaomi.push.service.receivers.SmpMIPushMessageHandler", false);
        ToolUtils.LJJIJLIJ(context, "com.xiaomi.push.service.receivers.WidgetProviderMIPushMessageHandler", false);
        ToolUtils.LJJIJLIJ(context, "com.heytap.msp.push.service.DataMessageCallbackService", true);
        ToolUtils.LJJIJLIJ(context, "com.heytap.msp.push.service.SmpDataMessageCallbackService", false);
        ToolUtils.LJJIJLIJ(context, "com.heytap.msp.push.service.CompatibleDataMessageCallbackService", true);
        ToolUtils.LJJIJLIJ(context, "com.heytap.msp.push.service.SmpCompatibleDataMessageCallbackService", false);
    }

    public final void LJI(Context context) {
        PushServiceManager.get().getPushTraceExternalService().getTraceScene(PushTraceSceneType.ALLIANCE_WAKEUP).enterNode("lifecycle_start", "Start of LifeCycle");
        C0HZA.LIZIZ("ProcessLifeCycleObserver", "on com.bytedance.push.ProcessLifeCycleObserver.start");
        C0HKW.LJ().onStart();
        PushServiceManager.get().getPullExternalService().initOnApplication();
        boolean z = true;
        if (ToolUtils.LJJIFFI(context)) {
            if (!PushCommonSupport.getInstance().getPushConfigurationService().keepOldInitTimeCost()) {
                if (((C0HZ1) C0HZ3.LJIJJLI.LJIIJ()).c != ToolUtils.LJII(context)) {
                    z = false;
                }
                this.LIZ = z;
            }
            if (this.LIZ) {
                LIZ();
                return;
            }
            return;
        }
        if (ToolUtils.LJJIIZ(context) || ((C0HZ1) C0HZ3.LJIJJLI.LJIIJ()).c != ToolUtils.LJII(context)) {
            return;
        }
        LIZ();
    }
}
