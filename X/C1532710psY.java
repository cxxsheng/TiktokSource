package X;

import O.O;
import android.app.Application;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.Switches;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.lynx.init.ILynxCanvasConfig;
import com.bytedance.ies.bullet.lynx.init.ILynxImageConfig;
import com.bytedance.ies.bullet.lynx.init.LynxConfig;
import com.bytedance.ies.bullet.lynx.init.LynxDevtoolProcessor;
import com.bytedance.ies.bullet.lynx.init.LynxDevtoolWrapper;
import com.bytedance.ies.bullet.lynx.init.LynxKitBase;
import com.bytedance.ies.bullet.lynx.resource.DefaultTemplateProvider;
import com.bytedance.ies.bullet.lynx.resource.GlobalTemplateProvider;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.kit.nglynx.resource.DefaultLynxRequestProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.VmSdk;
import com.bytedance.vmsdk.service.IVmSdkHostService;
import com.bytedance.vmsdk.service.VmSdkServiceManager;
import com.coremedia.iso.boxes.PerformerBox;
import com.lynx.animax.util.LynxAnimaX;
import com.lynx.devtoolwrapper.LynxDevtoolGlobalHelper;
import com.lynx.tasm.ClassWarmer;
import com.lynx.tasm.INativeLibraryLoader;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.BehaviorBundle;
import com.lynx.tasm.eventreport.ILynxEventReportObserver;
import com.lynx.tasm.eventreport.LynxEventReporter;
import com.lynx.tasm.provider.AbsTemplateProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0psY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532710psY {
    public static final C1532710psY LIZ = new C1532710psY();
    public static boolean LIZIZ;

    public static boolean LIZIZ() {
        boolean zLIZJ;
        String str;
        String packageName = LynxKitBase.INSTANCE.getContext().getApplicationContext().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        if (StringsKt__StringsJVMKt.startsWith$default(packageName, "com.ss.android.ugc.aweme", false, 2, null)) {
            VmSdkServiceManager.getInstance().registerService(IVmSdkHostService.class, new IVmSdkHostService() { // from class: X.0j5x
                @Override // com.bytedance.vmsdk.service.IVmSdkHostService
                public final String getLynxPluginName() {
                    return "m.l.lynx.svs.impl";
                }

                @Override // com.bytedance.vmsdk.service.IVmSdkHostService
                public final String getV8PluginName() {
                    return "com.ss.android.ugc.aweme.v8";
                }

                @Override // com.bytedance.vmsdk.service.IVmSdkHostService
                public final String getVmSdkPluginName() {
                    return "com.ss.android.ugc.aweme.vmsdk_plugin";
                }

                @Override // com.bytedance.vmsdk.service.IVmSdkHostService
                public final boolean isPluginInstalled(String packageName2) {
                    Intrinsics.checkNotNullParameter(packageName2, "packageName");
                    return true;
                }

                @Override // com.bytedance.vmsdk.service.IVmSdkHostService
                public final boolean isVmSdkPluginSettingsEnable() {
                    return true;
                }

                @Override // com.bytedance.vmsdk.service.IVmSdkHostService
                public final boolean loadPlugin(String packageName2) {
                    Intrinsics.checkNotNullParameter(packageName2, "packageName");
                    return true;
                }

                @Override // com.bytedance.vmsdk.service.IVmSdkHostService
                public final boolean setAsHostClassLoader(String packageName2) {
                    Intrinsics.checkNotNullParameter(packageName2, "packageName");
                    return true;
                }

                @Override // com.bytedance.vmsdk.service.IVmSdkHostService
                public final boolean setAsPluginClassLoader(String packageName2) {
                    Intrinsics.checkNotNullParameter(packageName2, "packageName");
                    return true;
                }
            });
        }
        String v8PluginName = VmSdk.getV8PluginName();
        String vmSdkPluginName = VmSdk.getVmSdkPluginName();
        Intrinsics.checkNotNullExpressionValue(v8PluginName, "v8PluginName");
        boolean zLIZJ2 = LIZJ(v8PluginName, "v8_libfull.cr");
        Intrinsics.checkNotNullExpressionValue(vmSdkPluginName, "vmSdkPluginName");
        boolean zLIZJ3 = LIZJ(vmSdkPluginName, "napi_v8");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("lynx_v8_bridge");
            zLIZJ = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.ini.lyn58", "lov8brinhos", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.e("LynxKitEnv", O.C("vmsdk load liblynx_v8_bridge.so in host error:", th.getMessage()));
            zLIZJ = false;
        }
        if (zLIZJ) {
            str = " Success";
        } else {
            str = " Failed";
        }
        LLog.i("LynxKitEnv", "vmsdk load liblynx_v8_bridge.so".concat(str));
        if (!zLIZJ) {
            zLIZJ = LIZJ(vmSdkPluginName, "lynx_v8_bridge");
        }
        if (!zLIZJ2 || !zLIZJ3 || !zLIZJ) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(boolean z) {
        synchronized (C1532710psY.class) {
            if (!LIZIZ) {
                LIZ.getClass();
                LIZIZ = LIZIZ();
            }
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxKitEnv tryInitVmSdk: fromInit=");
        sb.append(z);
        sb.append(", isVmSdkReady=");
        sb.append(LIZIZ);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XLynxKit");
    }

    public static boolean LIZJ(String str, String str2) {
        String str3;
        boolean z = false;
        try {
            String pluginLibAbsPath = VmSdk.getPluginLibAbsPath(str, str2);
            if (pluginLibAbsPath != null && pluginLibAbsPath.length() != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(pluginLibAbsPath);
                z = true;
            } else {
                new StringBuilder();
                LLog.e("LynxKitEnv", O.C(str, " plugin's lib", str2, ".so not found"));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.ini.lyn58", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.e("LynxKitEnv", O.C("vmsdk loadLibrary: lib", str2, ".so, PluginName: ", str, " error:", th.getMessage()));
        }
        if (z) {
            str3 = " Success";
        } else {
            str3 = " Failed";
        }
        LLog.i("LynxKitEnv", O.C("vmsdk loadLibrary: lib", str2, ".so, PluginName: ", str, str3));
        return z;
    }

    public static void LIZ(final LynxConfig lynxConfig, IServiceToken token) {
        AbsTemplateProvider defaultTemplateProvider;
        Intrinsics.checkNotNullParameter(lynxConfig, "lynxConfig");
        Intrinsics.checkNotNullParameter(token, "token");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        LogLevel logLevel = LogLevel.I;
        bulletLogger.printLog("LynxKitEnv start init", logLevel, "XLynxKit");
        ClassWarmer.warmClass();
        lynxConfig.LIZ.getClass();
        C1525280pgZ c1525280pgZ = new INativeLibraryLoader() { // from class: X.0pgZ
            @Override // com.lynx.tasm.INativeLibraryLoader
            public final void loadLibrary(String str) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.ini.LynxKitEnv$init$_libraryLoader$1", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                    BulletLogger.INSTANCE.printReject(th, O.C("Lynx init failed, exception message = ", th.getMessage()), "XLynxKit");
                }
            }
        };
        ILynxImageConfig iLynxImageConfigImageInitConfig = lynxConfig.imageInitConfig();
        if (iLynxImageConfigImageInitConfig != null) {
            LynxEnv.inst().setBackgroundImageLoader(iLynxImageConfigImageInitConfig.getBackgroundImageLoader());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxKitEnv behaviors size == ");
        sb.append(((ArrayList) lynxConfig.LIZ.LIZLLL).size());
        bulletLogger.printLog(StringBuilderCache.release(sb), logLevel, "XLynxKit");
        BehaviorBundle behaviorBundle = new BehaviorBundle() { // from class: X.0pmL
            @Override // com.lynx.tasm.behavior.BehaviorBundle
            public final List<Behavior> create() {
                ArrayList arrayList = new ArrayList();
                LynxConfig lynxConfig2 = lynxConfig;
                List<Behavior> list = lynxConfig2.LIZ.LIZLLL;
                BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LynxKitEnv globalBehaviors size == ");
                ArrayList arrayList2 = (ArrayList) list;
                sb2.append(arrayList2.size());
                String strRelease = StringBuilderCache.release(sb2);
                LogLevel logLevel2 = LogLevel.I;
                bulletLogger2.printLog(strRelease, logLevel2, "XLynxKit");
                arrayList.addAll(arrayList2);
                ILynxImageConfig iLynxImageConfigImageInitConfig2 = lynxConfig2.imageInitConfig();
                if (iLynxImageConfigImageInitConfig2 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("LynxKitEnv imageBehaviors size == ");
                    sb3.append(iLynxImageConfigImageInitConfig2.getImageBehaviors().size());
                    bulletLogger2.printLog(StringBuilderCache.release(sb3), logLevel2, "XLynxKit");
                    arrayList.addAll(iLynxImageConfigImageInitConfig2.getImageBehaviors());
                }
                return arrayList;
            }
        };
        LynxEnv.inst().setResProvider(new DefaultLynxRequestProvider(token));
        LynxEnv.inst().setCheckPropsSetter(lynxConfig.LIZ.LIZIZ);
        if (IConditionCallKt.enableGlobalTemplateProvider()) {
            defaultTemplateProvider = new GlobalTemplateProvider();
        } else {
            defaultTemplateProvider = new DefaultTemplateProvider(token);
        }
        LynxEnv lynxEnvInst = LynxEnv.inst();
        LynxKitBase lynxKitBase = LynxKitBase.INSTANCE;
        Application context = lynxKitBase.getContext();
        lynxConfig.LIZ.getClass();
        lynxEnvInst.init(context, c1525280pgZ, defaultTemplateProvider, behaviorBundle, null);
        if (LynxEnv.inst().isNativeLibraryLoaded()) {
            LLog.initALog(C1532720psZ.LIZJ);
            LLog.addLoggingDelegate(new C1532720psZ(token));
            if (!IConditionCallKt.separateVMSdkLoad()) {
                LIZLLL(true);
            }
            ILynxCanvasConfig iLynxCanvasConfigCanvasInitConfig = lynxConfig.canvasInitConfig();
            if (iLynxCanvasConfigCanvasInitConfig != null) {
                iLynxCanvasConfigCanvasInitConfig.init(lynxKitBase.getContext(), c1525280pgZ);
            }
        }
        for (Map.Entry entry : ((LinkedHashMap) lynxConfig.LIZ.LJ).entrySet()) {
            LynxEnv.inst().registerModule((String) entry.getKey(), ((C1527340pjt) entry.getValue()).LIZ, ((C1527340pjt) entry.getValue()).LIZIZ);
        }
        Function1<? super LynxEnv, Unit> function1 = lynxConfig.LIZ.LJII;
        LynxEnv lynxEnvInst2 = LynxEnv.inst();
        Intrinsics.checkNotNullExpressionValue(lynxEnvInst2, "inst()");
        function1.invoke(lynxEnvInst2);
        LynxEventReporter.addObserver(new ILynxEventReportObserver() { // from class: X.1GXH
            public final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"jsb_module_name", "jsb_method_name", "jsb_name", "jsb_protocol_version", "jsb_bridgesdk", "jsb_status_code"});

            public static void LIZ(String str, String str2, Map map) {
                LynxViewDataManager lynxViewDataManager;
                CommonEvent commonEvent = new CommonEvent(str2);
                commonEvent.LIZIZ();
                if (str == null) {
                    commonEvent.onEventTerminated(HybridEvent.TerminateType.PARAM_EXCEPTION);
                    return;
                }
                commonEvent.LJIILL = new C1GVV("jsbPv", new JSONObject(map));
                boolean zNot = Switches.lynxJsb.not();
                commonEvent.LJIIIIZZ(zNot, HybridEvent.TerminateType.SWITCH_OFF);
                if (!zNot && (lynxViewDataManager = LynxViewDataManager.n.get(str)) != null) {
                    lynxViewDataManager.onEventPost(commonEvent);
                }
            }

            @Override // com.lynx.tasm.eventreport.ILynxEventReportObserver
            public void onReportEvent(String eventName, int i, Map<String, ? extends Object> props, Map<String, ? extends Object> map) {
                Object obj;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(props, "props");
                if (!Intrinsics.areEqual(eventName, "lynxsdk_jsb_timing")) {
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(props);
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    if (this.LIZ.contains(entry2.getKey())) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    } else {
                        linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                    }
                }
                String str = null;
                if (map != null) {
                    obj = map.get("bdx_monitor_session_id");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str = (String) obj;
                }
                LIZ(str, "jsbPv", linkedHashMap2);
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put("info", linkedHashMap2);
                linkedHashMap4.put(PerformerBox.TYPE, linkedHashMap3);
                LIZ(str, "jsbPerfV2", linkedHashMap4);
            }
        });
        LynxKitBase.INSTANCE.getClass();
        if (!LynxKitBase.LIZIZ) {
            LynxEnv.inst().enableRedBox(false);
            LynxEnv.inst().enableLynxDebug(false);
        } else {
            ArrayList arrayList = (ArrayList) lynxConfig.LIZ.LIZJ;
            if (arrayList.size() > 0) {
                LynxDevtoolWrapper.INSTANCE.getClass();
                if (LynxDevtoolWrapper.LIZ) {
                    LynxEnv.inst().enableLynxDebug(true);
                    if (!LynxKitBase.LIZJ) {
                        LynxEnv.inst().enableDevtool(true);
                    }
                    LynxDevtoolGlobalHelper.getInstance().registerCardListener(LynxDevtoolWrapper.LIZJ);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    LynxDevtoolWrapper.INSTANCE.addDevtoolProcessor((LynxDevtoolProcessor) it.next());
                }
            }
        }
        if (IConditionCallKt.enableLynxAnimax()) {
            Task.call(new Callable() { // from class: X.0psd
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    LynxAnimaX.inst().init();
                    return Unit.INSTANCE;
                }
            }, Task.BACKGROUND_EXECUTOR);
        }
    }
}
