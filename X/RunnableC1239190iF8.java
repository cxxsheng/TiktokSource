package X;

import android.text.TextUtils;
import com.ss.android.legoimpl.BusinessToolsTask;
import com.ss.android.sdk.app.AbTestSdkInitTask;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.experiment.ColdBootInitPlayerKitAsyncAB;
import com.ss.android.ugc.aweme.experiment.EnableFrescoLazyExperiment;
import com.ss.android.ugc.aweme.experiment.InitPushEnsureOptExperiment;
import com.ss.android.ugc.aweme.experiment.LaunchConfigTaskOptExperiment3030;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoDisableEnsureFrescoTaskOpt;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import com.ss.android.ugc.aweme.legoImp.task.IndexServiceRouterTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.MiraHookTask;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.PlayerKitInitTask;
import com.ss.android.ugc.aweme.legoImp.task.main_push.InitPushTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "逻辑已废弃，不能在此处新增逻辑，业务内部自身保证ensure")
/* renamed from: X.0iF8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1239190iF8 implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            NimbleWorker.checkPointStartLock(0);
            LIZIZ();
        } finally {
            NimbleWorker.checkPointEndLock(0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v36, types: [T, kotlin.Unit] */
    public static void LIZIZ() {
        System.currentTimeMillis();
        if ((EnableFrescoLazyExperiment.LIZ() == 0 || EnableFrescoLazyExperiment.LIZ() == 3) && !((Boolean) ABFrescoDisableEnsureFrescoTaskOpt.LIZ.getValue()).booleanValue() && ProcessRuntime.INSTANCE.checkProcess(1)) {
            RunnableC1239210iFA runnableC1239210iFA = RunnableC1239210iFA.a;
            if (!BizDegradeStrategy.LJFF("FrescoTask")) {
                boolean zIsEmpty = true ^ TextUtils.isEmpty("method_fresco_ensure_duration");
                if (zIsEmpty) {
                    C997103oM.LIZ.LIZLLL("method_fresco_ensure_duration", false);
                }
                runnableC1239210iFA.run();
                if (zIsEmpty) {
                    C997103oM.LIZ.LJI("method_fresco_ensure_duration", false);
                }
            }
        }
        if (C1239200iF9.LIZIZ == null) {
            C1239200iF9.LIZIZ = new BusinessToolsTask();
        }
        BusinessToolsTask businessToolsTask = C1239200iF9.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(businessToolsTask, "getBusinessToolsTask(...)");
        LIZ(businessToolsTask, "method_business_tools_ensure_duration");
        if (!((Boolean) LaunchConfigTaskOptExperiment3030.LIZLLL.getValue()).booleanValue()) {
            if (C1239200iF9.LJ == null) {
                C1239200iF9.LJ = new IndexServiceRouterTask();
            }
            IndexServiceRouterTask indexServiceRouterTask = C1239200iF9.LJ;
            Intrinsics.checkNotNullExpressionValue(indexServiceRouterTask, "getIndexServiceRouterTask(...)");
            LIZ(indexServiceRouterTask, null);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (InitPushEnsureOptExperiment.LIZ() == 0) {
                if (C1239200iF9.LJI == null) {
                    C1239200iF9.LJI = new InitPushTask();
                }
                InitPushTask initPushTask = C1239200iF9.LJI;
                Intrinsics.checkNotNullExpressionValue(initPushTask, "getPushInitTask(...)");
                LIZ(initPushTask, "method_init_push_duration");
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (((Boolean) ColdBootInitPlayerKitAsyncAB.LIZIZ.getValue()).booleanValue()) {
            if (C1239200iF9.LJIIIIZZ == null) {
                C1239200iF9.LJIIIIZZ = new PlayerKitInitTask();
            }
            PlayerKitInitTask playerKitInitTask = C1239200iF9.LJIIIIZZ;
            Intrinsics.checkNotNullExpressionValue(playerKitInitTask, "getInitPlayerKitTask(...)");
            LIZ(playerKitInitTask, "method_int_player_kit_ensure_duration");
        }
        if (C1239200iF9.LJII == null) {
            C1239200iF9.LJII = new MiraHookTask();
        }
        MiraHookTask miraHookTask = C1239200iF9.LJII;
        Intrinsics.checkNotNullExpressionValue(miraHookTask, "getMiraHookTask(...)");
        LIZ(miraHookTask, null);
        if (C1239200iF9.LIZJ == null) {
            C1239200iF9.LIZJ = new AbTestSdkInitTask();
        }
        AbTestSdkInitTask abTestSdkInitTask = C1239200iF9.LIZJ;
        Intrinsics.checkNotNullExpressionValue(abTestSdkInitTask, "getAbTestSdkInitTask(...)");
        LIZ(abTestSdkInitTask, "method_absdk_ensure_duration");
    }

    public static void LIZ(LegoRunStateTask legoRunStateTask, String str) {
        String strKey = legoRunStateTask.key();
        Intrinsics.checkNotNullExpressionValue(strKey, "key(...)");
        if (BizDegradeStrategy.LJFF(strKey)) {
            return;
        }
        boolean z = !TextUtils.isEmpty(str);
        if (z) {
            C997103oM.LIZ.LIZLLL(str, false);
        }
        Lego.INSTANCE.ensureTask(legoRunStateTask);
        if (z) {
            C997103oM.LIZ.LJI(str, false);
        }
    }
}
