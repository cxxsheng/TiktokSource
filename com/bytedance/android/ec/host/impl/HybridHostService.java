package com.bytedance.android.ec.host.impl;

import X.AbstractC21647719h2;
import X.C0N31;
import X.C0N4J;
import X.C0N50;
import X.C0N61;
import X.C0N63;
import X.C0NF8;
import X.C0NFA;
import X.C0NFD;
import X.C0NFE;
import X.C0NFF;
import X.C0NFG;
import X.C0NG4;
import X.C0NHX;
import X.C0O2E;
import X.C0OCE;
import X.C0OCF;
import X.C1294110jfi;
import X.C2260831DUg;
import X.C2260841DUh;
import X.C358001Kl;
import X.C565630M0g;
import X.C589380MxJ;
import X.C593530N9o;
import X.C595740NIb;
import X.InterfaceC585290Mqi;
import X.InterfaceC585640MrH;
import X.InterfaceC587300Mtx;
import X.InterfaceC587670MuY;
import X.InterfaceC589740Mxt;
import X.InterfaceC589760Mxv;
import X.InterfaceC590720MzT;
import X.InterfaceC591450N1o;
import X.InterfaceC591770N2u;
import X.InterfaceC591780N2v;
import X.InterfaceC591810N2y;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.gotolive.IECLiveSchemaBuilder;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.host.api.opt.IFpsMonitorService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridLynxPreDecodeConfigDTO;
import com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostALogService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostUserService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridLynxHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.model.ECVideoFloatManagerListener;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECHybridHostAB;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.router.HybridHostRoutService;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo.ECVideoPreloadManager;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.user.HybridHostUserService;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallBoostAB;
import com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.MallContainerActivity;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.marketing.api.IECWidgetService;
import com.ss.android.ugc.aweme.marketing.impl.ECWidgetServiceImpl;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.search.common.ICommonSearchService;
import com.ss.android.ugc.aweme.thread.SuperThreadPoolMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class HybridHostService implements IHybridHostService {
    public final Lazy enableJsbAsync$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(21));

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public InterfaceC591780N2v getECPluginService() {
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public C0N31 IHybridHostRouterService() {
        return HybridHostRoutService.LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public IHybridECSdkService getHybridECSdkService() {
        return C0OCE.LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public IHybridLynxHostService getHybridLynxHostService() {
        return C0O2E.LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public InterfaceC591770N2u getIECVideoPreloadManager() {
        return ECVideoPreloadManager.LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public IHybridHostALogService getIHybridHostALogService() {
        return C0NFA.LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public InterfaceC589760Mxv getIHybridHostAppInfo() {
        return C2260841DUh.LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public C0N50 getIHybridHostEventService() {
        return C0N63.LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public InterfaceC589740Mxt getIHybridHostFrescoService() {
        return C0N61.LIZIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public C0N4J getIHybridHostKVService() {
        return C0NHX.LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public InterfaceC591810N2y getIHybridHostNetService() {
        return C595740NIb.LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public InterfaceC591450N1o getIHybridHostUIService() {
        return new InterfaceC591450N1o() { // from class: X.0NF9
            @Override // X.InterfaceC591450N1o
            public final void showToast(Context context, String content) {
                C0O7N iECHostUIService;
                Intrinsics.checkNotNullParameter(content, "content");
                IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
                if (iECHostService != null && (iECHostUIService = iECHostService.getIECHostUIService()) != null) {
                    iECHostUIService.showToast(context, content, false, false);
                }
            }
        };
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public IHybridHostUserService getIHybridHostUserService() {
        return HybridHostUserService.LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean isFoldDevice() {
        return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean isMallTopTabSupported() {
        return BaseMainPageExperimentHelper.LJ();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean isPadDevice() {
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    private final boolean getEnableJsbAsync() {
        return ((Boolean) this.enableJsbAsync$delegate.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean forbidMallLoadInAbSchema() {
        return ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).forbidMallLoadInAbSchema();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public Boolean getRecommendStatus() {
        return Boolean.valueOf(ComplianceServiceProvider.businessService().isPersonalRecommendOn());
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean isInnerPushShowing() {
        return InnerPushService.createIInnerPushServicebyMonsterPlugin(false).isInnerPushShowing();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean liveSdkInitFinished() {
        if (TTLiveService.getLiveService() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean resumeMallAfterFinish() {
        return ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).resumeMallAfterFinish();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public ILynxKitService geIlynxKitService() {
        if (ECLynxAnnieXService.LIZJ()) {
            return null;
        }
        return (ILynxKitService) ServiceManager.get().getService(ILynxKitService.class);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECHybridHostAB] */
    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public IHybridHostABService getHostAB() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = ECHybridHostAB.LIZ;
        }
        return (IHybridHostABService) callScope.getCallResult().value;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, X.0DPC] */
    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public InterfaceC585640MrH getIHybridHostECSchemaMonitorService() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new InterfaceC585640MrH() { // from class: X.0DPC
                public static final IECAnchorV3Service LIZIZ;

                static {
                    IECAnchorV3Service anchorV3Service;
                    IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                    if (iEShoppingService != null) {
                        anchorV3Service = iEShoppingService.getAnchorV3Service();
                    } else {
                        anchorV3Service = null;
                    }
                    LIZIZ = anchorV3Service;
                }

                @Override // X.InterfaceC585640MrH
                public final String LIZ(String str) {
                    IECAnchorV3Service iECAnchorV3Service = LIZIZ;
                    if (iECAnchorV3Service != null) {
                        return iECAnchorV3Service.getNativeCheckScriptPath(str);
                    }
                    return null;
                }

                @Override // X.InterfaceC585640MrH
                public final void monitor(Context context, String scene, String params, String str, String str2) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Intrinsics.checkNotNullParameter(params, "params");
                    IECAnchorV3Service iECAnchorV3Service = LIZIZ;
                    if (iECAnchorV3Service != null) {
                        iECAnchorV3Service.monitor(context, scene, params, str, str2);
                    }
                }
            };
        }
        return (InterfaceC585640MrH) callScope.getCallResult().value;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, X.0NDA] */
    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public InterfaceC587670MuY getMallOptService() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new InterfaceC587670MuY() { // from class: X.0NDA
                @Override // X.InterfaceC587670MuY
                public final void LIZ(long j, long j2) {
                    if (j > 0) {
                        C2372081Hmd.LIZLLL(j);
                    }
                    if (j2 > 0) {
                        C2372081Hmd.LIZ(j2, null);
                    }
                }
            };
        }
        return (InterfaceC587670MuY) callScope.getCallResult().value;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean getMallShowFeedTabs() {
        C0NFF.LIZ.getClass();
        if (ABManager.getInstance().getIntValue(true, "ecom_homepage_mall_show_feed_tabs", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean getMallUseNewHeaderCard() {
        C0NFG.LIZ.getClass();
        if (ABManager.getInstance().getIntValue(true, "header_card_use_lynx_air_strict_mode", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean isShowingFloatLive() {
        IVideoFloatWindowAdapter liveWindowService;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            return liveWindowService.isFloatWindowShowing();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean enableJsbAsync() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(getEnableJsbAsync());
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, io.reactivex.Observable] */
    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public Observable<Boolean> getAppBackgroundStateObservable() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = AppMonitor.INSTANCE.getAppEnterBackgroundOb();
        }
        return (Observable) callScope.getCallResult().value;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public InterfaceC590720MzT getIHybridPluginService() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        InterfaceC590720MzT interfaceC590720MzT = (InterfaceC590720MzT) callScope.getCallResult().value;
        if (interfaceC590720MzT == null) {
            C2260831DUg.LIZ.getClass();
            C2260831DUg.LIZ();
            return null;
        }
        return interfaceC590720MzT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Integer] */
    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public Integer getLocationPermissionParam() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(C1294110jfi.LIZIZ());
        }
        return (Integer) callScope.getCallResult().value;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, X.0NFB] */
    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public InterfaceC585290Mqi getMallScrollService() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new InterfaceC585290Mqi() { // from class: X.0NFB
                public static final C11J8 LIZIZ = C11J8.LIZ;

                @Override // X.InterfaceC585290Mqi
                public final void onScrollStateChanged(int i) {
                    if (!MallBoostAB.LIZ()) {
                        return;
                    }
                    if (i != 0 && i != 1) {
                        return;
                    }
                    LIZIZ.onScrollStateChanged(i);
                }
            };
        }
        return (InterfaceC585290Mqi) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean needCheckLoginState() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C593530N9o.LIZ.getClass();
            callResult.value = Boolean.valueOf(C593530N9o.LIZ());
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public Map<Integer, ECHybridLynxPreDecodeConfigDTO> getLynxCardPreDecodeData() {
        List<ECHybridLynxPreDecodeConfigDTO> listLIZ;
        int iIntValue;
        String geckoUrl;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C0NFE.LIZ.getClass();
            T linkedHashMap = 0;
            linkedHashMap = 0;
            C358001Kl c358001Kl = (C358001Kl) SettingsManager.getInstance().getValueSafely("mall_pre_decode_config", C358001Kl.class, null);
            if (c358001Kl != null && (listLIZ = c358001Kl.LIZ()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLIZ) {
                    ECHybridLynxPreDecodeConfigDTO eCHybridLynxPreDecodeConfigDTO = (ECHybridLynxPreDecodeConfigDTO) obj;
                    if (eCHybridLynxPreDecodeConfigDTO.getItemType() != null && (geckoUrl = eCHybridLynxPreDecodeConfigDTO.getGeckoUrl()) != null && !StringsKt__StringsKt.isBlank(geckoUrl)) {
                        arrayList.add(obj);
                    }
                }
                linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ECHybridLynxPreDecodeConfigDTO eCHybridLynxPreDecodeConfigDTO2 = (ECHybridLynxPreDecodeConfigDTO) it.next();
                    Integer itemType = eCHybridLynxPreDecodeConfigDTO2.getItemType();
                    if (itemType != null) {
                        iIntValue = itemType.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    linkedHashMap.put(Integer.valueOf(iIntValue), eCHybridLynxPreDecodeConfigDTO2);
                }
            }
            callResult.value = linkedHashMap;
        }
        return (Map) callScope.getCallResult().value;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public void ensureNotReachHere(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ECExceptionMonitor.ensureNotReachHere(msg);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean getStorageTheme(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return C0NF8.LIZ(pageName);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public InterfaceC587300Mtx gylLoadMoreContainer(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return new C0OCF(ctx);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean isSearchNewAbSchema(String str) {
        return ICommonSearchService.Companion.LIZ(ICommonSearchService.LIZ).isSearchNewAbSchema(str);
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public void recordPerformanceTimestamp(String str) {
        if (str != null && str.length() != 0) {
            C0NG4.LJIIJJI(str);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public void reportThreadPoolInfo(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        Instrumentation instrumentation = SuperThreadPoolMonitor.LIZJ;
        if (instrumentation != null) {
            SuperThreadPoolMonitor.LIZIZ(instrumentation, jSONObject);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public void preloadFloatLive(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public void removeLiveFloatManagerListener(Object listener) {
        IVideoFloatWindowAdapter liveWindowService;
        Intrinsics.checkNotNullParameter(listener, "listener");
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.removeVideoFloatManagerListener(listener);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public void toggleLiveAudio(boolean z) {
        IVideoFloatWindowAdapter liveWindowService;
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.toggleLiveAudio(z);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public Object addLiveFloatManagerListener(final C0NFD listener) {
        IVideoFloatWindowAdapter liveWindowService;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ECVideoFloatManagerListener eCVideoFloatManagerListener = new ECVideoFloatManagerListener() { // from class: X.0NFC
            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onClick() {
                listener.onClick();
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onReturnClick() {
                listener.onReturnClick();
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onShow() {
                listener.onShow();
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onClose(boolean z) {
                listener.onClose(z);
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onMuteButtonClick(boolean z) {
                listener.onMuteButtonClick(z);
            }
        };
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            return liveWindowService.addVideoFloatManagerListener(eCVideoFloatManagerListener);
        }
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public IECNativeDataEngine getDataEngine(String engineName) {
        Intrinsics.checkNotNullParameter(engineName, "engineName");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        return (IECNativeDataEngine) callScope.getCallResult().value;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public void ttWebWarmUpAsync(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0NGG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!TTWebSdk.isWebSdkInit()) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KeepAliveLancet_initTTWebView(context);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.e.hos.im.HybridHostService$ttWebWarmUpAsync$1$3$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    TTWebSdk.launchRenderProcess();
                }
            });
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public boolean isInMallTab(Activity activity) {
        String strCurrentSelectTab;
        String strCurrentSelectTab2;
        FragmentActivity fragmentActivity;
        String strCurrentShowTab;
        Activity resumedActivity = ActivityStack.getResumedActivity();
        boolean z = true;
        if (resumedActivity instanceof MallContainerActivity) {
            return true;
        }
        if (!(resumedActivity instanceof IMainActivity)) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("main activity is not visible, jumped to other page: ");
            sb.append(resumedActivity);
            ECMallLogUtil.LIZLLL(c589380MxJ, StringBuilderCache.release(sb));
            return false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        String strCurrentShowTab2 = null;
        if (topTabAbility != null) {
            strCurrentSelectTab = topTabAbility.currentSelectTab(false);
        } else {
            strCurrentSelectTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentSelectTab, "homepage_mall")) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_mall")) {
                Lazy lazy2 = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C589380MxJ.LIZIZ, "current tab is not mall");
                return false;
            }
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 != null) {
            strCurrentSelectTab2 = topTabAbility2.currentSelectTab(false);
        } else {
            strCurrentSelectTab2 = null;
        }
        if (!Intrinsics.areEqual(strCurrentSelectTab2, "homepage_mall")) {
            return true;
        }
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            AbstractC21647719h2.w.getClass();
            if (!C565630M0g.LIZ(fragmentActivity).isCurrentPager("page_feed")) {
                Lazy lazy3 = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C589380MxJ.LIZIZ, "current tab is not in page_feed, e.g. sidebar");
                z = false;
            }
        }
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null) {
            strCurrentShowTab2 = bottomTabAbility2.currentShowTab();
        }
        if (!Intrinsics.areEqual(strCurrentShowTab2, "homepage_home")) {
            Lazy lazy4 = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C589380MxJ.LIZIZ, "top tab is not visible, user has clicked bottom tab");
            return false;
        }
        return z;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public View getLoginGuideView(Context context, Function0<Unit> clickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public void attachDropFrameMonitorTo(String scene, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        IFpsMonitorService iFpsMonitorService = (IFpsMonitorService) ECSdk.INSTANCE.getService(IFpsMonitorService.class);
        if (iFpsMonitorService != null) {
            iFpsMonitorService.startRecyclerView(scene, recyclerView);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public void refreshTabTheme(String pageName, boolean z) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        C0NF8.LIZJ(pageName, z);
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.refreshTheme(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public void updateThemeStorage(Context context, String pageName, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        C0NF8.LIZJ(pageName, z);
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "ec_mall_theme_data", 0).edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("theme");
        sb.append(pageName);
        editorEdit.putBoolean(StringBuilderCache.release(sb), z).apply();
        C0NF8.LIZJ(pageName, z);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public void installDesktopApp(String sceneName, String enterFrom, String guideStyleType, String needLoading) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(guideStyleType, "guideStyleType");
        Intrinsics.checkNotNullParameter(needLoading, "needLoading");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            IECWidgetService iECWidgetServiceLJFF = ECWidgetServiceImpl.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Default_");
            String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
            if (strTryGetDeviceId == null) {
                strTryGetDeviceId = "empty";
            }
            sb.append(strTryGetDeviceId);
            sb.append('_');
            sb.append(System.currentTimeMillis());
            iECWidgetServiceLJFF.LIZ(true, new DesktopRequestData(sceneName, enterFrom, guideStyleType, "", needLoading, StringBuilderCache.release(sb), null));
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IHybridHostService
    public void showOrHideFloatLive(boolean z, Fragment fragment, FrameLayout rootView, String str, long j, boolean z2, HashMap<String, String> map, RelativeLayout.LayoutParams layoutParams, boolean z3) {
        IVideoFloatWindowAdapter liveWindowService;
        IVideoFloatWindowAdapter liveWindowService2;
        ILiveCommerceService iLiveCommerceService;
        IECLiveSchemaBuilder eCLiveSchemaBuilder;
        Map<String, String> mapBuildECOMLiveParams;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        HashMap<String, String> map2 = new HashMap<>();
        if (map != null && (iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class)) != null && (eCLiveSchemaBuilder = iLiveCommerceService.getECLiveSchemaBuilder()) != null && (mapBuildECOMLiveParams = eCLiveSchemaBuilder.buildECOMLiveParams(map)) != null) {
            map2 = (HashMap) mapBuildECOMLiveParams;
        }
        FloatExtra floatExtra = new FloatExtra();
        if (str == null) {
            str = "";
        }
        floatExtra.setRequestPage(str);
        floatExtra.setEnterRoomId(Long.valueOf(j));
        floatExtra.setMobParams(map2);
        floatExtra.setParams(layoutParams);
        floatExtra.setMute(z2);
        floatExtra.setEnableChangePosition(z3);
        if (z) {
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (liveWindowService2 = iAdapterService.getLiveWindowService()) != null) {
                liveWindowService2.showFloatWindow(fragment, rootView, floatExtra);
                return;
            }
            return;
        }
        IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService2 == null || (liveWindowService = iAdapterService2.getLiveWindowService()) == null) {
            return;
        }
        liveWindowService.hideFloatWindow(fragment, rootView);
    }
}
