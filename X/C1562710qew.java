package X;

import O.O;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.HybridEnvironment;
import com.bytedance.lynx.hybrid.HybridKit;
import com.bytedance.lynx.hybrid.IKitInitParam;
import com.bytedance.lynx.hybrid.LynxKitView;
import com.bytedance.lynx.hybrid.base.BaseInfoConfig;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.init.LynxConfig;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.resource.config.GeckoConfig;
import com.bytedance.lynx.hybrid.service.impl.HybridService;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.lynx.service.LynxServiceInitializer;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.lynx.service.impl.LynxKitInitParamWrapper;
import com.bytedance.lynx.service.model.HybridKitServiceConfig;
import com.bytedance.lynx.service.model.ILynxKitInitParam;
import com.bytedance.lynx.service.model.LynxServiceConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.legoImp.task.LynxServiceInitTask;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0qew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562710qew implements ILynxKitService {
    @Override // com.bytedance.lynx.service.api.ILynxKitService
    public final ILynxKitInitParam getLynxKitInitParamsInstance() {
        return new LynxKitInitParamWrapper(0);
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [X.0qga] */
    @Override // com.bytedance.lynx.service.api.ILynxKitService
    public final void ensureInitializeLynxService() {
        AnnieX.INSTANCE.getClass();
        if (!AnnieX.LIZLLL()) {
            LynxServiceInitTask.Companion.LIZ();
        }
        AtomicBoolean atomicBoolean = C1563360qfz.LIZIZ;
        boolean z = false;
        if (atomicBoolean.compareAndSet(false, true)) {
            HybridKitServiceConfig hybridKitServiceConfig = C1563360qfz.LIZ;
            if (hybridKitServiceConfig != null) {
                try {
                    boolean z2 = hybridKitServiceConfig.LJIIIZ;
                    boolean z3 = hybridKitServiceConfig.LJIIIIZZ;
                    LynxConfig.Builder builder = new LynxConfig.Builder(hybridKitServiceConfig.LIZ);
                    builder.LIZ = z2;
                    C1562990qfO.LIZ = z3;
                    LynxConfig lynxConfig = new LynxConfig(builder.LIZIZ, builder.LIZJ, builder.LIZLLL, builder.LJ, builder.LIZ);
                    C1562160qe3 c1562160qe3 = new C1562160qe3(hybridKitServiceConfig.LIZJ, CollectionsKt__CollectionsKt.emptyList(), new GeckoConfig(hybridKitServiceConfig.LIZIZ, "offlineX", z, z, 12, null));
                    InterfaceC1563530qgG interfaceC1563530qgG = new InterfaceC1563530qgG() { // from class: X.0qg6
                        @Override // X.InterfaceC1563530qgG
                        public final C1521960pbD LIZ() {
                            return new C1521960pbD();
                        }
                    };
                    BaseInfoConfig baseInfoConfig = new BaseInfoConfig("CN", hybridKitServiceConfig.LIZLLL, hybridKitServiceConfig.LJ, hybridKitServiceConfig.LJI, hybridKitServiceConfig.LJIIIIZZ);
                    String str = hybridKitServiceConfig.LJ;
                    if (str != null) {
                        baseInfoConfig.put((Object) "appVersion", (Object) str);
                    }
                    String str2 = hybridKitServiceConfig.LJII;
                    if (str2 != null) {
                        baseInfoConfig.put((Object) "channel", (Object) str2);
                    }
                    String str3 = hybridKitServiceConfig.LJFF;
                    if (str3 != null) {
                        baseInfoConfig.put((Object) "updateVersionCode", (Object) str3);
                    }
                    C0NEI c0nei = hybridKitServiceConfig.LJIIJ;
                    ?? r2 = new Object() { // from class: X.0qga
                    };
                    C1562960qfL c1562960qfL = new C1562960qfL(baseInfoConfig);
                    c1562960qfL.LIZ = lynxConfig;
                    c1562960qfL.LIZJ = interfaceC1563530qgG;
                    c1562960qfL.LIZIZ = c1562160qe3;
                    c1562960qfL.LIZLLL = r2;
                    if (c0nei != null) {
                        c1562960qfL.LJ = c0nei;
                    }
                    C1563730qga c1563730qga = c1562960qfL.LIZLLL;
                    InterfaceC1563750qgc interfaceC1563750qgc = c1562960qfL.LIZ;
                    C1562870qfC c1562870qfC = new C1562870qfC(baseInfoConfig, c1563730qga, interfaceC1563750qgc, c1562960qfL.LIZIZ, c1562960qfL.LIZJ, c1562960qfL.LJ);
                    Function0<Unit> function0 = hybridKitServiceConfig.LJIIJJI;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    HybridService.LIZJ.getClass();
                    if (C1563860qgn.LIZIZ().LIZIZ(InterfaceC1563480qgB.class, "hybridkit_default_bid") == null) {
                        C1563860qgn.LIZIZ().LIZ("hybridkit_default_bid", InterfaceC1563480qgB.class, new C1563210qfk(interfaceC1563530qgG));
                    }
                    C1562900qfF c1562900qfF = HybridKit.LIZIZ;
                    Application application = hybridKitServiceConfig.LIZ;
                    c1562900qfF.getClass();
                    C1562530qee.LIZ = c1562870qfC;
                    HybridEnvironment.LJI.getClass();
                    HybridEnvironment hybridEnvironmentLIZ = C1562830qf8.LIZ();
                    hybridEnvironmentLIZ.LIZLLL = baseInfoConfig;
                    hybridEnvironmentLIZ.LJ = interfaceC1563750qgc;
                    hybridEnvironmentLIZ.LIZIZ = application;
                    hybridEnvironmentLIZ.LIZ = baseInfoConfig.isDebug();
                    synchronized (c1562900qfF) {
                        C1562730qey.LIZIZ.LIZ();
                    }
                    c1562900qfF.LIZ();
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ly.se.HybridKitServiceInitializer", "ensini", "java/lang/Throwable", ProfileManager.VERSION);
                    C1563360qfz.LIZIZ.set(false);
                    InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LynxService Init Failed, ");
                    sb.append(th.getMessage());
                    C595820NIj.LIZ(LogLevel.E, StringBuilderCache.release(sb), "HybridKitServiceInitializer");
                    return;
                }
            }
            atomicBoolean.set(false);
            throw new RuntimeException("call function 'initialize' first");
        }
    }

    @Override // com.bytedance.lynx.service.api.ILynxKitService
    public final void LIZ(HybridKitServiceConfig hybridKitServiceConfig) {
        Object objCreateFailure;
        C1563360qfz.LIZ = hybridKitServiceConfig;
        try {
            LynxServiceConfig.Builder builder = new LynxServiceConfig.Builder(hybridKitServiceConfig.LIZ);
            String appId = hybridKitServiceConfig.LIZLLL;
            Intrinsics.checkNotNullParameter(appId, "appId");
            builder.LJ = appId;
            String appVersion = hybridKitServiceConfig.LJ;
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            builder.LJFF = appVersion;
            builder.LIZIZ(hybridKitServiceConfig.LJI);
            builder.LIZLLL = "CN";
            String host = hybridKitServiceConfig.LIZJ;
            Intrinsics.checkNotNullParameter(host, "host");
            builder.LIZIZ = host;
            String accessKey = hybridKitServiceConfig.LIZIZ;
            Intrinsics.checkNotNullParameter(accessKey, "accessKey");
            builder.LIZJ = "offlineX";
            builder.LJIIIZ = "https://mon.zijieapi.com";
            String channel = hybridKitServiceConfig.LJII;
            Intrinsics.checkNotNullParameter(channel, "channel");
            builder.LJI = channel;
            String updateVersionCode = hybridKitServiceConfig.LJFF;
            Intrinsics.checkNotNullParameter(updateVersionCode, "updateVersionCode");
            builder.LJII = updateVersionCode;
            builder.LJIIJJI = "https://is.snssdk.com/service/settings/v3/";
            LynxServiceInitializer.INSTANCE.initialize(builder.LIZ());
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.se.HybridKitServiceInitializer", "initLynxService", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            C595820NIj.LIZ(LogLevel.E, O.C("initLynxService failed, ", thM1869exceptionOrNullimpl.getMessage()), "HybridKitServiceInitializer");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.lynx.service.api.ILynxKitService
    public final void LIZIZ(IKitView iKitView, String str, String str2) {
        if (iKitView instanceof LynxKitView) {
            LynxViewMonitor.Companion.getINSTANCE().LIZ((LynxView) iKitView, str, str2);
        }
    }

    @Override // com.bytedance.lynx.service.api.ILynxKitService
    public final IKitView createKitView(String str, HybridContext hybridContext, Context context, IHybridKitLifeCycle iHybridKitLifeCycle) {
        HybridKitType type;
        HybridKitType hybridKitType;
        IKitInitParam iKitInitParam = hybridContext.LIZLLL;
        if (iKitInitParam == null || (type = iKitInitParam.getType()) == null) {
            type = HybridKitType.LYNX;
        }
        if (type == HybridKitType.LYNX) {
            IKitInitParam iKitInitParam2 = hybridContext.LIZLLL;
            if (!(iKitInitParam2 instanceof LynxKitInitParamWrapper)) {
                iKitInitParam2 = null;
            }
            LynxKitInitParamWrapper lynxKitInitParamWrapper = (LynxKitInitParamWrapper) iKitInitParam2;
            if (lynxKitInitParamWrapper != null) {
                hybridContext.setHybridParams(lynxKitInitParamWrapper.LIZLLL);
                if (lynxKitInitParamWrapper.LIZIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("&use_forest=1");
                    str = StringBuilderCache.release(sb);
                }
            }
        } else {
            IKitInitParam iKitInitParam3 = hybridContext.LIZLLL;
            if (!(iKitInitParam3 instanceof C1562840qf9)) {
                iKitInitParam3 = null;
            }
            C1562840qf9 c1562840qf9 = (C1562840qf9) iKitInitParam3;
            if (c1562840qf9 != null) {
                hybridContext.setHybridParams(c1562840qf9.LIZIZ);
            }
        }
        HybridKit.LIZIZ.getClass();
        Lazy lazy = HybridKit.LIZ;
        KProperty[] kPropertyArr = C1562900qfF.LIZ;
        for (InterfaceC617430O3m interfaceC617430O3m : (InterfaceC617430O3m[]) lazy.getValue()) {
            HybridKitType viewType = interfaceC617430O3m.getViewType();
            Uri uri = Uri.parse(str);
            Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(url)");
            int i = C1563080qfX.LIZ[C1563050qfU.LIZ(uri).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        hybridKitType = HybridKitType.LYNX;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    hybridKitType = HybridKitType.WEB;
                }
            } else {
                hybridKitType = HybridKitType.UNKNOWN;
            }
            if (viewType == hybridKitType) {
                return interfaceC617430O3m.createKitView(str, hybridContext, context, iHybridKitLifeCycle);
            }
        }
        return null;
    }
}
