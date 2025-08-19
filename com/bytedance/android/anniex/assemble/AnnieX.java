package com.bytedance.android.anniex.assemble;

import X.C1170010gRY;
import X.C1490230om2;
import X.C1521720pap;
import X.C1526030phm;
import X.C1526070phq;
import X.C1527960pkt;
import X.C1534810pvw;
import X.C1534890pw4;
import X.C1534920pw7;
import X.C1534960pwB;
import X.C1535480px1;
import X.C1535710pxO;
import X.C2305291F5g;
import X.InterfaceC1529160pmp;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.android.anniex.base.service.AnnieXServiceCenter;
import com.bytedance.android.anniex.base.service.AnnieXServiceProvider;
import com.bytedance.android.anniex.base.service.IAnnieXService;
import com.bytedance.android.anniex.container.popup.AnnieXPopUpService;
import com.bytedance.android.anniex.container.util.AnnieXContainerManager;
import com.bytedance.android.anniex.lite.base.IAnnieXLynxProcess;
import com.bytedance.android.anniex.lite.base.ILitePageService;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.redirect.AnnieXRedirectImplProcessor;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IKitService;
import com.bytedance.ies.bullet.service.base.api.BaseServiceContext;
import com.bytedance.ies.bullet.service.base.api.IBulletUIService;
import com.bytedance.ies.bullet.service.base.api.IServiceContextKt;
import com.bytedance.ies.bullet.service.base.api.UIShowConfig;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.services.IPiaLifeCycleService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieX {
    public static volatile Boolean LIZ;
    public static IAnnieXRedirectProcessor LIZIZ;
    public static final AnnieX INSTANCE = new AnnieX();
    public static final Object LIZJ = new Object();

    @JvmStatic
    public static final boolean LJII() {
        AnnieXRuntime.LIZ().LJII();
        return false;
    }

    public static LinkedHashMap LJ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : AnnieXContainerManager.LIZLLL().entrySet()) {
            Object obj = ((Reference) entry.getValue()).get();
            if (obj != null) {
                linkedHashMap.put(entry.getKey(), new WeakReference(obj));
            }
        }
        return linkedHashMap;
    }

    @Deprecated(message = "临时接口，只用于 HybridKit 下线逻辑")
    public static boolean LIZLLL() {
        boolean zBooleanValue;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Boolean bool;
        Boolean bool2 = LIZ;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.anniex.assemble.initialize.impl.LynxServiceExperiment");
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("forceLynxServiceToAnnieX", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.ass18.AnnieX", "forceLynxServiceToAnnieX", "java/lang/Exception", ProfileManager.VERSION);
        }
        if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Boolean) && (bool = (Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        LIZ = Boolean.valueOf(zBooleanValue);
        return zBooleanValue;
    }

    public final boolean closeContainerById(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        return AnnieXContainerManager.LIZIZ(containerId);
    }

    public final void init(InitializeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        BulletSdk.INSTANCE.init(config);
    }

    public static C1535710pxO LIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C1535480px1 c1535480px1 = new C1535480px1();
        block.invoke(c1535480px1);
        return new C1535710pxO(c1535480px1);
    }

    public static void LIZJ(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        InterfaceC1529160pmp interfaceC1529160pmp = (InterfaceC1529160pmp) AnnieXRuntime.LIZ.getValue();
        if (interfaceC1529160pmp != null) {
            interfaceC1529160pmp.initRelax(application);
        }
    }

    public final boolean enablePia(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C1526030phm.LIZIZ("default_bid");
        IPiaLifeCycleService iPiaLifeCycleServiceLIZ = C1526070phq.LIZ();
        if (iPiaLifeCycleServiceLIZ != null) {
            return iPiaLifeCycleServiceLIZ.LIZJ(url);
        }
        return false;
    }

    public static IAnnieXRedirectProcessor LJFF(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (LIZIZ == null) {
            synchronized (LIZJ) {
                if (LIZIZ == null) {
                    BulletSdk.INSTANCE.ensureDefaultBidReady(application);
                    if (IConditionCallKt.enableAnnieXRedirectRts()) {
                        HybridLogger.INSTANCE.i("AnnieXRedirect", "rts redirect", null, null);
                        LIZIZ = new C2305291F5g();
                    } else {
                        HybridLogger.INSTANCE.i("AnnieXRedirect", "kotlin redirect", null, null);
                        LIZIZ = new AnnieXRedirectImplProcessor();
                    }
                }
            }
        }
        IAnnieXRedirectProcessor iAnnieXRedirectProcessor = LIZIZ;
        Intrinsics.checkNotNull(iAnnieXRedirectProcessor);
        return iAnnieXRedirectProcessor;
    }

    public final void ensureLynxInitialized(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("XInit", "call ensureLynxInitialized", null, null);
        BulletSdk bulletSdk = BulletSdk.INSTANCE;
        if (!bulletSdk.isDefaultBidReady()) {
            synchronized (this) {
                if (!bulletSdk.isDefaultBidReady()) {
                    bulletSdk.ensureDefaultBidReady(context);
                }
            }
        }
        IKitService iKitService = (IKitService) ServiceCenter.Companion.instance().get(ILynxKitService.class);
        if (iKitService != null) {
            hybridLogger.i("XInit", "call initKit", null, null);
            if (!iKitService.ready()) {
                BulletEnv.Companion companion = BulletEnv.Companion;
                iKitService.initKit(new C1521720pap(new BaseServiceContext(companion.getInstance().getApplication(), companion.getInstance().LIZ), "default_bid"));
            }
        }
    }

    public static IAnnieXService LJI(Class clazz, String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        AnnieXServiceCenter.LIZ.getClass();
        return AnnieXServiceCenter.LIZLLL(clazz, bid);
    }

    @Deprecated(message = "容器不保证使用此方法注入的端能力一定会生效", replaceWith = @ReplaceWith(expression = "IAnnieXHostDepend.createServiceProvider", imports = {}))
    public static void LJIIIZ(String bid, AnnieXServiceProvider serviceProvider) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(serviceProvider, "serviceProvider");
        AnnieXServiceCenter.LIZ.getClass();
        if (AnnieXServiceCenter.LJ().containsKey(bid)) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("duplicate register ServiceProvider on bid=");
            sb.append(bid);
            hybridLogger.e("XInit", StringBuilderCache.release(sb), null, null);
            return;
        }
        AnnieXServiceCenter.LJ().put(bid, serviceProvider);
    }

    public static boolean LJIIIIZZ(AnnieX annieX, Context context, Uri schema) {
        Triple triple;
        boolean z;
        IBulletUIService c1534890pw4;
        Boolean boolValueOf;
        Integer num;
        boolean z2;
        AFLambdaS389S0000000_31 block = AFLambdaS389S0000000_31.get$arr$(3);
        annieX.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(block, "block");
        String queryParameter = schema.getQueryParameter("bid");
        if (queryParameter == null) {
            queryParameter = "default_bid";
        }
        BulletSdk.INSTANCE.ensureDefaultBidReady(context);
        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1490230om2 c1490230om2 = new C1490230om2();
        String strLIZIZ = C1534810pvw.LIZIZ(schema);
        String str = "flow";
        Integer num2 = null;
        if (Intrinsics.areEqual(strLIZIZ, "_popup")) {
            String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(schema, "popup_type_opt");
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(queryParameterSafely, "flow") && IConditionCallKt.enableAnnieXFlowPopup()) {
                z2 = true;
            } else {
                z2 = false;
            }
            triple = new Triple(bool, queryParameterSafely, Boolean.valueOf(z2));
        } else {
            String queryParameterSafely2 = SchemaUtilsKt.getQueryParameterSafely(schema, "page_type_opt");
            if (queryParameterSafely2 == null) {
                if (!IConditionCallKt.directToFlowOfFragment()) {
                    str = null;
                }
            } else {
                str = queryParameterSafely2;
            }
            c1490230om2.LIZ = str;
            Boolean bool2 = Boolean.FALSE;
            if (!C1534810pvw.LIZ(c1490230om2, schema, IConditionCallKt.enableAnnieXFlowPage(), C1534810pvw.LIZLLL, C1534810pvw.LIZJ, "flow") && !C1534810pvw.LIZ(c1490230om2, schema, IConditionCallKt.enableAnnieXLitePage(), C1534810pvw.LIZIZ, C1534810pvw.LIZ, "lite_page")) {
                z = false;
            } else {
                z = true;
            }
            triple = new Triple(bool2, str, Boolean.valueOf(z));
        }
        boolean zBooleanValue = ((Boolean) triple.getFirst()).booleanValue();
        triple.getSecond();
        if (((Boolean) triple.getThird()).booleanValue()) {
            String queryParameterSafely3 = SchemaUtilsKt.getQueryParameterSafely(schema, "__bullet_trident_call_id");
            if (queryParameterSafely3 == null) {
                queryParameterSafely3 = "";
            }
            String orCreateAnnieXSessionID = IServiceContextKt.getOrCreateAnnieXSessionID(schema, routerOpenConfig.getBundle());
            MonitorManager monitorManager = MonitorManager.LIZ;
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            monitorManager.getClass();
            MonitorManager.LJ(lValueOf, orCreateAnnieXSessionID);
            SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
            String value = SLMonitorCompat.ViewType.Page.getValue();
            sLMonitorCompat.getClass();
            SLMonitorCompat.LJIIIZ(schema, orCreateAnnieXSessionID, value);
            INSTANCE.getClass();
            ILitePageService iLitePageService = (ILitePageService) LJI(ILitePageService.class, queryParameter);
            if (iLitePageService != null) {
                UIShowConfig uIShowConfig = new UIShowConfig();
                uIShowConfig.setSessionId(orCreateAnnieXSessionID);
                Bundle bundle = routerOpenConfig.getBundle();
                bundle.putString("__x_session_id", orCreateAnnieXSessionID);
                bundle.putString("__x_inner_schema", schema.toString());
                if (zBooleanValue) {
                    bundle.putString("popup_type_opt", c1490230om2.LIZ);
                } else {
                    bundle.putString("page_type_opt", c1490230om2.LIZ);
                }
                uIShowConfig.setBundle(bundle);
                uIShowConfig.setAnimationBundle(routerOpenConfig.getAnimationBundle());
                uIShowConfig.setLifecycleListener(routerOpenConfig.getUiLifecycleListener());
                uIShowConfig.setCallId(queryParameterSafely3);
                uIShowConfig.setInterceptors(routerOpenConfig.getInterceptors());
                Object obj = routerOpenConfig.getBundle().get("bdx_act_request_code");
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = null;
                }
                uIShowConfig.setRequestCode(num);
                boolValueOf = Boolean.valueOf(iLitePageService.LJIILL(context, schema, uIShowConfig, queryParameter));
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return boolValueOf.booleanValue();
            }
        }
        if (Intrinsics.areEqual(queryParameter, "liveSaaS")) {
            INSTANCE.getClass();
            LJI(IAnnieXBizPropsProvider.class, queryParameter);
        }
        if (Intrinsics.areEqual(strLIZIZ, "_page")) {
            c1534890pw4 = new C1534890pw4();
            c1534890pw4.onRegister(queryParameter);
        } else if (Intrinsics.areEqual(strLIZIZ, "_popup")) {
            c1534890pw4 = new AnnieXPopUpService();
            c1534890pw4.onRegister(queryParameter);
        } else {
            c1534890pw4 = new C1534890pw4();
            c1534890pw4.onRegister(queryParameter);
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("XRouter", "get annieX ui service", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("uiType", strLIZIZ)), null);
        UIShowConfig uIShowConfig2 = new UIShowConfig();
        uIShowConfig2.setAnimationBundle(routerOpenConfig.getAnimationBundle());
        Object obj2 = routerOpenConfig.getBundle().get("bdx_act_request_code");
        if (obj2 instanceof Integer) {
            num2 = (Integer) obj2;
        }
        uIShowConfig2.setRequestCode(num2);
        boolean zShow = c1534890pw4.show(context, schema, uIShowConfig2);
        hybridLogger.i("XRouter", "AnnieXUIService show result", MapsKt__MapsKt.mapOf(TuplesKt.to("result", Boolean.valueOf(zShow)), TuplesKt.to("scheme", schema.toString())), null);
        return zShow;
    }

    public static String LIZIZ(Application application, String bid, Uri realUri, C1534920pw7 c1534920pw7) {
        TemplateData templateData;
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(realUri, "schema");
        String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(realUri, "__x_session_id");
        if (queryParameterSafely == null) {
            queryParameterSafely = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(queryParameterSafely, "randomUUID().toString()");
        }
        Uri uriBuild = realUri.buildUpon().appendQueryParameter("__x_session_id", queryParameterSafely).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "schema.buildUpon().appen…ON_ID, sessionId).build()");
        String str = C1534960pwB.LIZ("default_bid", uriBuild, queryParameterSafely, c1534920pw7).LIZ.getQueryItems().get("url");
        if (str != null && str.length() != 0) {
            realUri = Uri.parse(str);
        }
        Intrinsics.checkNotNullExpressionValue(realUri, "realUri");
        int i = C1170010gRY.LIZ[C1534960pwB.LIZIZ(realUri).ordinal()];
        if (i != 1) {
            if (i == 2) {
                INSTANCE.ensureLynxInitialized(application);
                AnnieXServiceCenter.LIZ.getClass();
                IAnnieXLynxProcess iAnnieXLynxProcess = (IAnnieXLynxProcess) AnnieXServiceCenter.LIZLLL(IAnnieXLynxProcess.class, bid);
                if (iAnnieXLynxProcess != null) {
                    if (c1534920pw7 != null) {
                        templateData = c1534920pw7.LIZJ;
                    } else {
                        templateData = null;
                    }
                    iAnnieXLynxProcess.LJJII(realUri, templateData, bid, queryParameterSafely);
                }
            }
            return queryParameterSafely;
        }
        C1527960pkt.LIZ(realUri, bid, queryParameterSafely);
        return queryParameterSafely;
    }
}
