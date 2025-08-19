package com.bytedance.android.ec.slice;

import O.O;
import X.C0D43;
import android.graphics.Typeface;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.android.ec.host.api.core.api.IECImageXService;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.hybrid.card.util.AsyncKt;
import com.bytedance.android.ec.hybrid.service.IECFontService;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.slice.ISliceDebugService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.slice.SliceInitService;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.bytedance.android.ecom.arch.slice.render.api.SlcEnvInfo;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.ISlcImageLoaderHook;
import com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectag.SlcECTagElementViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectaggroup.SlcECTagGroupElementViewManager;
import com.bytedance.android.ecom.arch.slice.utils.SlcVersionUtil;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.slice.api.ISliceInitService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class SliceInitService implements ISliceInitService {
    public static IECFontService _ecFontService;
    public static IECImageXService _ecIECImageXService;
    public static boolean isInit;
    public static volatile JSONObject sliceOptSwitch;
    public static final SliceInitService INSTANCE = new SliceInitService();
    public static final Lazy IS_DEBUG$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS306S0000000_10.get$arr$(9));
    public static final Lazy IS_LOCAL_TEST$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(23));
    public static final Lazy bgExecutor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(10));
    public static final Lazy slcEnvInfo$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(173));

    public final void slcLog(SlcLogBuilder slcLogBuilder, int i) {
    }

    @JvmStatic
    public static final ISliceInitService getService() {
        return INSTANCE;
    }

    public final JSONObject getSliceOptSwitch() {
        return sliceOptSwitch;
    }

    @Override // com.bytedance.android.slice.api.ISliceInitService
    public boolean hasInit() {
        return isInit;
    }

    public final ThreadPoolExecutor getBgExecutor() {
        return (ThreadPoolExecutor) bgExecutor$delegate.getValue();
    }

    public final boolean getIS_DEBUG() {
        return ((Boolean) IS_DEBUG$delegate.getValue()).booleanValue();
    }

    public final boolean getIS_LOCAL_TEST$ec_sdk_release() {
        return ((Boolean) IS_LOCAL_TEST$delegate.getValue()).booleanValue();
    }

    public final SlcEnvInfo getSlcEnvInfo() {
        return (SlcEnvInfo) slcEnvInfo$delegate.getValue();
    }

    private final IECFontService getECFontService() {
        IECFontService iECFontService = _ecFontService;
        if (iECFontService == null && (iECFontService = (IECFontService) ECSdk.INSTANCE.getService(IECFontService.class)) != null) {
            String simpleName = iECFontService.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) simpleName, (CharSequence) "DefaultImpl_", false, 2, (Object) null)) {
                _ecFontService = iECFontService;
            }
        }
        return iECFontService;
    }

    private final IECImageXService getECIECImageXService() {
        IECImageXService iECImageXService = _ecIECImageXService;
        if (iECImageXService == null && (iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class)) != null) {
            String simpleName = iECImageXService.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) simpleName, (CharSequence) "DefaultImpl_", false, 2, (Object) null)) {
                _ecIECImageXService = iECImageXService;
            }
        }
        return iECImageXService;
    }

    public final void updateSliceSwitch() {
        String str = "{}";
        try {
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null) {
                String str2 = (String) iAdapterService.getLiveSettingsValue("iesec_slice_opt_switch", "{}");
                if (str2 != null) {
                    str = str2;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sl.SliceInitService", "usli2sw", "java/lang/Throwable", ProfileManager.VERSION);
        }
        JSONObject jSONObject = toJSONObject(str);
        putImageLoaderHookConfig(jSONObject);
        sliceOptSwitch = jSONObject;
    }

    @Override // com.bytedance.android.slice.api.ISliceInitService
    public void initSlice() {
        if (isInit) {
            return;
        }
        isInit = true;
        ECServiceManager eCServiceManager = ECServiceManager.INSTANCE;
        if (eCServiceManager.hasService(IEShoppingHostService.class)) {
            ((IEShoppingHostService) eCServiceManager.getService(IEShoppingHostService.class)).scheduleOnBootFinish(new Runnable() { // from class: X.0zMH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SliceInitService.INSTANCE.getBgExecutor().execute(new Runnable() { // from class: X.0zMJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SliceInitService.INSTANCE.updateSliceSwitch();
                        }
                    });
                }
            });
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "SliceInitService_initSlice");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0zMI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SliceInitService.INSTANCE.getBgExecutor().execute(new Runnable() { // from class: X.0zMK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SliceInitService.INSTANCE.updateSliceSwitch();
                        }
                    });
                }
            }, 8000L);
        }
        SliceRender.INSTANCE.init(new ISliceRenderConfig() { // from class: com.bytedance.android.ec.slice.SliceInitService$initSlice$sliceRenderConfig$1
            public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SliceInitService$initSlice$sliceRenderConfig$1$extraGlobalProp$2) new Function0<HashMap<String, Object>>() { // from class: com.bytedance.android.ec.slice.SliceInitService$initSlice$sliceRenderConfig$1$extraGlobalProp$2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ HashMap<String, Object> invoke() {
                    HashMap<String, Object> map = new HashMap<>();
                    map.put("is_saas_app", Integer.valueOf(ECAppInfoService.INSTANCE.isSaas() ? 1 : 0));
                    map.put("ecom_sdk_version", String.valueOf(39600));
                    return map;
                }
            });

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final SlcEnvInfo getEnvInfo() {
                return SliceInitService.INSTANCE.getSlcEnvInfo();
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final boolean isDebug() {
                return SliceInitService.INSTANCE.getIS_DEBUG();
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final boolean isLocalTest() {
                return SliceInitService.INSTANCE.getIS_LOCAL_TEST$ec_sdk_release();
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final boolean isNightMode() {
                return ECAppInfoService.INSTANCE.isNightMode();
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final String getAppId() {
                return ECBaseHostService.INSTANCE.getIECHostAppInfo().getAppId();
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final String getAppVersionName() {
                return ECBaseHostService.INSTANCE.getIECHostAppInfo().getBussinessVersionName();
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final Map<String, Object> provideExtraGlobalProps() {
                return (HashMap) this.LIZ.getValue();
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final int getAppVersionNumber() {
                String appVersionName = getAppVersionName();
                try {
                    SlcVersionUtil slcVersionUtil = SlcVersionUtil.INSTANCE;
                    return slcVersionUtil.version2Number(slcVersionUtil.normalizeVersion(appVersionName));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.sl.SliceInitService$initSlice$sliceRenderConfig$1", "getAppVersionNumber", "java/lang/Throwable", ProfileManager.VERSION);
                    ensureNotReachHere(th, "slice get app version number error");
                    return 0;
                }
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final ISlcImageLoaderHook getImageLoaderHook() {
                IECImageXService iECImageXService = SliceInitService._ecIECImageXService;
                if (iECImageXService == null) {
                    iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
                    if (iECImageXService == null) {
                        return null;
                    }
                    String simpleName = iECImageXService.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    if (!StringsKt__StringsKt.contains$default((CharSequence) simpleName, (CharSequence) "DefaultImpl_", false, 2, (Object) null)) {
                        SliceInitService._ecIECImageXService = iECImageXService;
                    }
                }
                return iECImageXService.provideSlcImageHook();
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final boolean isShowSliceTag() {
                IECLocalService eCLocalService;
                ISliceDebugService iSliceDebugServiceSliceDebugShopping;
                if (!SliceInitService.INSTANCE.getIS_LOCAL_TEST$ec_sdk_release() || (eCLocalService = ECLocalService.INSTANCE.getInstance()) == null || (iSliceDebugServiceSliceDebugShopping = eCLocalService.sliceDebugShopping()) == null || !iSliceDebugServiceSliceDebugShopping.showSliceTag()) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final org.json.JSONObject provideSliceSwitch() throws org.json.JSONException {
                /*
                    r7 = this;
                    com.bytedance.android.ec.slice.SliceInitService r4 = com.bytedance.android.ec.slice.SliceInitService.INSTANCE
                    java.util.concurrent.ThreadPoolExecutor r1 = r4.getBgExecutor()
                    X.0zML r0 = new java.lang.Runnable() { // from class: X.0zML
                        public com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable _d_p;

                        static {
                            /*
                                X.0zML r0 = new X.0zML
                                r0.<init>()
                                
                                // error: 0x0005: SPUT (r0 I:X.0zML) X.0zML.a X.0zML
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1897140zML.<clinit>():void");
                        }

                        {
                            /*
                                r0 = this;
                                r0.<init>()
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1897140zML.<init>():void");
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            /*
                                r1 = this;
                                com.bytedance.android.ec.slice.SliceInitService r0 = com.bytedance.android.ec.slice.SliceInitService.INSTANCE
                                r0.updateSliceSwitch()
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1897140zML.run():void");
                        }
                    }
                    r1.execute(r0)
                    org.json.JSONObject r1 = r4.getSliceOptSwitch()
                    r3 = 0
                    if (r1 == 0) goto L5c
                    java.lang.String r0 = "template_cache_size"
                    java.lang.Object r1 = r1.opt(r0)
                L18:
                    r0 = 150(0x96, float:2.1E-43)
                    int r1 = X.C0DZ4.LJFF(r1, r0)
                    com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr r0 = com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr.INSTANCE
                    r0.resetCacheSize(r1)
                    com.bytedance.android.ec.sdk.helper.ECLocalService r0 = com.bytedance.android.ec.sdk.helper.ECLocalService.INSTANCE
                    com.bytedance.android.ec.local.api.IECLocalService r0 = r0.getInstance()
                    if (r0 == 0) goto L35
                    com.bytedance.android.ec.local.api.buynow.IDebugShoppingService r0 = r0.debugShopping()
                    if (r0 == 0) goto L35
                    com.bytedance.android.ec.local.api.buynow.SliceDebugOptSwitch r3 = r0.getSliceDebugOptSwitch()
                L35:
                    boolean r0 = r4.getIS_LOCAL_TEST$ec_sdk_release()
                    if (r0 == 0) goto L4f
                    r2 = 0
                    if (r3 == 0) goto L46
                    boolean r1 = r3.getEnableUse()
                    r0 = 1
                    if (r1 != r0) goto L46
                    r2 = 1
                L46:
                    if (r2 == 0) goto L4f
                    org.json.JSONObject r5 = r3.getOptSwitchJSONObject()
                L4c:
                    java.lang.Boolean r6 = java.lang.Boolean.FALSE
                    goto L5e
                L4f:
                    org.json.JSONObject r5 = r4.getSliceOptSwitch()
                    if (r5 != 0) goto L4c
                    java.lang.String r0 = "{}"
                    org.json.JSONObject r5 = r4.toJSONObject(r0)
                    goto L4c
                L5c:
                    r1 = r3
                    goto L18
                L5e:
                    boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> L8f
                    java.lang.String r2 = "slice_disable_radius_provider"
                    if (r0 == 0) goto L7c
                    com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L8f
                    java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
                    boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L8f
                    java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r2, r1, r6, r0)     // Catch: java.lang.Throwable -> L8f
                    if (r0 != 0) goto L77
                    kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L8f
                L77:
                    java.lang.Object r6 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r2, r0, r6)     // Catch: java.lang.Throwable -> L8f
                    goto L9b
                L7c:
                    com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L8f
                    java.lang.Class<java.lang.Boolean> r1 = java.lang.Boolean.class
                    boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L8f
                    java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r2, r1, r6, r0)     // Catch: java.lang.Throwable -> L8f
                    if (r0 != 0) goto L8d
                    kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L8f
                L8d:
                    r6 = r0
                    goto L9b
                L8f:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.e.co.op.ab.set3"
                    java.lang.String r0 = "get11dis7rad3pro37"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L9b:
                    java.lang.Boolean r6 = (java.lang.Boolean) r6
                    boolean r1 = r6.booleanValue()
                    java.lang.String r0 = "disable_radius_provider"
                    r5.put(r0, r1)
                    java.lang.String r1 = "enable_custom_a11y_process"
                    boolean r0 = X.C0D43.LIZIZ()
                    r5.put(r1, r0)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.slice.SliceInitService$initSlice$sliceRenderConfig$1.provideSliceSwitch():org.json.JSONObject");
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final void openDebugPanel(Map<String, ? extends Object> params) {
                IECLocalService eCLocalService;
                ISliceDebugService iSliceDebugServiceSliceDebugShopping;
                Intrinsics.checkNotNullParameter(params, "params");
                if (SliceInitService.INSTANCE.getIS_LOCAL_TEST$ec_sdk_release() && (eCLocalService = ECLocalService.INSTANCE.getInstance()) != null && (iSliceDebugServiceSliceDebugShopping = eCLocalService.sliceDebugShopping()) != null) {
                    iSliceDebugServiceSliceDebugShopping.openDebugPanel(params);
                }
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final void ensureNotReachHere(Throwable th, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                SliceInitService.INSTANCE.slcEnsureNotReachHere(th, msg);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final BaseSlcViewManager<?> createViewManager(String type, SlcTemplateContext templateContext) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(templateContext, "templateContext");
                if (Intrinsics.areEqual(type, "ECTag")) {
                    return new SlcECTagElementViewManager(templateContext);
                }
                if (Intrinsics.areEqual(type, "ECTagGroup")) {
                    return new SlcECTagGroupElementViewManager(templateContext);
                }
                return null;
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final void log(final int i, final Function1<? super SlcLogBuilder, Unit> logBuilder) {
                Intrinsics.checkNotNullParameter(logBuilder, "logBuilder");
                SliceInitService sliceInitService = SliceInitService.INSTANCE;
                if (sliceInitService.getIS_LOCAL_TEST$ec_sdk_release()) {
                    SlcLogBuilder slcLogBuilder = new SlcLogBuilder();
                    logBuilder.invoke(slcLogBuilder);
                    sliceInitService.slcLog(slcLogBuilder, i);
                } else {
                    if (i < 4) {
                        return;
                    }
                    AsyncKt.safeAsync(new Runnable() { // from class: X.0zMG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SlcLogBuilder slcLogBuilder2 = new SlcLogBuilder();
                            logBuilder.invoke(slcLogBuilder2);
                            IECHostALogService iECHostALogService = ECBaseHostService.INSTANCE.getIECHostALogService();
                            if (iECHostALogService != null) {
                                iECHostALogService.log(i, slcLogBuilder2.getTag(), slcLogBuilder2.getMsg());
                            }
                        }
                    });
                }
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final Object provideImageCallerContext(String bizTag, String sceneTag) {
                Intrinsics.checkNotNullParameter(bizTag, "bizTag");
                Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
                IECImageXService iECImageXService = SliceInitService._ecIECImageXService;
                if (iECImageXService == null) {
                    iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
                    if (iECImageXService == null) {
                        return null;
                    }
                    String simpleName = iECImageXService.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    if (!StringsKt__StringsKt.contains$default((CharSequence) simpleName, (CharSequence) "DefaultImpl_", false, 2, (Object) null)) {
                        SliceInitService._ecIECImageXService = iECImageXService;
                    }
                }
                return iECImageXService.provideImageCallerContext(bizTag, sceneTag);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final void logEvent(String event, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(params, "params");
                try {
                    JSONObject jSONObject = new JSONObject(params);
                    jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                    ECEventService.INSTANCE.logV3(event, jSONObject);
                    if (SliceInitService.INSTANCE.getIS_LOCAL_TEST$ec_sdk_release()) {
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("slice_perf_event");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("event:");
                        sb.append(event);
                        sb.append(", total:");
                        sb.append(params.get("total_time"));
                        sb.append(", template:");
                        sb.append(params.get("template_name"));
                        sb.append(", ");
                        sb.append(params);
                        eCLoggerTag.d(StringBuilderCache.release(sb));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.sl.SliceInitService$initSlice$sliceRenderConfig$1", "le", "java/lang/Throwable", ProfileManager.VERSION);
                    SliceInitService.INSTANCE.slcEnsureNotReachHere(th, null);
                }
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final Typeface getTypeface(String fontFamily, int i, boolean z) {
                Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
                IECFontService iECFontService = SliceInitService._ecFontService;
                if (iECFontService == null) {
                    iECFontService = (IECFontService) ECSdk.INSTANCE.getService(IECFontService.class);
                    if (iECFontService == null) {
                        return null;
                    }
                    String simpleName = iECFontService.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    if (!StringsKt__StringsKt.contains$default((CharSequence) simpleName, (CharSequence) "DefaultImpl_", false, 2, (Object) null)) {
                        SliceInitService._ecFontService = iECFontService;
                    }
                }
                return iECFontService.getFontSync(fontFamily, i, z);
            }

            @Override // com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig
            public final void reportMonitorEvent(String name, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                Intrinsics.checkNotNullParameter(name, "name");
                IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
                if (iECMonitorService != null) {
                    iECMonitorService.monitorEvent(name, jSONObject, jSONObject2, jSONObject3);
                }
            }
        });
        SlcGeckoTemplateMgr.INSTANCE.initGeckoConfig(new SlcGeckoConfig());
    }

    private final void putCustomA11yConfig(JSONObject jSONObject) {
        try {
            Result.m1866constructorimpl(jSONObject.put("enable_custom_a11y_process", C0D43.LIZIZ()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sl.SliceInitService", "putCustomA11yConfig", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void putImageLoaderHookConfig(JSONObject jSONObject) {
        try {
            Result.m1866constructorimpl(jSONObject.put("use_image_loader_hook", C0D43.LIZJ()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sl.SliceInitService", "puimloa1hocon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final JSONObject toJSONObject(String str) {
        try {
            if (AnchorV3ParamKt.isNotNullOrEmpty(str)) {
                return new JSONObject(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sl.SliceInitService", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            slcEnsureNotReachHere(e, "switch_json_format_error");
        }
        return new JSONObject();
    }

    public final void slcEnsureNotReachHere(Throwable th, String str) {
        boolean z;
        JSONObject jSONObject = sliceOptSwitch;
        if (jSONObject != null && jSONObject.optBoolean("disable_slardar_custom_rate")) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
            if (eCAppInfoService.isDouyinAndDefault() || eCAppInfoService.isDyLite()) {
                if (th == null) {
                    if (!AnchorV3ParamKt.isNotNullOrEmpty(str)) {
                        return;
                    }
                    try {
                        th = new Throwable(str);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.sl.SliceInitService", "slcensnot1rea5her", "java/lang/Throwable", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(th2, "slice_sdk_exception:");
                        return;
                    }
                }
                ECExceptionMonitor.LIZIZ("slice_sdk_monitor", O.C("slice_sdk_exception:", str), th);
                return;
            }
        }
        if (th != null) {
            if (AnchorV3ParamKt.isNotNullOrEmpty(str)) {
                ECExceptionMonitor.ensureNotReachHere(th, O.C("slice_sdk_exception:", str));
                return;
            } else {
                if (str != null && str.length() != 0) {
                    return;
                }
                ECExceptionMonitor.ensureNotReachHere(th, "slice_sdk_exception:");
                return;
            }
        }
        if (!AnchorV3ParamKt.isNotNullOrEmpty(str)) {
            return;
        }
        ECExceptionMonitor.ensureNotReachHere(O.C("slice_sdk_exception:", str));
    }
}
