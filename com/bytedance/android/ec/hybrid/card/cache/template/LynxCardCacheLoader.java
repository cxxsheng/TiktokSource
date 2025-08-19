package com.bytedance.android.ec.hybrid.card.cache.template;

import X.C0N5R;
import X.C0N5V;
import X.C0N5W;
import X.C0NB7;
import X.C0NBF;
import X.C592370N5c;
import X.C593770NAm;
import X.C593780NAn;
import X.C593820NAr;
import X.C593830NAs;
import X.C593850NAu;
import X.C593900NAz;
import X.C593910NBa;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCardBridgeInfoRegistry;
import com.bytedance.android.ec.hybrid.card.impl.HybridKitLifeCycleImpl;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardUtil;
import com.bytedance.android.ec.hybrid.monitor.ECHybridMonitorUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.bridge.cn.IBridgeInfoRegistry;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.param.LoadSession;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.LynxView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class LynxCardCacheLoader {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(37));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(36));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0NAn, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle] */
    public final void LIZ(C593770NAm params, final C0NBF result) {
        boolean z;
        boolean z2;
        int i;
        IKitView iKitViewCreateKitView;
        Integer num;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            ILynxKitService iLynxKitService = (ILynxKitService) this.LIZ.getValue();
            if (iLynxKitService != null) {
                iLynxKitService.ensureInitializeLynxService();
            }
            String str = params.LIZ;
            Uri element = Uri.parse(str);
            C592370N5c c592370N5c = params.LJIJ;
            if (c592370N5c != null) {
                Intrinsics.checkNotNullExpressionValue(element, "element");
                element = ECLynxBuildUtilKt.LIZJ(element, c592370N5c);
            }
            Map<String, Integer> map = params.LJIJJ;
            if (map != null && map.containsKey(String.valueOf(params.LIZLLL)) && (num = map.get(String.valueOf(params.LIZLLL))) != null && num.intValue() > 0) {
                Intrinsics.checkNotNullExpressionValue(element, "element");
                element = element.buildUpon().appendQueryParameter("thread_strategy", num.toString()).build();
                Intrinsics.checkNotNullExpressionValue(element, "build(...)");
            }
            String string = element.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            params.LIZ = string;
            int i2 = params.LIZLLL;
            Context context = params.LIZJ;
            String queryParameter = element.getQueryParameter("enable_js_runtime");
            if (queryParameter != null) {
                z = Boolean.parseBoolean(queryParameter);
            } else {
                z = true;
            }
            String queryParameter2 = element.getQueryParameter("enable_lynx_strict_mode");
            if (queryParameter2 != null) {
                z2 = Boolean.parseBoolean(queryParameter2);
            } else {
                z2 = false;
            }
            String queryParameter3 = element.getQueryParameter("thread_strategy");
            if (queryParameter3 != null) {
                i = Integer.parseInt(queryParameter3);
            } else {
                i = 0;
            }
            final C593850NAu c593850NAu = new C593850NAu(element, z, z2, i, i2, str, UIUtils.INSTANCE.getScreenWidth(context));
            ?? r2 = new IECLynxCardLifeCycle(result, c593850NAu) { // from class: X.0NAn
                public final C0NBF a;
                public final C593850NAu b;
                public volatile boolean c;

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onRealSuccess() {
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void useCache(String cache) {
                    Intrinsics.checkNotNullParameter(cache, "cache");
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onDestroy() {
                    IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadStart() {
                    IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadSuccess() {
                    IECLynxCardLifeCycle.DefaultImpls.onLoadSuccess(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onRuntimeReady() {
                    IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onFirstScreen() {
                    LynxView lynxView;
                    Object obj = this.b.LIZ;
                    if ((obj instanceof LynxView) && (lynxView = (LynxView) obj) != null) {
                        lynxView.sendGlobalEvent("preloadSuccess", new JavaOnlyArray());
                    }
                    IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
                    if (this.c) {
                        C593850NAu c593850NAu2 = this.b;
                        IKitView iKitView = c593850NAu2.LIZ;
                        if (iKitView != null) {
                            IKitView.DefaultImpls.destroy$default(iKitView, false, 1, null);
                        }
                        ECJsEventSubscriber eCJsEventSubscriber = c593850NAu2.LJIIIZ;
                        if (eCJsEventSubscriber != null) {
                            ECEventCenter.unregisterJsEventSubscriber("ec.updateGlobalProps", eCJsEventSubscriber);
                        }
                        ECEventCenter.LIZ(new ALambdaS898S0100000_14(c593850NAu2, 4));
                        return;
                    }
                    C0NB4 c0nb4 = new C0NB4();
                    c0nb4.LIZ = 1;
                    C593850NAu c593850NAu3 = this.b;
                    c593850NAu3.LJII = c0nb4;
                    c593850NAu3.LJIIIIZZ = true;
                    this.a.LIZ(c593850NAu3);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void createViewDuration(long j) {
                    IECLynxCardLifeCycle.DefaultImpls.createViewDuration(this, j);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onCreateKitViewEnd(long j) {
                    IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onPreCreateView(boolean z3) {
                    IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z3);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTimingSetup(Map<String, ? extends Object> map2) {
                    IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map2);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                    IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                    IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onReceivedError(LynxServiceError lynxServiceError) throws JSONException {
                    Integer numValueOf;
                    IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
                    ECHybridMonitorUtil eCHybridMonitorUtil = ECHybridMonitorUtil.INSTANCE;
                    String strValueOf = String.valueOf(this.b.LJI);
                    String errorMessage = null;
                    if (lynxServiceError != null) {
                        numValueOf = Integer.valueOf(lynxServiceError.getErrorCode());
                        errorMessage = lynxServiceError.getErrorMessage();
                    } else {
                        numValueOf = null;
                    }
                    eCHybridMonitorUtil.getClass();
                    ECHybridMonitorUtil.LJ(numValueOf, strValueOf, errorMessage);
                    this.c = true;
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTransDataTime(long j, long j2) {
                    IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
                }

                {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(c593850NAu, "templateCache");
                    this.a = result;
                    this.b = c593850NAu;
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadFailed(ECLynxCardErrorType type, Integer num2, String str2) throws JSONException {
                    Intrinsics.checkNotNullParameter(type, "type");
                    IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, type, num2, str2);
                    ECHybridMonitorUtil eCHybridMonitorUtil = ECHybridMonitorUtil.INSTANCE;
                    String strValueOf = String.valueOf(this.b.LJI);
                    eCHybridMonitorUtil.getClass();
                    ECHybridMonitorUtil.LJ(num2, strValueOf, str2);
                    this.a.LIZ(null);
                }
            };
            HybridContext hybridContextLIZIZ = LIZIZ(params, c593850NAu, r2);
            HybridKitLifeCycleImpl hybridKitLifeCycleImpl = new HybridKitLifeCycleImpl(r2, params.LJI);
            ILynxKitService iLynxKitService2 = (ILynxKitService) this.LIZ.getValue();
            if (iLynxKitService2 != null) {
                iKitViewCreateKitView = iLynxKitService2.createKitView(params.LIZ, hybridContextLIZIZ, params.LIZJ, hybridKitLifeCycleImpl);
            } else {
                iKitViewCreateKitView = null;
            }
            c593850NAu.LIZ = iKitViewCreateKitView;
            C593820NAr c593820NAr = C593820NAr.LIZ;
            String str2 = params.LIZ;
            c593820NAr.getClass();
            C593820NAr.LIZIZ(iKitViewCreateKitView, str2);
            IKitView iKitView = c593850NAu.LIZ;
            if (iKitView == null) {
                result.LIZ(null);
                return;
            }
            iKitView.load();
            ECLynxCardUtil eCLynxCardUtil = ECLynxCardUtil.LIZ;
            String str3 = params.LIZ;
            String sceneID = params.LIZIZ;
            eCLynxCardUtil.getClass();
            Intrinsics.checkNotNullParameter(sceneID, "sceneID");
            C0N5R c0n5r = new C0N5R(iKitView, str3);
            ECEventCenter eCEventCenter = ECEventCenter.LIZ;
            ECEventCenter.registerJsEventSubscriber$default("ec.updateGlobalProps", c0n5r, sceneID, 0L, null, 24, null);
            c593850NAu.LJIIIZ = c0n5r;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.ca.tem.lyn106", "cca", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            result.LIZ(null);
        }
    }

    public final HybridContext LIZIZ(C593770NAm c593770NAm, final C593850NAu c593850NAu, C593780NAn c593780NAn) {
        Map linkedHashMap;
        C0N5V c0n5v = new C0N5V(c593770NAm.LIZIZ, c593850NAu.LJIILIIL, "", c593850NAu.LJ, null, c593850NAu.LIZLLL, new C0N5W<IKitView>() { // from class: X.0N5X
            @Override // X.C0N5W
            public final IKitView LIZ() {
                return c593850NAu.LIZ;
            }
        });
        String str = c593770NAm.LIZIZ;
        ECLynxCardUtil.LIZ.getClass();
        Map mapLIZIZ = ECLynxCardUtil.LIZIZ(c0n5v);
        Map<String, IDLXBridgeMethod> map = c593770NAm.LJ;
        if (map != null) {
            mapLIZIZ.putAll(map);
        }
        ECBridgeMethodFinder eCBridgeMethodFinder = new ECBridgeMethodFinder(str, mapLIZIZ);
        c593850NAu.LJIIJ = eCBridgeMethodFinder;
        HybridContext hybridContext = new HybridContext();
        hybridContext.putDependency(Uri.class, c593850NAu.LIZIZ);
        hybridContext.putDependency(LoadSession.class, c593850NAu.LIZJ.LIZJ);
        hybridContext.putDependency(IBridgeInfoRegistry.class, new ECLynxCardBridgeInfoRegistry(eCBridgeMethodFinder));
        hybridContext.LIZIZ = c593770NAm.LJFF;
        Map<String, Object> map2 = c593770NAm.LJIILIIL;
        if (map2 == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map2)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        C592370N5c c592370N5c = c593770NAm.LJIJ;
        if (c592370N5c != null && c592370N5c.LIZIZ) {
            linkedHashMap.put("sharedLynxGroupID", c593770NAm.LIZIZ);
        }
        Integer num = c593770NAm.LJII;
        Integer num2 = c593770NAm.LJIIIIZZ;
        String str2 = c593770NAm.LJIIIZ;
        List<String> list = c593770NAm.LJIIJ;
        Map<String, Object> map3 = c593770NAm.LJIIJJI;
        Map<String, Object> map4 = c593770NAm.LJIIL;
        Uri uri = c593850NAu.LIZIZ;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C593900NAz c593900NAz = c593770NAm.LJIILL;
        C593910NBa c593910NBa = new C593910NBa(c593780NAn);
        List<Object> list2 = c593770NAm.LJIILLIIL;
        boolean z = c593770NAm.LJIIZILJ;
        boolean z2 = c593770NAm.LJIJI;
        UIUtils uIUtils = UIUtils.INSTANCE;
        C593830NAs c593830NAs = new C593830NAs(num, num2, str2, list, map3, map4, linkedHashMap, string, uri, c593900NAz, c593910NBa, list2, z, null, null, null, z2, true, uIUtils.getScreenWidth(c593770NAm.LIZJ), uIUtils.getScreenHeight(c593770NAm.LIZJ), 122880);
        C0NB7 c0nb7 = (C0NB7) this.LIZIZ.getValue();
        ILynxKitService iLynxKitService = (ILynxKitService) this.LIZ.getValue();
        Intrinsics.checkNotNull(iLynxKitService);
        hybridContext.setHybridParams(c0nb7.LIZ(c593830NAs, iLynxKitService));
        return hybridContext;
    }
}
