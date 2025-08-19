package com.android.ttcjpaysdk.ttcjpayapi;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.adapter.ICJExternalEventCenterAdapter;
import com.android.ttcjpaysdk.base.adapter.ICJExternalLynxServiceAdapter;
import com.android.ttcjpaysdk.base.adapter.TTCJPayLoadingAdapter;
import com.android.ttcjpaysdk.base.adapter.TTCJPayNetworkErrorAdapter;
import com.android.ttcjpaysdk.base.adapter.TTCJPayToastAdapter;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService;
import com.android.ttcjpaysdk.base.service.ICJPayServiceRetCallBack;
import com.android.ttcjpaysdk.base.service.IPayLifecycle;
import com.android.ttcjpaysdk.base.service.ITTCJPayComponent;
import com.android.ttcjpaysdk.demo.api.ICJDemoRouter;
import com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt;
import com.bytedance.caijing.sdk.biz.pay.CJPayAPI;
import com.bytedance.caijing.sdk.biz.pay.api.CJPayApiService;
import com.bytedance.caijing.sdk.biz.pay.api.ITTCJPayUtilsCompat;
import com.bytedance.caijing.sdk.biz.pay.api.PayCallback;
import com.bytedance.caijing.sdk.infra.base.api.abtest.ABTestService;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.applog.AppLogService;
import com.bytedance.caijing.sdk.infra.base.api.container.ContainerService;
import com.bytedance.caijing.sdk.infra.base.api.container.IXBridgeHelper;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController;
import com.bytedance.caijing.sdk.infra.base.api.env.INetEnv;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.CJPluginLoadedResult;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginInfoData;
import com.bytedance.caijing.sdk.infra.base.api.localtest.CJLocalTestService;
import com.bytedance.caijing.sdk.infra.base.api.monitor.MonitorService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class TTCJPayUtils {
    public ITTCJPayComponent cjComponent;
    public ICJDemoRouter mCjPayDemoRouter;
    public volatile ITTCJPayUtilsCompat mCjPayUtils;
    public TTCJPayDoFaceLive mFaceLive;
    public static final Companion Companion = new Companion();
    public static final String TAG = "TTCJPayUtils";
    public static final Lazy<TTCJPayUtils> singleInstance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS337S0000000_39.get$arr$(0));
    public static final String CJPAY_HOST = "cjpay";
    public static final boolean isNew = true;
    public final String TAG$1 = "TTCJPayUtils";
    public final String OPEN_SCHEMA_EVENT_NAME = "cjpay_open_schema_entrance";
    public final String CJPAY_OPEN_SCHEMA_AFTER_LOAD_PLUGIN = "cjpay_open_schema_after_load_plugin";
    public final String CJPAY_REGISTER_XBRIDGE_FAIL = "cjpay_register_xbridge_fail";
    public final String CJPAY_CJPAYUTILS_IS_NULL = "cjpay_cjpayutils_is_null";
    public final CopyOnWriteArrayList<Object> mNetInterceptors = new CopyOnWriteArrayList<>();
    public AtomicBoolean hostInitTriggered = new AtomicBoolean(false);
    public final Lazy hostService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(2));
    public final Lazy logService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(1));
    public final Lazy eventService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(1));
    public final Lazy monitorService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(3));

    @JvmStatic
    public static final TTCJPayUtils com_android_ttcjpaysdk_ttcjpayapi_TTCJPayUtils__getInstance$___twin___() {
        return Companion.getInstance();
    }

    public static final TTCJPayUtils getInstance() {
        return com_android_ttcjpaysdk_ttcjpayapi_TTCJPayUtils_com_ss_android_ugc_aweme_lancet_TTCJPayUtilLancet_getInstance();
    }

    public static final TTCJPayUtils getSingleInstance() {
        return Companion.getSingleInstance();
    }

    public static final boolean isNew() {
        return Companion.isNew();
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils preLoadCheckoutCounterData(String str, String str2, String str3, String str4) {
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils preLoadCheckoutCounterData(String str, String str2, String str3, String str4, String str5) {
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils preLoadCheckoutCounterDataForH5(String str, String str2, String str3, String str4, String str5) {
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils privateFetchSettings() {
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setCustomUA(String ua) {
        Intrinsics.checkNotNullParameter(ua, "ua");
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setIsAggregatePayment(boolean z) {
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setIsBalancePaymentExposed(boolean z) {
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setIsHideStatusBar(boolean z) {
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils updateLoginStatus(int i) {
        return this;
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getSingleInstance$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getTAG$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void isNew$annotations() {
        }

        public final String getCJPAY_HOST() {
            return TTCJPayUtils.CJPAY_HOST;
        }

        public final boolean isNew() {
            return TTCJPayUtils.isNew;
        }

        @JvmStatic
        public final TTCJPayUtils getInstance() {
            return getSingleInstance();
        }

        public final TTCJPayUtils getSingleInstance() {
            return TTCJPayUtils.singleInstance$delegate.getValue();
        }
    }

    public final ITTCJPayComponent getCjComponent() {
        return this.cjComponent;
    }

    public final String getTAG() {
        return this.TAG$1;
    }

    private final AppLogService getEventService() {
        return (AppLogService) this.eventService$delegate.getValue();
    }

    private final CJHostService getHostService() {
        return (CJHostService) this.hostService$delegate.getValue();
    }

    private final MonitorService getMonitorService() {
        return (MonitorService) this.monitorService$delegate.getValue();
    }

    public final void bdPay() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.bdPay();
        }
    }

    public final void closeSDK() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.closeSDK();
        }
    }

    public final void doRefreshOnNetworkError() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.doRefreshOnNetworkError();
        }
    }

    public final void execute() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("execute");
        if (cJPayUtils != null) {
            cJPayUtils.execute();
        }
    }

    public final void executeWithdraw() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("executeWithdraw");
        if (cJPayUtils != null) {
            cJPayUtils.executeWithdraw();
        }
    }

    public final void fastPayHideLoading() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.fastPayHideLoading();
        }
    }

    public final void fastPayOnlySendRequest() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.fastPayOnlySendRequest();
        }
    }

    public final JSONObject getFinanceRisk() {
        return getFinanceRiskWithScene("default", "default", null);
    }

    public final ALogService getLogService() {
        return (ALogService) this.logService$delegate.getValue();
    }

    public final void init() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.init();
        }
    }

    public final void initMini() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.initMini();
        }
    }

    public final void preLoadYuefuTemplate() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.preLoadYuefuTemplate();
        }
    }

    public final void recharge() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("recharge");
        if (cJPayUtils != null) {
            cJPayUtils.recharge();
        }
    }

    public final void releaseAll() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.releaseAll();
        }
    }

    public final void releaseAllFromSubProcess() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.releaseAllFromSubProcess();
        }
    }

    public final void sign() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.sign();
        }
    }

    public static TTCJPayUtils com_android_ttcjpaysdk_ttcjpayapi_TTCJPayUtils_com_ss_android_ugc_aweme_lancet_TTCJPayUtilLancet_getInstance() {
        TTCJPayUtils tTCJPayUtilsCom_android_ttcjpaysdk_ttcjpayapi_TTCJPayUtils__getInstance$___twin___ = com_android_ttcjpaysdk_ttcjpayapi_TTCJPayUtils__getInstance$___twin___();
        LocalTest.get().enableBoe();
        LocalTest.get().enableBoe();
        LocalTest.get().enablePpe();
        return tTCJPayUtilsCom_android_ttcjpaysdk_ttcjpayapi_TTCJPayUtils__getInstance$___twin___;
    }

    public final String getBioType() {
        String bioType;
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils == null || (bioType = cJPayUtils.getBioType()) == null) {
            return "";
        }
        return bioType;
    }

    public final JSONObject getCJPassThroughInfo() {
        JSONObject cJPassThroughInfo;
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils == null || (cJPassThroughInfo = cJPayUtils.getCJPassThroughInfo()) == null) {
            return new JSONObject();
        }
        return cJPassThroughInfo;
    }

    public final Map<String, Class<? extends Object>> getCJPayXBridgeMethods() {
        Map<String, Class<? extends Object>> cJPayXBridgeMethods;
        getLogService().i(this.TAG$1, "getCJPayXBridgeMethods invoke");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("getCJPayXBridgeMethods");
        if (cJPayUtils == null || (cJPayXBridgeMethods = cJPayUtils.getCJPayXBridgeMethods()) == null) {
            return new HashMap();
        }
        return cJPayXBridgeMethods;
    }

    public final String getJailBreak() {
        String jailBreak;
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils == null || (jailBreak = cJPayUtils.getJailBreak()) == null) {
            return "";
        }
        return jailBreak;
    }

    public final String getSDKVersion() {
        String sDKVersion;
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils == null || (sDKVersion = cJPayUtils.getSDKVersion()) == null) {
            return "";
        }
        return sDKVersion;
    }

    public final void preLoadFinanceRisk() {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.preLoadFinanceRisk();
        }
        ITTCJPayUtilsCompat cJPayUtils2 = getCJPayUtils("unknown");
        if (cJPayUtils2 != null) {
            cJPayUtils2.getJailBreak();
        }
    }

    private final ICJDemoRouter getCJPayDemoRouter() {
        ICJDemoRouter iCJDemoRouter;
        try {
            iCJDemoRouter = this.mCjPayDemoRouter;
        } catch (Exception unused) {
        }
        if (iCJDemoRouter != null) {
            return iCJDemoRouter;
        }
        if (!this.hostInitTriggered.getAndSet(true)) {
            getHostService().onSDKInvoke();
        }
        this.mCjPayDemoRouter = (ICJDemoRouter) CJServiceManager.INSTANCE.getService(ICJDemoRouter.class);
        return this.mCjPayDemoRouter;
    }

    public final void registerCJPayXbridge() {
        Object objCreateFailure;
        String str;
        IXBridgeHelper xBridgeHelper;
        getLogService().i(this.TAG$1, "registerCJPayXbridge invoke");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("registerCJPayXbridge");
        if (cJPayUtils != null) {
            cJPayUtils.registerCJPayXbridge();
            return;
        }
        try {
            CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
            ABTestService aBTestService = (ABTestService) cJServiceManager.getService(ABTestService.class);
            if (aBTestService == null || (str = (String) aBTestService.experimentKeyGetValue("cjpay_xjsb_register_opt", String.class, "0", true)) == null) {
                str = "0";
            }
            if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                String str2 = this.CJPAY_REGISTER_XBRIDGE_FAIL;
                JSONObject jSONObject = new JSONObject();
                KtSafeMethodExtensionKt.safePut(jSONObject, "is_opt", "0");
                KtSafeMethodExtensionKt.safePut(jSONObject, "getCJPayUtils", "null");
                reportTea(str2, jSONObject);
            } else {
                getLogService().i(this.TAG$1, "registerCJPayXbridge opt");
                ContainerService containerService = (ContainerService) cJServiceManager.getService(ContainerService.class);
                if (containerService != null && (xBridgeHelper = containerService.getXBridgeHelper()) != null) {
                    xBridgeHelper.registerMethod();
                } else {
                    String str3 = this.CJPAY_REGISTER_XBRIDGE_FAIL;
                    JSONObject jSONObject2 = new JSONObject();
                    KtSafeMethodExtensionKt.safePut(jSONObject2, "is_opt", ProfileManager.VERSION);
                    KtSafeMethodExtensionKt.safePut(jSONObject2, "getCJPayUtils", "null");
                    reportTea(str3, jSONObject2);
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1865boximpl(objCreateFailure);
    }

    private final HashMap<String, Object> getCategoryCommonParams() {
        String pluginSdkVer;
        PluginInfoData pluginInfo;
        PluginInfoData pluginInfo2;
        Pair[] pairArr = new Pair[13];
        pairArr[0] = TuplesKt.to("aid", getHostService().getHostAid());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Android");
        sb.append(Build.VERSION.RELEASE);
        pairArr[1] = TuplesKt.to("os_name", StringBuilderCache.release(sb));
        pairArr[2] = TuplesKt.to("host_app_chanel", getHostService().getHostChannel());
        pairArr[3] = TuplesKt.to("app_platform", "native");
        pairArr[4] = TuplesKt.to("params_for_special", "tppp");
        pairArr[5] = TuplesKt.to("is_chaselight", 1);
        pairArr[6] = TuplesKt.to("host_version_code", Integer.valueOf(getHostService().getHostVersionCode()));
        pairArr[7] = TuplesKt.to("host_update_version_code", Integer.valueOf(getHostService().getHostUpdateVersionCode()));
        IHostEnvController envController = getHostService().getEnvController();
        Long lValueOf = null;
        if (envController != null && (pluginInfo2 = envController.getPluginInfo()) != null) {
            pluginSdkVer = pluginInfo2.getPluginSdkVer();
        } else {
            pluginSdkVer = null;
        }
        pairArr[8] = TuplesKt.to("cj_plugin_sdk_version", pluginSdkVer);
        IHostEnvController envController2 = getHostService().getEnvController();
        if (envController2 != null && (pluginInfo = envController2.getPluginInfo()) != null) {
            lValueOf = Long.valueOf(pluginInfo.getPluginVerCodeHost());
        }
        pairArr[9] = TuplesKt.to("cj_plugin_host_version_code", lValueOf);
        pairArr[10] = TuplesKt.to("device_id", getHostService().getDeviceId());
        pairArr[11] = TuplesKt.to("is_cjpay", 1);
        pairArr[12] = TuplesKt.to("is_grey_channel", Integer.valueOf(getHostService().isGreyChannel() ? 1 : 0));
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    public final void setCjComponent(ITTCJPayComponent iTTCJPayComponent) {
        this.cjComponent = iTTCJPayComponent;
    }

    public final void bdPayForImRedPacket(String str) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.bdPayForImRedPacket(str);
        }
    }

    public final void fastPay(int i) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.fastPay(i);
        }
    }

    public final void fastPayShowLoading(int i) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.fastPayShowLoading(i);
        }
    }

    public final ITTCJPayComponent getPayComponent(IPayLifecycle iPayLifecycle) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("getPayComponent");
        if (cJPayUtils != null) {
            return cJPayUtils.getPayComponent(iPayLifecycle);
        }
        return null;
    }

    public final void openOCR(ICJPayServiceRetCallBack iCJPayServiceRetCallBack) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.openOCR(iCJPayServiceRetCallBack);
        }
    }

    public final TTCJPayUtils setAid(String str) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setAid(str);
        }
        return this;
    }

    public final TTCJPayUtils setAnimationResourceMap(Map<String, Integer> map) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setAnimationResourceMap(map);
        }
        return this;
    }

    public final TTCJPayUtils setAppId(String str) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setAppId(str);
        }
        return this;
    }

    public final TTCJPayUtils setAppUpdateVersion(String str) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setAppUpdateVersion(str);
        }
        return this;
    }

    public final TTCJPayUtils setBackEnable(boolean z) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setBackEnable(z);
        }
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setBoeEnv(String str) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setBoeEnv(str);
        }
        return this;
    }

    public final TTCJPayUtils setContext(Context context) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setContext(context);
        }
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setCustomActionListener(ICustomActionListener iCustomActionListener) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setCustomActionListener(iCustomActionListener);
        }
        return this;
    }

    public final TTCJPayUtils setDid(String str) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setDid(str);
        }
        return this;
    }

    public final TTCJPayUtils setEnvChannel(String str) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setEnvChannel(str);
        }
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setEvent(TTCJPayEvent tTCJPayEvent) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setEvent(tTCJPayEvent);
        }
        return this;
    }

    public final TTCJPayUtils setExternalEventCenterAdapter(ICJExternalEventCenterAdapter iCJExternalEventCenterAdapter) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setExternalEventCenterAdapter(iCJExternalEventCenterAdapter);
        }
        return this;
    }

    public final TTCJPayUtils setExternalLynxServiceAdapter(ICJExternalLynxServiceAdapter iCJExternalLynxServiceAdapter) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setExternalLynxServiceAdapter(iCJExternalLynxServiceAdapter);
        }
        return this;
    }

    public final TTCJPayUtils setExtraHeaderMap(HashMap<String, String> map) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setExtraHeaderMap(map);
        }
        return this;
    }

    public final TTCJPayUtils setFaceLive(TTCJPayDoFaceLive tTCJPayDoFaceLive) {
        if (this.mCjPayUtils != null) {
            ITTCJPayUtilsCompat iTTCJPayUtilsCompat = this.mCjPayUtils;
            if (iTTCJPayUtilsCompat != null) {
                iTTCJPayUtilsCompat.setFaceLive(tTCJPayDoFaceLive);
            }
            return this;
        }
        this.mFaceLive = tTCJPayDoFaceLive;
        return this;
    }

    public final void setFollowSystemTheme(boolean z) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setFollowSystemTheme(z);
        }
    }

    public final TTCJPayUtils setFontScale(float f) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setFontScale(f);
        }
        return this;
    }

    public final TTCJPayUtils setFromImRedPacket(boolean z) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setFromImRedPacket(z);
        }
        return this;
    }

    public final TTCJPayUtils setGameNewCounterStyle(boolean z) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setGameNewCounterStyle(z);
        }
        return this;
    }

    public final TTCJPayUtils setGameNewStyle(boolean z) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setGameNewStyle(z);
        }
        return this;
    }

    public final void setInheritTheme(String str) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setInheritTheme(str);
        }
    }

    public final TTCJPayUtils setIntegratedHostDomain(String str) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setIntegratedHostDomain(str);
        }
        return this;
    }

    public final TTCJPayUtils setIsTransCheckoutCounterActivityWhenLoading(boolean z) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setIsTransCheckoutCounterActivityWhenLoading(z);
        }
        return this;
    }

    public final TTCJPayUtils setIsUsingGecko(boolean z) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setIsUsingGecko(z);
        }
        return this;
    }

    public final TTCJPayUtils setIsUsingTTNet(boolean z) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setIsUsingTTNet(z);
        }
        return this;
    }

    public final TTCJPayUtils setJSBridgeAuth(boolean z) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setJSBridgeAuth(z);
        }
        return this;
    }

    public final TTCJPayUtils setLanguageTypeStr(String str) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setLanguageTypeStr(str);
        }
        return this;
    }

    public final <T> TTCJPayUtils setLoadingAdapter(TTCJPayLoadingAdapter<T> tTCJPayLoadingAdapter) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setLoadingAdapter(tTCJPayLoadingAdapter);
        }
        return this;
    }

    public final TTCJPayUtils setLoginToken(Map<String, String> map) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setLoginToken(map);
        }
        return this;
    }

    public final TTCJPayUtils setMerchantId(String str) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setMerchantId(str);
        }
        return this;
    }

    public final TTCJPayUtils setMonitor(TTCJPayMonitor tTCJPayMonitor) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setMonitor(tTCJPayMonitor);
        }
        return this;
    }

    public final TTCJPayUtils setNeedLoading(boolean z) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setNeedLoading(z);
        }
        return this;
    }

    public final TTCJPayUtils setNetworkErrorAdapter(TTCJPayNetworkErrorAdapter tTCJPayNetworkErrorAdapter) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setNetworkErrorAdapter(tTCJPayNetworkErrorAdapter);
        }
        return this;
    }

    public final TTCJPayUtils setObserver(TTCJPayObserver tTCJPayObserver) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setObserver(tTCJPayObserver);
        }
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setOpenSchemeCallback(TTCJPayOpenSchemeInterface tTCJPayOpenSchemeInterface) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setOpenSchemeCallback(tTCJPayOpenSchemeInterface);
        }
        return this;
    }

    public final TTCJPayUtils setOpenSchemeWithContextCallback(TTCJPayOpenSchemeWithContextInterface tTCJPayOpenSchemeWithContextInterface) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setOpenSchemeWithContextCallback(tTCJPayOpenSchemeWithContextInterface);
        }
        return this;
    }

    public final TTCJPayUtils setRequestParams(Map<String, String> map) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setRequestParams(map);
        }
        return this;
    }

    public final TTCJPayUtils setRiskInfoParams(Map<String, String> map) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setRiskInfoParams(map);
        }
        return this;
    }

    public final TTCJPayUtils setScreenOrientationType(int i) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setScreenOrientationType(i);
        }
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setServerType(int i) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setServerType(i);
        }
        return this;
    }

    public final TTCJPayUtils setToastAdapter(TTCJPayToastAdapter tTCJPayToastAdapter) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setToastAdapter(tTCJPayToastAdapter);
        }
        return this;
    }

    public final TTCJPayUtils setTrackInfo(JSONObject jSONObject) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setTrackInfo(jSONObject);
        }
        return this;
    }

    public final TTCJPayUtils setUid(String str) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setUid(str);
        }
        return this;
    }

    @Deprecated(message = "to be removed")
    public final int getAppVersionCode(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            return cJPayUtils.getAppVersionCode(applicationContext);
        }
        return 0;
    }

    public final JSONObject getCJPayInfo(HashMap<String, String> sceneContext) {
        Intrinsics.checkNotNullParameter(sceneContext, "sceneContext");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils == null) {
            return null;
        }
        return cJPayUtils.getCJPayInfo(sceneContext);
    }

    public final String getSettingsInfo(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils == null) {
            return null;
        }
        return cJPayUtils.getSettingsInfo(key);
    }

    public final boolean isCloudUnionPayInstalled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("cloudUnionPay");
        if (cJPayUtils != null) {
            return cJPayUtils.isCloudUnionPayInstalled(context);
        }
        return false;
    }

    public final void myBankCard(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("myBankCard");
        if (cJPayUtils != null) {
            cJPayUtils.myBankCard(schema);
        }
    }

    public final TTCJPayUtils setBasicModeCallback(IBasicMode basicModeCallback) {
        Intrinsics.checkNotNullParameter(basicModeCallback, "basicModeCallback");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setBasicModeCallback(basicModeCallback);
        }
        return this;
    }

    public final TTCJPayUtils setBlockDialog(IBlockDialog blockDialog) {
        Intrinsics.checkNotNullParameter(blockDialog, "blockDialog");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setBlockDialog(blockDialog);
        }
        return this;
    }

    public final TTCJPayUtils setCustomerServiceCallback(ICustomerServiceCallback customerServiceCallback) {
        Intrinsics.checkNotNullParameter(customerServiceCallback, "customerServiceCallback");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setCustomerServiceCallback(customerServiceCallback);
        }
        return this;
    }

    public final TTCJPayUtils setH5NotificationCallback(IH5NotificationCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setH5NotificationCallback(callback);
        }
        return this;
    }

    public final void setHostJSBMethodsInterface(TTCJPayHostJSBMethodsInterface hostJSBMethodsInterface) {
        Intrinsics.checkNotNullParameter(hostJSBMethodsInterface, "hostJSBMethodsInterface");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setHostJSBMethodsInterface(hostJSBMethodsInterface);
        }
    }

    public final TTCJPayUtils setHostLoginService(ICJHostLoginService loginService) {
        Intrinsics.checkNotNullParameter(loginService, "loginService");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setHostLoginService(loginService);
        }
        return this;
    }

    public final TTCJPayUtils setHostPrivacyService(ICJHostPrivacyService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setHostPrivacyService(service);
        }
        return this;
    }

    public final void setNetworkInterceptor(Object obj) {
        if (this.mCjPayUtils != null) {
            ITTCJPayUtilsCompat iTTCJPayUtilsCompat = this.mCjPayUtils;
            if (iTTCJPayUtilsCompat != null) {
                iTTCJPayUtilsCompat.setNetworkInterceptor(obj);
                return;
            }
            return;
        }
        if (obj == null) {
            return;
        }
        this.mNetInterceptors.add(obj);
    }

    public final TTCJPayUtils setPhoneCarrierService(ITTCJPayPhoneCarrierService phoneCarrierService) {
        Intrinsics.checkNotNullParameter(phoneCarrierService, "phoneCarrierService");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setPhoneCarrierService(phoneCarrierService);
        }
        return this;
    }

    public final TTCJPayUtils setTitleBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setTitleBitmap(bitmap);
        }
        return this;
    }

    public final TTCJPayUtils setTitleStr(String titleStr) {
        Intrinsics.checkNotNullParameter(titleStr, "titleStr");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.setTitleStr(titleStr);
        }
        return this;
    }

    public final void tradeManager(String smchId) {
        Intrinsics.checkNotNullParameter(smchId, "smchId");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.tradeManager(smchId);
        }
    }

    public final void tradeRecord(String smchId) {
        Intrinsics.checkNotNullParameter(smchId, "smchId");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.tradeRecord(smchId);
        }
    }

    public final ITTCJPayUtilsCompat getCJPayUtils(String str) {
        ITTCJPayUtilsCompat tTCJPayUtilsCompat;
        String str2;
        CJLocalTestService cJLocalTestService;
        INetEnv netEnvHelper;
        ITTCJPayUtilsCompat iTTCJPayUtilsCompat = this.mCjPayUtils;
        if (iTTCJPayUtilsCompat != null) {
            return iTTCJPayUtilsCompat;
        }
        if (!this.hostInitTriggered.getAndSet(true)) {
            getHostService().onSDKInvoke();
        }
        CJPayAPI.LIZ.getClass();
        CJPayApiService cJPayApiService = (CJPayApiService) CJServiceManager.INSTANCE.getService(CJPayApiService.class);
        if (cJPayApiService != null) {
            tTCJPayUtilsCompat = cJPayApiService.getTTCJPayUtilsCompat();
        } else {
            tTCJPayUtilsCompat = null;
        }
        this.mCjPayUtils = tTCJPayUtilsCompat;
        ITTCJPayUtilsCompat iTTCJPayUtilsCompat2 = this.mCjPayUtils;
        if (iTTCJPayUtilsCompat2 != null) {
            Iterator<Object> it = this.mNetInterceptors.iterator();
            while (it.hasNext()) {
                iTTCJPayUtilsCompat2.setNetworkInterceptor(it.next());
            }
            iTTCJPayUtilsCompat2.setFaceLive(this.mFaceLive);
            if (getHostService().isLocalTestChannel() && (netEnvHelper = getHostService().getNetEnvHelper()) != null && netEnvHelper.isBoe()) {
                iTTCJPayUtilsCompat2.setServerType(2);
            }
        }
        if (this.mCjPayUtils == null) {
            if (getHostService().isLocalTestChannel() && (cJLocalTestService = (CJLocalTestService) CJServiceManager.INSTANCE.getService(CJLocalTestService.class)) != null) {
                cJLocalTestService.showPluginNotReadyEnvTip();
            }
            getLogService().w(this.TAG$1, "mCjPayUtils is null!");
            try {
                ABTestService aBTestService = (ABTestService) CJServiceManager.INSTANCE.getService(ABTestService.class);
                String str3 = "0";
                if (aBTestService != null && (str2 = (String) aBTestService.experimentKeyGetValue("cjpay_load_cjplugin", String.class, "0", true)) != null) {
                    str3 = str2;
                }
                String str4 = this.CJPAY_CJPAYUTILS_IS_NULL;
                JSONObject jSONObject = new JSONObject();
                KtSafeMethodExtensionKt.safePut(jSONObject, "isLoadCjPlugin", str3);
                KtSafeMethodExtensionKt.safePut(jSONObject, "trigger_from", str);
                StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                KtSafeMethodExtensionKt.safePut(jSONObject, "stack_trace", ArraysKt___ArraysKt.joinToString$default(stackTrace, "\n ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                reportTea(str4, jSONObject);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return this.mCjPayUtils;
    }

    public final void openH5ByScheme(final String scheme) {
        Object objCreateFailure;
        String str;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        try {
            ABTestService aBTestService = (ABTestService) CJServiceManager.INSTANCE.getService(ABTestService.class);
            boolean z = true;
            if (aBTestService == null || (str = (String) aBTestService.experimentKeyGetValue("cjpay_load_cjplugin", String.class, "0", true)) == null) {
                str = "0";
            }
            ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("openH5ByScheme");
            if (cJPayUtils == null) {
                try {
                    if (Intrinsics.areEqual(ProfileManager.VERSION, str)) {
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        IHostEnvController envController = getHostService().getEnvController();
                        if (envController != null) {
                            envController.loadCJPlugin("TTCJPayUtils.openH5ByScheme", new CJCallback<CJPluginLoadedResult>() { // from class: com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils$openH5ByScheme$1$1$1
                                @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
                                public void onResult(CJResult<CJPluginLoadedResult> result) {
                                    boolean z2;
                                    Object obj;
                                    Intrinsics.checkNotNullParameter(result, "result");
                                    ALogService logService = this.$this_runCatching.getLogService();
                                    String tag = this.$this_runCatching.getTAG();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("≈ loadPlugin result: ");
                                    sb.append(result);
                                    logService.i(tag, StringBuilderCache.release(sb));
                                    boolean z3 = false;
                                    if (result.getData() == CJPluginLoadedResult.SUCCESS) {
                                        ITTCJPayUtilsCompat cJPayUtils2 = this.$this_runCatching.getCJPayUtils("openH5ByScheme_after_load_plugin");
                                        z2 = true;
                                        if (cJPayUtils2 != null) {
                                            cJPayUtils2.openH5ByScheme(scheme);
                                            z3 = true;
                                        } else {
                                            z3 = true;
                                            z2 = false;
                                        }
                                    } else {
                                        z2 = false;
                                    }
                                    TTCJPayUtils tTCJPayUtils = this.$this_runCatching;
                                    String str2 = tTCJPayUtils.CJPAY_OPEN_SCHEMA_AFTER_LOAD_PLUGIN;
                                    JSONObject jSONObject = new JSONObject();
                                    long j = jCurrentTimeMillis;
                                    String str3 = scheme;
                                    KtSafeMethodExtensionKt.safePut(jSONObject, "load_error_msg", result.getMsg());
                                    KtSafeMethodExtensionKt.safePut(jSONObject, "duration", Long.valueOf(System.currentTimeMillis() - j));
                                    KtSafeMethodExtensionKt.safePut(jSONObject, "schema", str3);
                                    String str4 = "0";
                                    if (!z3) {
                                        obj = "0";
                                    } else {
                                        obj = ProfileManager.VERSION;
                                    }
                                    KtSafeMethodExtensionKt.safePut(jSONObject, "loadPluginSuccess", obj);
                                    if (z2) {
                                        str4 = ProfileManager.VERSION;
                                    }
                                    KtSafeMethodExtensionKt.safePut(jSONObject, "openSuccess", str4);
                                    String queryParameter = CJSchemaExtensionKt.getQueryParameter(str3, "url");
                                    String str5 = "";
                                    if (queryParameter == null) {
                                        queryParameter = "";
                                    }
                                    KtSafeMethodExtensionKt.safePut(jSONObject, "url", queryParameter);
                                    String queryParameter2 = CJSchemaExtensionKt.getQueryParameter(str3, "surl");
                                    if (queryParameter2 != null) {
                                        str5 = queryParameter2;
                                    }
                                    KtSafeMethodExtensionKt.safePut(jSONObject, "surl", str5);
                                    KtSafeMethodExtensionKt.safePut(jSONObject, "function", "openH5ByScheme");
                                    KtSafeMethodExtensionKt.safePut(jSONObject, "tag", ProfileManager.VERSION);
                                    tTCJPayUtils.reportTea(str2, jSONObject);
                                }
                            });
                        }
                    }
                    objCreateFailure2 = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                Result.m1865boximpl(objCreateFailure2);
                z = false;
            } else {
                cJPayUtils.openH5ByScheme(scheme);
            }
            String str2 = this.OPEN_SCHEMA_EVENT_NAME;
            JSONObject jSONObject = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject, "schema", scheme);
            KtSafeMethodExtensionKt.safePut(jSONObject, "isLoadCjPlugin", str);
            KtSafeMethodExtensionKt.safePut(jSONObject, "first_open_success", KtSafeMethodExtensionKt.tf(z, ProfileManager.VERSION, "0"));
            String queryParameter = CJSchemaExtensionKt.getQueryParameter(scheme, "url");
            String str3 = "";
            if (queryParameter == null) {
                queryParameter = "";
            }
            KtSafeMethodExtensionKt.safePut(jSONObject, "url", queryParameter);
            String queryParameter2 = CJSchemaExtensionKt.getQueryParameter(scheme, "surl");
            if (queryParameter2 != null) {
                str3 = queryParameter2;
            }
            KtSafeMethodExtensionKt.safePut(jSONObject, "surl", str3);
            KtSafeMethodExtensionKt.safePut(jSONObject, "function", "openH5ByScheme");
            KtSafeMethodExtensionKt.safePut(jSONObject, "tag", ProfileManager.VERSION);
            reportTea(str2, jSONObject);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ITTCJPayUtilsCompat cJPayUtils2 = getCJPayUtils("openH5ByScheme");
            if (cJPayUtils2 != null) {
                cJPayUtils2.openH5ByScheme(scheme);
            }
            getLogService().i(this.TAG$1, thM1869exceptionOrNullimpl.getMessage());
        }
    }

    public final void openOCR(String rule, ICJPayServiceRetCallBack iCJPayServiceRetCallBack) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.openOCR(rule, iCJPayServiceRetCallBack);
        }
    }

    public final void openTestPage(Activity activity, String schema) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        ICJDemoRouter cJPayDemoRouter = getCJPayDemoRouter();
        if (cJPayDemoRouter != null) {
            cJPayDemoRouter.openTestPage(activity, schema);
        }
    }

    public final String readString(String key, String defaultValue) {
        String string;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null && (string = cJPayUtils.readString(key, defaultValue)) != null) {
            return string;
        }
        return defaultValue;
    }

    public final void storeString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.storeString(key, value);
        }
    }

    public final void reportTea(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(getCategoryCommonParams());
            KtSafeMethodExtensionKt.safePutAll(jSONObject2, jSONObject);
            KtSafeMethodExtensionKt.safePut(jSONObject2, "report_event_name", str);
            getEventService().onEventV3(str, jSONObject2);
            getLogService().i(this.TAG$1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean handleCodeScanResult(Context context, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://tp-pay.snssdk.com/.*", "https://api.doupay.com/.*"});
        ALogService logService = getLogService();
        String str = this.TAG$1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleCodeScanResult url:");
        sb.append(url);
        logService.i(str, StringBuilderCache.release(sb));
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (new Regex((String) it.next()).matches(url)) {
                    ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
                    if (cJPayUtils != null) {
                        return cJPayUtils.verifyScanResultSync(context, url);
                    }
                }
            }
        }
        return false;
    }

    public final void aliPay(Context context, String str, ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("aliPay2");
        if (cJPayUtils != null) {
            cJPayUtils.aliPay(context, str, onPayResultCallback);
        }
    }

    public final void cloudUnionPay(Context context, String str, ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("cloudUnionPay2");
        if (cJPayUtils != null) {
            cJPayUtils.cloudUnionPay(context, str, onPayResultCallback);
        }
    }

    public final void executeCloseAndCallback(Context context, String method, JSONObject params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.executeCloseAndCallback(context, method, params);
        }
    }

    public final JSONObject getFinanceRiskWithScene(String scene, String triggerAction, Map<String, ? extends Object> map) {
        JSONObject financeRiskWithScene;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(triggerAction, "triggerAction");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils == null || (financeRiskWithScene = cJPayUtils.getFinanceRiskWithScene(scene, triggerAction, map)) == null) {
            return new JSONObject();
        }
        return financeRiskWithScene;
    }

    public final void openPayScoreWithParams(Context context, JSONObject params, ICJPayXBridgeCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.openPayScoreWithParams(context, params, callback);
        }
    }

    public final void outerBDPay(Context context, String str, PayCallback payCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(payCallback, "payCallback");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.outerBDPay(context, str, payCallback);
        }
    }

    public final void aliPay(Context context, String str, ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback, ICJPayBasisPaymentService.OnResultCallback onResultCallback) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("aliPay1");
        if (cJPayUtils != null) {
            cJPayUtils.aliPay(context, str, onPayResultCallback, onResultCallback);
        }
    }

    public final void cloudUnionPay(Context context, String str, ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback, ICJPayBasisPaymentService.OnResultCallback onResultCallback) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("cloudUnionPay1");
        if (cJPayUtils != null) {
            cJPayUtils.cloudUnionPay(context, str, onPayResultCallback, onResultCallback);
        }
    }

    public final void authAlipay(Activity activity, String authInfo, boolean z, TTCJPayAlipayAuthCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(authInfo, "authInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("authAlipay");
        if (cJPayUtils != null) {
            cJPayUtils.authAlipay(activity, authInfo, z, callback);
        }
    }

    @Deprecated(message = "this function is deprecated!", replaceWith = @ReplaceWith(expression = "execute()", imports = {}))
    public final void executeAggregatePayment(int i, String tradeName, String appId, String merchantId) {
        Intrinsics.checkNotNullParameter(tradeName, "tradeName");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(merchantId, "merchantId");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.executeAggregatePayment(i, tradeName, appId, merchantId);
        }
    }

    public final void handleXBridgeMethod(Context context, String method, JSONObject params, ICJPayXBridgeCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.handleXBridgeMethod(context, method, params, callback);
        }
    }

    public final void openH5(String str, String str2, String str3, String str4) {
        openH5(str, str2, str3, str4, null);
        String str5 = this.OPEN_SCHEMA_EVENT_NAME;
        JSONObject jSONObject = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject, "schema", str);
        KtSafeMethodExtensionKt.safePut(jSONObject, "function", "openH5");
        KtSafeMethodExtensionKt.safePut(jSONObject, "tag", ProfileManager.VERSION);
        reportTea(str5, jSONObject);
    }

    public final void wxPay(Context context, String str, String wxPayType, ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback) {
        Intrinsics.checkNotNullParameter(wxPayType, "wxPayType");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("wxPay2");
        if (cJPayUtils != null) {
            cJPayUtils.wxPay(context, str, wxPayType, onPayResultCallback);
        }
    }

    public final void externalBizReport(String type, String name, long j, String desc, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.externalBizReport(type, name, j, desc, jSONObject);
        }
    }

    @Deprecated(message = "this function is deprecated!")
    public final void openRealNameSetPassword(Activity activity, String str, String str2, String str3, TTCJPayRealNamePasswordCallback tTCJPayRealNamePasswordCallback) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.openRealNameSetPassword(activity, str, str2, str3, tTCJPayRealNamePasswordCallback);
        }
    }

    public final void wxPay(Context context, String str, String wxPayType, ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback, ICJPayBasisPaymentService.OnResultCallback onResultCallback) {
        Intrinsics.checkNotNullParameter(wxPayType, "wxPayType");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("wxPay1");
        if (cJPayUtils != null) {
            cJPayUtils.wxPay(context, str, wxPayType, onPayResultCallback, onResultCallback);
        }
    }

    public final void openH5CashDesk(String str, JSONObject jSONObject, JSONObject jSONObject2, int i, String str2) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.openH5CashDesk(str, jSONObject, jSONObject2, i, str2);
        }
        String str3 = this.OPEN_SCHEMA_EVENT_NAME;
        JSONObject jSONObject3 = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject3, "schema", str);
        KtSafeMethodExtensionKt.safePut(jSONObject3, "function", "openH5CashDesk");
        KtSafeMethodExtensionKt.safePut(jSONObject3, "tag", ProfileManager.VERSION);
        reportTea(str3, jSONObject3);
    }

    public final void openRealNameAuth(Activity activity, String merchantId, String appId, String eventTrack, TTCJPayRealNameAuthCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(merchantId, "merchantId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(eventTrack, "eventTrack");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.openRealNameAuth(activity, merchantId, appId, eventTrack, callback);
        }
    }

    public final void openH5(String str, String str2, String str3, String str4, String str5) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("openH5");
        if (cJPayUtils != null) {
            cJPayUtils.openH5(str, str2, str3, str4, str5);
        }
        String str6 = this.OPEN_SCHEMA_EVENT_NAME;
        JSONObject jSONObject = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject, "schema", str);
        KtSafeMethodExtensionKt.safePut(jSONObject, "function", "openH5");
        KtSafeMethodExtensionKt.safePut(jSONObject, "tag", "2");
        reportTea(str6, jSONObject);
    }

    public final void openH5ModalView(String url, int i, boolean z, String bgColor, int i2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.openH5ModalView(url, i, z, bgColor, i2);
        }
        String str = this.OPEN_SCHEMA_EVENT_NAME;
        JSONObject jSONObject = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject, "schema", url);
        KtSafeMethodExtensionKt.safePut(jSONObject, "function", "openH5ModalView");
        KtSafeMethodExtensionKt.safePut(jSONObject, "tag", ProfileManager.VERSION);
        reportTea(str, jSONObject);
    }

    public final void payFromSubProcess(String str, int i, String str2, String str3, String str4, IH5PayCallback iH5PayCallback) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.payFromSubProcess(str, i, str2, str3, str4, iH5PayCallback);
        }
    }

    @Deprecated(message = "this function is deprecated!")
    public final void openH5ModalView(Context context, String url, int i, boolean z, String bgColor, int i2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.openH5ModalView(context, url, i, z, bgColor, i2);
        }
        String str = this.OPEN_SCHEMA_EVENT_NAME;
        JSONObject jSONObject = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject, "schema", url);
        KtSafeMethodExtensionKt.safePut(jSONObject, "function", "openH5ModalView");
        KtSafeMethodExtensionKt.safePut(jSONObject, "tag", "2");
        reportTea(str, jSONObject);
    }

    public final void pay(String str, int i, String str2, String str3, String str4, IH5PayCallback iH5PayCallback) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("pay1");
        if (cJPayUtils != null) {
            cJPayUtils.pay(str, i, str2, str3, str4, iH5PayCallback);
        }
    }

    public final void outerBDPay(Context context, String str, Map<String, String> map, String str2, String str3, boolean z, PayCallback payCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(payCallback, "payCallback");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.outerBDPay(context, str, map, str2, str3, z, payCallback);
        }
    }

    @Deprecated(message = "this function is deprecated!")
    public final void openH5ModalView(Context context, String url, int i, boolean z, String bgColor, int i2, Uri uri) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.openH5ModalView(context, url, i, z, bgColor, i2, uri);
        }
        String str = this.OPEN_SCHEMA_EVENT_NAME;
        JSONObject jSONObject = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject, "schema", url);
        KtSafeMethodExtensionKt.safePut(jSONObject, "function", "openH5ModalView");
        KtSafeMethodExtensionKt.safePut(jSONObject, "tag", "3");
        reportTea(str, jSONObject);
    }

    public final void openRealNameAuth(Activity activity, String merchantId, String appId, String eventTrack, String theme, String scene, TTCJPayRealNameAuthCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(merchantId, "merchantId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(eventTrack, "eventTrack");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.openRealNameAuth(activity, merchantId, appId, eventTrack, theme, scene, callback);
        }
    }

    public final void pay(String str, int i, String str2, String str3, String str4, String str5, IH5PayCallback iH5PayCallback) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("pay2");
        if (cJPayUtils != null) {
            cJPayUtils.pay(str, i, str2, str3, str4, str5, iH5PayCallback);
        }
    }

    public final void pay(String str, int i, String str2, String str3, String str4, String str5, Boolean bool, IH5PayCallback iH5PayCallback) {
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("pay3");
        if (cJPayUtils != null) {
            cJPayUtils.pay(str, i, str2, str3, str4, str5, bool, iH5PayCallback);
        }
    }

    public final void openRealNameAuth(Activity activity, String merchantId, String appId, String eventTrack, String theme, String scene, String style, TTCJPayRealNameAuthCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(merchantId, "merchantId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(eventTrack, "eventTrack");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITTCJPayUtilsCompat cJPayUtils = getCJPayUtils("unknown");
        if (cJPayUtils != null) {
            cJPayUtils.openRealNameAuth(activity, merchantId, appId, eventTrack, theme, scene, style, callback);
        }
    }
}
