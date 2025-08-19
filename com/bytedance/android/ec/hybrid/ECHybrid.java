package com.bytedance.android.ec.hybrid;

import X.C0N4J;
import X.C0NFR;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.impl.HybridHostService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.service.IECFontService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybrid {
    public static final ECHybrid INSTANCE = new ECHybrid();
    public static volatile IHybridHostService LIZ;
    public static volatile ExecutorService LIZIZ;

    static {
        new ArrayList();
    }

    public static ExecutorService LIZIZ() {
        ExecutorService executorService = LIZIZ;
        if (executorService == null) {
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
            Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor(...)");
            return executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
        }
        return executorService;
    }

    public final C0N4J LIZJ() {
        IHybridHostService iHybridHostServiceObtainECHostService = obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null) {
            return iHybridHostServiceObtainECHostService.getIHybridHostKVService();
        }
        return null;
    }

    public final IHybridHostABService abService() {
        IHybridHostService iHybridHostServiceObtainECHostService = obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null) {
            return iHybridHostServiceObtainECHostService.getHostAB();
        }
        return null;
    }

    public final IECFontService LIZ() {
        IHybridECSdkService hybridECSdkService;
        IHybridHostService iHybridHostServiceObtainECHostService = obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hybridECSdkService = iHybridHostServiceObtainECHostService.getHybridECSdkService()) != null) {
            return hybridECSdkService.LIZJ();
        }
        return null;
    }

    public final IHybridLynxHostService LIZLLL() {
        IHybridLynxHostService hybridLynxHostService;
        IHybridHostService iHybridHostServiceObtainECHostService = obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hybridLynxHostService = iHybridHostServiceObtainECHostService.getHybridLynxHostService()) != null) {
            return hybridLynxHostService;
        }
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ec.core.widget.liveboxview.HybridLynxHostServiceImpl").newInstance();
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService");
            return (IHybridLynxHostService) objNewInstance;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.ech10", "trgapplyhosserbref1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZIZ(C0NFR.LIZIZ, "reflect get hybrid app lynx host service error");
            return null;
        }
    }

    public final IHybridHostService obtainECHostService() {
        IHybridHostService iHybridHostService;
        IHybridHostService iHybridHostService2 = LIZ;
        if (iHybridHostService2 != null) {
            return iHybridHostService2;
        }
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ec.host.impl.HybridHostService").newInstance();
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.android.ec.hybrid.hostapi.IHybridHostService");
            iHybridHostService = (IHybridHostService) objNewInstance;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.ech10", "trgapphosserbref1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            iHybridHostService = null;
        }
        LIZ = iHybridHostService;
        return LIZ;
    }

    public static void LJFF(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (LIZIZ != null) {
            ExecutorService executorService = LIZIZ;
            if (executorService != null) {
                executorService.submit(task);
                return;
            }
            return;
        }
        Schedulers.io().scheduleDirect(task);
    }

    public static void LJ(HybridHostService hostService, ExecutorService executorService) {
        Intrinsics.checkNotNullParameter(hostService, "hostService");
        LIZ = hostService;
        LIZIZ = executorService;
    }
}
