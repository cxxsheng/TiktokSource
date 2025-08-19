package com.bytedance.android.ec.hybrid.card.cache.view;

import X.C592360N5b;
import X.C592370N5c;
import X.C593820NAr;
import X.C593900NAz;
import X.C595790NIg;
import android.net.Uri;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.api.ECKitViewCacheParams;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCardBridgeInfoRegistry;
import com.bytedance.android.ec.hybrid.card.impl.HybridKitLifeCycleImpl;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.monitor.ECHybridMonitorUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.bridge.cn.IBridgeInfoRegistry;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.param.LoadSession;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.lynx.service.model.ILynxKitInitParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxGroup;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class KitViewCreatorImpl implements IKitViewCreator {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(38));

    @Override // com.bytedance.android.ec.hybrid.card.cache.view.IKitViewCreator
    public final ECKitViewCacheParams createView(CreateKitViewCacheParams params) throws JSONException {
        ECLynxCardPerfSession eCLynxCardPerfSession;
        boolean z;
        boolean z2;
        int i;
        Unit unit;
        IKitView iKitViewCreateKitView;
        C592360N5b c592360N5bLIZIZ;
        String str = "";
        Intrinsics.checkNotNullParameter(params, "params");
        ECHybridMonitorUtil eCHybridMonitorUtil = ECHybridMonitorUtil.INSTANCE;
        String str2 = params.LIZIZ;
        String str3 = params.LJIIIIZZ;
        eCHybridMonitorUtil.getClass();
        ECHybridMonitorUtil.LIZIZ(-1, 0, "create", str2, str3);
        if (this.LIZ.getValue() == null) {
            return null;
        }
        try {
            ILynxKitService iLynxKitService = (ILynxKitService) this.LIZ.getValue();
            if (iLynxKitService != null) {
                iLynxKitService.ensureInitializeLynxService();
            }
            C593900NAz c593900NAz = new C593900NAz();
            IHybridHostABService iHybridHostABServiceAbService = ECHybrid.INSTANCE.abService();
            if (iHybridHostABServiceAbService != null && iHybridHostABServiceAbService.LJIILIIL() == 1 && params.LJII) {
                eCLynxCardPerfSession = new ECLynxCardPerfSession();
            } else {
                eCLynxCardPerfSession = null;
            }
            Uri uriLIZJ = Uri.parse(params.LIZIZ);
            Intrinsics.checkNotNull(uriLIZJ);
            String str4 = params.LJIIIIZZ;
            String str5 = params.LJIIIZ;
            if (str4 != null && str5 != null && (c592360N5bLIZIZ = ECLynxBuildUtilKt.LIZIZ()) != null && c592360N5bLIZIZ.LIZ()) {
                uriLIZJ = ECLynxBuildUtilKt.LIZJ(uriLIZJ, new C592370N5c(str5));
            }
            String string = uriLIZJ.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String queryParameter = uriLIZJ.getQueryParameter("enable_js_runtime");
            if (queryParameter != null) {
                z = Boolean.parseBoolean(queryParameter);
            } else {
                z = true;
            }
            String queryParameter2 = uriLIZJ.getQueryParameter("enable_lynx_strict_mode");
            if (queryParameter2 != null) {
                z2 = Boolean.parseBoolean(queryParameter2);
            } else {
                z2 = false;
            }
            String queryParameter3 = uriLIZJ.getQueryParameter("thread_strategy");
            if (queryParameter3 != null) {
                i = Integer.parseInt(queryParameter3);
            } else {
                i = 0;
            }
            ECBridgeMethodFinder eCBridgeMethodFinder = new ECBridgeMethodFinder("", null);
            Pair<HybridContext, ILynxKitInitParam> pairLIZ = LIZ(params, uriLIZJ, z2, i, c593900NAz, eCBridgeMethodFinder);
            HybridContext first = pairLIZ.getFirst();
            ILynxKitInitParam second = pairLIZ.getSecond();
            HybridKitLifeCycleImpl hybridKitLifeCycleImpl = new HybridKitLifeCycleImpl(null, params.LJFF);
            ILynxKitService iLynxKitService2 = (ILynxKitService) this.LIZ.getValue();
            if (iLynxKitService2 != null && (iKitViewCreateKitView = iLynxKitService2.createKitView(string, first, params.LIZ, hybridKitLifeCycleImpl)) != null) {
                ECHybridMonitorUtil.LIZIZ(1, 0, "create", string, params.LJIIIIZZ);
                if (second != null) {
                    String str6 = params.LIZJ;
                    if (str6 != null) {
                        str = str6;
                    }
                    return new ECKitViewCacheParams(iKitViewCreateKitView, hybridKitLifeCycleImpl, first, second, c593900NAz, eCLynxCardPerfSession, eCBridgeMethodFinder, z, z2, i, str, string, params.LJI, params.LJIIIZ);
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.ca.v.kit2", "cv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ECHybridMonitorUtil eCHybridMonitorUtil2 = ECHybridMonitorUtil.INSTANCE;
        String str7 = params.LIZIZ;
        String str8 = params.LJIIIIZZ;
        eCHybridMonitorUtil2.getClass();
        ECHybridMonitorUtil.LIZIZ(0, 2, "create", str7, str8);
        return null;
    }

    public final Pair<HybridContext, ILynxKitInitParam> LIZ(CreateKitViewCacheParams createKitViewCacheParams, Uri uri, boolean z, int i, C593900NAz c593900NAz, ECBridgeMethodFinder eCBridgeMethodFinder) {
        ILynxKitInitParam lynxKitInitParamsInstance;
        List<String> listLIZJ;
        ILynxKitService iLynxKitService = (ILynxKitService) this.LIZ.getValue();
        if (iLynxKitService != null && (lynxKitInitParamsInstance = iLynxKitService.getLynxKitInitParamsInstance()) != null) {
            lynxKitInitParamsInstance.setCacheScreenSize(true);
            lynxKitInitParamsInstance.setLoadUri(uri);
            lynxKitInitParamsInstance.setInitDataFromString(createKitViewCacheParams.LIZJ);
            C593820NAr.LIZ.getClass();
            lynxKitInitParamsInstance.LJIILJJIL();
            lynxKitInitParamsInstance.LJIILIIL(CollectionsKt___CollectionsKt.toMutableList((Collection) createKitViewCacheParams.LIZLLL));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (z) {
                linkedHashMap.put("setEnableAirStrictMode", CollectionsKt__CollectionsJVMKt.listOf(Boolean.TRUE));
            }
            if (createKitViewCacheParams.LJ || i == 3) {
                linkedHashMap.put("setEnableSyncFlush", CollectionsKt__CollectionsJVMKt.listOf(Boolean.TRUE));
            }
            Boolean bool = Boolean.TRUE;
            linkedHashMap.put("setEnablePreUpdateData", CollectionsKt__CollectionsJVMKt.listOf(bool));
            C592360N5b c592360N5bLIZIZ = ECLynxBuildUtilKt.LIZIZ();
            if (c592360N5bLIZIZ != null && (listLIZJ = c592360N5bLIZIZ.LIZJ()) != null && listLIZJ.contains(createKitViewCacheParams.LJIIIIZZ)) {
                linkedHashMap.put("setEnableVSyncAlignedMessageLoop", CollectionsKt__CollectionsJVMKt.listOf(bool));
            }
            C592360N5b c592360N5bLIZIZ2 = ECLynxBuildUtilKt.LIZIZ();
            if (c592360N5bLIZIZ2 != null && c592360N5bLIZIZ2.LIZIZ()) {
                String str = createKitViewCacheParams.LJIIIZ;
                if (str == null) {
                    str = "";
                }
                LynxGroup lynxGroupLIZIZ = C595790NIg.LIZIZ(str, true, false, false, false);
                if (lynxGroupLIZIZ != null) {
                    linkedHashMap.put("setLynxGroup", CollectionsKt__CollectionsJVMKt.listOf(lynxGroupLIZIZ));
                }
            }
            if (!linkedHashMap.isEmpty()) {
                lynxKitInitParamsInstance.LIZIZ(linkedHashMap);
            }
        } else {
            lynxKitInitParamsInstance = null;
        }
        HybridContext hybridContext = new HybridContext();
        hybridContext.putDependency(Uri.class, uri);
        hybridContext.putDependency(LoadSession.class, c593900NAz.LIZJ);
        hybridContext.putDependency(IBridgeInfoRegistry.class, new ECLynxCardBridgeInfoRegistry(eCBridgeMethodFinder));
        hybridContext.setHybridParams(lynxKitInitParamsInstance);
        return new Pair<>(hybridContext, lynxKitInitParamsInstance);
    }
}
