package com.bytedance.android.ec.core.vmsdk;

import X.AbstractC1520060pY9;
import X.C0CU1;
import X.C0CU2;
import X.C0D7T;
import X.C1517060pTJ;
import X.C1517530pU4;
import X.C1517540pU5;
import X.C1520300pYX;
import X.C1533670pu6;
import X.C1533730puC;
import X.InterfaceC1426230n6o;
import Y.AObjectS198S0200000_31;
import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IECActivityResultListener;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.adapter.api.browser.IExternalJsBridgeMethodInjectorAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.gecko.ECForestLoader;
import com.bytedance.android.ec.core.hybrid.ECBridgeProvider;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.vmsdk.JsWorkerWrapper;
import com.bytedance.android.ec.core.vmsdk.VmSdkConfig;
import com.bytedance.android.ec.core.vmsdk.VmSdkService;
import com.bytedance.android.ec.core.vmsdk.exception.InitJsContextException;
import com.bytedance.android.ec.core.vmsdk.exception.InitJsException;
import com.bytedance.android.ec.core.vmsdk.module.WorkerBridgeModule;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Policy;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.IECSdkInfoService;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.IDataConverter;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XBridgeRegister;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.event.bridge.XPublishEventMethod;
import com.bytedance.ies.xbridge.event.bridge.XSubscribeEventMethod;
import com.bytedance.ies.xbridge.event.bridge.XUnsubscribeEventMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.VmSdk;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.worker.JsWorker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class VmSdkService implements IVmSdkService {
    public static final VmSdkService LJ = new VmSdkService();
    public String LIZJ;
    public final Map<String, WeakHashMap<Context, JsWorkerWrapper>> LIZ = new HashMap();
    public final WeakHashMap<Context, Pair<JsBridge2, C1517530pU4>> LIZIZ = new WeakHashMap<>();
    public final Map<String, Long> LIZLLL = new HashMap();

    public static VmSdkService getInstance() {
        return LJ;
    }

    public final void LJI(String str) {
        ((HashMap) this.LIZLLL).put(str, Long.valueOf(SystemClock.elapsedRealtime()));
    }

    public final Long LIZIZ(String str) {
        Long l = (Long) ((HashMap) this.LIZLLL).remove(str);
        if (l == null) {
            l = 0L;
        }
        return Long.valueOf(SystemClock.elapsedRealtime() - l.longValue());
    }

    @Override // com.bytedance.android.ec.core.vmsdk.IVmSdkService
    public void destroyWorker(Context context) {
        Iterator it = ((HashMap) this.LIZ).values().iterator();
        while (it.hasNext()) {
            JsWorkerWrapper jsWorkerWrapper = (JsWorkerWrapper) ((Map) it.next()).remove(context);
            if (jsWorkerWrapper != null) {
                jsWorkerWrapper.LIZ.terminate();
            }
        }
        Pair<JsBridge2, C1517530pU4> pairRemove = this.LIZIZ.remove(context);
        if (pairRemove != null) {
            ((JsBridge2) pairRemove.first).release();
        }
    }

    @Override // com.bytedance.android.ec.core.vmsdk.IVmSdkService
    public final void LIZ(String str) {
        WeakHashMap weakHashMap = (WeakHashMap) ((HashMap) this.LIZ).remove(str);
        HashSet hashSet = new HashSet();
        if (weakHashMap != null) {
            for (Map.Entry entry : weakHashMap.entrySet()) {
                if (entry != null) {
                    hashSet.add(entry.getKey());
                    ((JsWorkerWrapper) entry.getValue()).LIZ.terminate();
                }
            }
        }
        for (WeakHashMap weakHashMap2 : ((HashMap) this.LIZ).values()) {
            if (weakHashMap2 != null) {
                Iterator it = weakHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    hashSet.remove(it.next());
                }
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            Pair<JsBridge2, C1517530pU4> pairRemove = this.LIZIZ.remove(it2.next());
            if (pairRemove != null) {
                ((JsBridge2) pairRemove.first).release();
            }
        }
    }

    public final void LJFF(Context context, String str) {
        JsWorkerWrapper jsWorkerWrapper;
        WeakHashMap weakHashMap = (WeakHashMap) ((HashMap) this.LIZ).get(str);
        if (weakHashMap != null && (jsWorkerWrapper = (JsWorkerWrapper) weakHashMap.get(context)) != null && jsWorkerWrapper.LIZ.isRunning() && jsWorkerWrapper.LJ.compareAndSet(false, true)) {
            jsWorkerWrapper.LJI = true;
            if (jsWorkerWrapper.LJFF && jsWorkerWrapper.LJI && jsWorkerWrapper.LIZ.isRunning()) {
                jsWorkerWrapper.LIZJ();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0pu6] */
    @Override // com.bytedance.android.ec.core.vmsdk.IVmSdkService
    public JsWorkerWrapper getJsWorker(Context context, final VmSdkConfig vmSdkConfig) {
        JsWorkerWrapper jsWorkerWrapper;
        C1517530pU4 c1517530pU4;
        final String str = vmSdkConfig.LIZ;
        final String str2 = vmSdkConfig.LIZIZ;
        if (str.isEmpty() || str2.isEmpty()) {
            return null;
        }
        if (!JsWorker.isIsInitialised()) {
            LJI("init");
            if (!JsWorker.initialize() && !JsWorker.initializeWithPlugin2(VmSdk.getVmSdkPluginName())) {
                return null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsoluteFile());
            sb.append("/shopping/vmsdk");
            sb.append("/");
            this.LIZJ = StringBuilderCache.release(sb);
            LIZIZ("init").longValue();
        }
        synchronized (this) {
            WeakHashMap weakHashMap = (WeakHashMap) ((HashMap) this.LIZ).get(str2);
            if (weakHashMap == null) {
                weakHashMap = new WeakHashMap();
                ((HashMap) this.LIZ).put(str2, weakHashMap);
            }
            jsWorkerWrapper = (JsWorkerWrapper) weakHashMap.get(context);
            if (jsWorkerWrapper == null || !jsWorkerWrapper.LIZ.isRunning()) {
                LJI("jsWorker");
                JSModuleManager jSModuleManager = new JSModuleManager(context);
                jsWorkerWrapper = new JsWorkerWrapper(new JsWorker(jSModuleManager, JsWorker.EngineType.QUICKJS, this.LIZJ, false, vmSdkConfig.LJIIIIZZ), str2);
                weakHashMap.put(context, jsWorkerWrapper);
                Pair<JsBridge2, C1517530pU4> pairLIZLLL = LIZLLL(context, str2, vmSdkConfig);
                if (pairLIZLLL != null) {
                    c1517530pU4 = (C1517530pU4) pairLIZLLL.second;
                    c1517530pU4.getClass();
                    c1517530pU4.LJIILLIIL.add(jsWorkerWrapper);
                } else {
                    c1517530pU4 = null;
                }
                Function3<JSModuleManager, C1517530pU4, String, Unit> function3 = vmSdkConfig.LJFF;
                if (function3 == null) {
                    jSModuleManager.registerModule("bridge", WorkerBridgeModule.class, new C1517060pTJ(c1517530pU4, str2));
                } else {
                    function3.invoke(jSModuleManager, c1517530pU4, str2);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init");
                sb2.append(str2);
                LJI(StringBuilderCache.release(sb2));
                LJ(jsWorkerWrapper, new C0CU2() { // from class: X.0pu6
                    /* JADX WARN: Type inference failed for: r0v4, types: [X.0pu7] */
                    @Override // X.C0CU2
                    public final void LIZ(final JsWorkerWrapper jsWorkerWrapper2, String str3) throws JSONException {
                        final VmSdkService vmSdkService = this.LIZ;
                        final String str4 = str2;
                        final String str5 = str;
                        final VmSdkConfig vmSdkConfig2 = vmSdkConfig;
                        vmSdkService.getClass();
                        C1533730puC c1533730puC = C1533730puC.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("init");
                        sb3.append(str4);
                        long jLongValue = vmSdkService.LIZIZ(StringBuilderCache.release(sb3)).longValue();
                        c1533730puC.getClass();
                        C1533730puC.LIZIZ(jLongValue, "gecko", "init", str3);
                        vmSdkService.LJI(str4);
                        final ?? r0 = new C0CU2() { // from class: X.0pu7
                            @Override // X.C0CU2
                            public final void LIZ(JsWorkerWrapper jsWorkerWrapper3, String str6) throws JSONException {
                                VmSdkService vmSdkService2 = vmSdkService;
                                String str7 = str4;
                                vmSdkService2.getClass();
                                C1533730puC c1533730puC2 = C1533730puC.LIZ;
                                long jLongValue2 = vmSdkService2.LIZIZ(str7).longValue();
                                c1533730puC2.getClass();
                                C1533730puC.LIZIZ(jLongValue2, "gecko", str7, str6);
                                if (jsWorkerWrapper3.LIZLLL.compareAndSet(false, true)) {
                                    jsWorkerWrapper3.LJFF = true;
                                    if (jsWorkerWrapper3.LJFF && jsWorkerWrapper3.LJI && jsWorkerWrapper3.LIZ.isRunning()) {
                                        jsWorkerWrapper3.LIZJ();
                                    }
                                }
                            }
                        };
                        ECForestLoader.INSTANCE.fetchAsync(str5, new AObjectS198S0200000_31(new C0CU1() { // from class: X.0pu5
                            @Override // X.C0CU1
                            public final void LIZ(long j, String str6, String str7, String str8, String str9, boolean z) throws JSONException {
                                VmSdkConfig vmSdkConfig3 = vmSdkConfig2;
                                JsWorkerWrapper jsWorkerWrapper3 = jsWorkerWrapper2;
                                C0CU2 c0cu2 = r0;
                                String str10 = str5;
                                if (str6 != null) {
                                    InterfaceC1533710puA interfaceC1533710puA = vmSdkConfig3.LJII;
                                    if (interfaceC1533710puA != null) {
                                        interfaceC1533710puA.LIZ(jsWorkerWrapper3, str6);
                                    } else {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("app.jsOffline = ");
                                        sb4.append(z);
                                        jsWorkerWrapper3.LIZ(StringBuilderCache.release(sb4));
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("app.jsSourceFrom = \"");
                                        sb5.append(str9);
                                        sb5.append("\"");
                                        jsWorkerWrapper3.LIZ(StringBuilderCache.release(sb5));
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("app.jsVersion = ");
                                        sb6.append(j);
                                        jsWorkerWrapper3.LIZ(StringBuilderCache.release(sb6));
                                        jsWorkerWrapper3.LIZ("__MonitorJsLoadTime__ = new Date().getTime();");
                                        String name = jsWorkerWrapper3.LIZIZ;
                                        Intrinsics.checkNotNullParameter(name, "name");
                                        jsWorkerWrapper3.LIZ.evaluateJavaScript(str6, name);
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("app.sendLogV3('livesdk_check_param_time', {duration: (new Date().getTime()) - __MonitorJsLoadTime__, scene: '");
                                        sb7.append(jsWorkerWrapper3.LIZIZ);
                                        sb7.append("', action: 0})");
                                        jsWorkerWrapper3.LIZ(StringBuilderCache.release(sb7));
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("app.log(\"VmSdkService: jsWorker: name: ");
                                        sb8.append(jsWorkerWrapper3.LIZIZ);
                                        sb8.append(" business.js execute finish\");");
                                        jsWorkerWrapper3.LIZ(StringBuilderCache.release(sb8));
                                    }
                                    if (c0cu2 != null) {
                                        c0cu2.LIZ(jsWorkerWrapper3, str7);
                                        return;
                                    }
                                    return;
                                }
                                C1533730puC c1533730puC2 = C1533730puC.LIZ;
                                String str11 = jsWorkerWrapper3.LIZIZ;
                                c1533730puC2.getClass();
                                C1533730puC.LIZ(null, str10, null, str11, str8);
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("scriptPath", str10);
                                    jSONObject.put("name", jsWorkerWrapper3.LIZIZ);
                                    jSONObject.put("errorInfo", str8);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.vms.vms1", "lam13serscr13", "java/lang/Exception", ProfileManager.VERSION);
                                    ECExceptionMonitor.ensureNotReachHere(e);
                                }
                                if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                                    ECLocalError.INSTANCE.d("VmSdkService", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null, new InitJsException(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                                } else {
                                    ECExceptionMonitor.ensureNotReachHere(new InitJsException(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                                }
                                jsWorkerWrapper3.LIZ.terminate();
                            }
                        }, vmSdkService, 0));
                    }
                }, vmSdkConfig);
                C1533730puC c1533730puC = C1533730puC.LIZ;
                long jLongValue = LIZIZ("jsWorker").longValue();
                c1533730puC.getClass();
                C1533730puC.LIZIZ(jLongValue, "jsWorker", null, null);
            }
        }
        return jsWorkerWrapper;
    }

    public final Pair<JsBridge2, C1517530pU4> LIZLLL(final Context context, final String str, final VmSdkConfig vmSdkConfig) throws JSONException {
        Pair<JsBridge2, C1517530pU4> pair = null;
        if (vmSdkConfig.LIZJ || vmSdkConfig.LIZLLL) {
            Pair<JsBridge2, C1517530pU4> pair2 = this.LIZIZ.get(context);
            if (pair2 == null) {
                LJI("newJsb");
                C1517530pU4 c1517530pU4 = new C1517530pU4(context, new C1517540pU5());
                AbstractC1520060pY9 abstractC1520060pY9 = new AbstractC1520060pY9() { // from class: X.0pa7
                    @Override // X.AbstractC1520060pY9
                    public final View LIZIZ() {
                        return null;
                    }
                };
                C1520300pYX c1520300pYX = JsBridge2.LJI;
                Environment environment = new Environment(abstractC1520060pY9);
                environment.LIZJ = c1517530pU4;
                environment.LJFF = context;
                environment.setShouldFlattenData(true);
                environment.disableAllPermissionCheck();
                environment.setDataConverter(new IDataConverter() { // from class: X.02FT
                    @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
                    public final <T> String toRawData(T t2) {
                        return GsonUtil.toJson(t2);
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
                    public final <T> T fromRawData(String str2, Type type) {
                        return (T) GsonProtectorUtils.fromJson(GsonUtil.LIZ(), str2, type);
                    }
                });
                final JsBridge2 jsBridge2Build = environment.build();
                Pair<JsBridge2, C1517530pU4> pair3 = new Pair<>(jsBridge2Build, c1517530pU4);
                this.LIZIZ.put(context, pair3);
                ShoppingAsyncTask.INSTANCE.run(new Task() { // from class: X.0Dcv
                    public CallbackRunnable _d_p;

                    @Override // com.bytedance.android.ec.opt.asynctask.Task
                    public final IReady policy() {
                        return Policy.Companion.get().nonTimeliness().mustBeExecuted().heavy();
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            this.e.LIZJ(context, jsBridge2Build, str, vmSdkConfig);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.e.co.vms.VmSdkService$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e);
                        }
                    }
                });
                long jLongValue = LIZIZ("newJsb").longValue();
                C1533730puC.LIZ.getClass();
                C1533730puC.LIZIZ(jLongValue, "newJsb", null, null);
                return pair3;
            }
            pair = pair2;
        }
        LJFF(context, str);
        return pair;
    }

    public final void LJ(final JsWorkerWrapper jsWorkerWrapper, final C1533670pu6 c1533670pu6, final VmSdkConfig vmSdkConfig) throws JSONException {
        final String str = vmSdkConfig.LJ;
        if (str != null) {
            ECForestLoader.INSTANCE.fetchAsync(str, new AObjectS198S0200000_31(new C0CU1() { // from class: X.0pu4
                @Override // X.C0CU1
                public final void LIZ(long j, String str2, String str3, String str4, String str5, boolean z) throws JSONException {
                    int versionCode;
                    VmSdkConfig vmSdkConfig2 = vmSdkConfig;
                    JsWorkerWrapper jsWorkerWrapper2 = jsWorkerWrapper;
                    C0CU2 c0cu2 = c1533670pu6;
                    String str6 = str;
                    if (str2 != null) {
                        InterfaceC1533710puA interfaceC1533710puA = vmSdkConfig2.LJI;
                        if (interfaceC1533710puA != null) {
                            interfaceC1533710puA.LIZ(jsWorkerWrapper2, str2);
                        } else {
                            jsWorkerWrapper2.getClass();
                            jsWorkerWrapper2.LIZ.evaluateJavaScript(str2, "_init");
                            IECSdkInfoService iECSdkInfoService = (IECSdkInfoService) ECSdk.INSTANCE.getService(IECSdkInfoService.class);
                            if (iECSdkInfoService != null) {
                                versionCode = iECSdkInfoService.getVersionCode();
                            } else {
                                versionCode = 0;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("app.version = ");
                            sb.append(versionCode);
                            jsWorkerWrapper2.LIZ(StringBuilderCache.release(sb));
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("app.initJsOffline = ");
                            sb2.append(z);
                            jsWorkerWrapper2.LIZ(StringBuilderCache.release(sb2));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("app.initJsSourceFrom = \"");
                            sb3.append(str5);
                            sb3.append("\"");
                            jsWorkerWrapper2.LIZ(StringBuilderCache.release(sb3));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("app.initJsVersion = ");
                            sb4.append(j);
                            jsWorkerWrapper2.LIZ(StringBuilderCache.release(sb4));
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("app.log(\"VmSdkService: jsWorker: name: ");
                            sb5.append(jsWorkerWrapper2.LIZIZ);
                            sb5.append(" init.js execute finish\");");
                            jsWorkerWrapper2.LIZ(StringBuilderCache.release(sb5));
                        }
                        if (c0cu2 != null) {
                            c0cu2.LIZ(jsWorkerWrapper2, str3);
                            return;
                        }
                        return;
                    }
                    C1533730puC c1533730puC = C1533730puC.LIZ;
                    String str7 = jsWorkerWrapper2.LIZIZ;
                    c1533730puC.getClass();
                    C1533730puC.LIZ(str6, null, null, str7, str4);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("initPath", str6);
                        jSONObject.put("name", jsWorkerWrapper2.LIZIZ);
                        jSONObject.put("errorInfo", str4);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.e.co.vms.vms1", "lam13inscr14", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                    if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                        ECLocalError.INSTANCE.d("VmSdkService", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null, new InitJsContextException(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                    } else {
                        ECExceptionMonitor.ensureNotReachHere(new InitJsContextException(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                    }
                    jsWorkerWrapper2.LIZ.terminate();
                }
            }, this, 0));
            return;
        }
        C1533730puC c1533730puC = C1533730puC.LIZ;
        String str2 = jsWorkerWrapper.LIZIZ;
        c1533730puC.getClass();
        C1533730puC.LIZ(null, null, null, str2, null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", jsWorkerWrapper.LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.vms.vms1", "loinscr2", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            ECLocalError.INSTANCE.d("VmSdkService", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null, new InitJsContextException(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        } else {
            ECExceptionMonitor.ensureNotReachHere(new InitJsContextException(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        }
        jsWorkerWrapper.LIZ.terminate();
    }

    public final void LIZJ(Context context, final JsBridge2 jsBridge2, String str, VmSdkConfig vmSdkConfig) throws JSONException {
        IExternalHybridServiceAdapter iExternaHybridService;
        BaseStatefulMethod.Provider provider;
        if (jsBridge2 != null && jsBridge2.LJFF) {
            return;
        }
        LJI("initJsBridge");
        if (vmSdkConfig.LIZLLL) {
            ArrayList arrayList = new ArrayList();
            final XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
            xContextProviderFactory.registerWeakHolder(Context.class, context);
            xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0pu9
                @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
                public final String getNameSpace() {
                    return "DEFAULT";
                }
            });
            xContextProviderFactory.registerHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0n7o
                @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
                public final void sendJsEvent(String str2, XReadableMap xReadableMap) {
                    JSONObject jSONObject;
                    JsBridge2 jsBridge22 = jsBridge2;
                    if (xReadableMap == null || (jSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap)) == null) {
                        jSONObject = new JSONObject();
                    }
                    jsBridge22.LJI(str2, jSONObject);
                }
            });
            xContextProviderFactory.registerHolder(IContainerIDProvider.class, new IContainerIDProvider() { // from class: X.0puB
                @Override // com.bytedance.ies.xbridge.api.IContainerIDProvider
                public final String provideContainerID() {
                    return "ecom_vmsdk";
                }
            });
            arrayList.add(XPublishEventMethod.class);
            arrayList.add(XSubscribeEventMethod.class);
            arrayList.add(XUnsubscribeEventMethod.class);
            Map<String, Class<? extends XBridgeMethod>> standardMethodList = XBridge.INSTANCE.getStandardMethodList(XBridgePlatformType.LYNX, "DEFAULT");
            if (standardMethodList != null) {
                arrayList.addAll(standardMethodList.values());
            }
            XBridgeRegister xBridgeRegister = new XBridgeRegister();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    final XBridgeMethod xBridgeMethod = (XBridgeMethod) ((Class) it.next()).newInstance();
                    xBridgeRegister.LIZJ(new InterfaceC1426230n6o() { // from class: X.0pCR
                        @Override // X.InterfaceC1426230n6o
                        public final XBridgeMethod provideMethod() {
                            XBridgeMethod xBridgeMethod2 = xBridgeMethod;
                            xBridgeMethod2.setProviderFactory(xContextProviderFactory);
                            return xBridgeMethod2;
                        }
                    }, xBridgeMethod.getName());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.vms.vms1", "inxbr", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
            for (Map.Entry<String, InterfaceC1426230n6o> entry : xBridgeRegister.LIZ().entrySet()) {
                final String key = entry.getKey();
                final InterfaceC1426230n6o value = entry.getValue();
                if (value != null) {
                    jsBridge2.LJ(key, new BaseStatefulMethod.Provider() { // from class: X.0n85
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            VmSdkService vmSdkService = this.a;
                            final InterfaceC1426230n6o interfaceC1426230n6o = value;
                            final String str2 = key;
                            vmSdkService.getClass();
                            return new BaseStatefulMethod<JSONObject, JSONObject>() { // from class: X.0n84
                                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                public final void onTerminate() {
                                    interfaceC1426230n6o.provideMethod().release();
                                }

                                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                public final void invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
                                    XContextProviderFactory contextProviderFactory;
                                    JSONObject jSONObject2 = jSONObject;
                                    if ((interfaceC1426230n6o.provideMethod() instanceof XCoreBridgeMethod) && (contextProviderFactory = ((XCoreBridgeMethod) interfaceC1426230n6o.provideMethod()).getContextProviderFactory()) != null) {
                                        contextProviderFactory.registerWeakHolder(CallContext.class, callContext);
                                    }
                                    jSONObject2.put("func", str2);
                                    interfaceC1426230n6o.provideMethod().handle(new ReadableMapImpl(jSONObject2), new XBridgeMethod.Callback() { // from class: X.01kR
                                        @Override // com.bytedance.ies.xbridge.XBridgeMethod.Callback
                                        public final void invoke(Map map) {
                                            C1427010n84 c1427010n84 = this.LIZ;
                                            c1427010n84.getClass();
                                            Object obj = map.get("data");
                                            try {
                                                if (obj instanceof Map) {
                                                    c1427010n84.finishWithResult(new JSONObject((Map) obj));
                                                } else {
                                                    c1427010n84.finishWithResult(new JSONObject(map));
                                                }
                                            } catch (Exception e2) {
                                                CatcherTrace.reportThrowable(e2, "c.b.a.e.co.vms.VmSdkService$4", "lam112", "java/lang/Exception", ProfileManager.VERSION);
                                                ECExceptionMonitor.ensureNotReachHere(e2);
                                            }
                                        }
                                    }, XBridgePlatformType.LYNX);
                                }
                            };
                        }
                    });
                }
            }
        }
        if (vmSdkConfig.LIZJ && (iExternaHybridService = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getIExternaHybridService()) != null) {
            final IExternalJsBridgeMethodInjectorAdapter externalJsBridgeMethodInjectorAdapter = iExternaHybridService.getExternalJsBridgeMethodInjectorAdapter();
            ECBridgeProvider.LIZIZ.getClass();
            Iterator it2 = ((ArrayList) C0D7T.LIZ().createLiveBridges()).iterator();
            while (it2.hasNext()) {
                final IECBridgeMethod iECBridgeMethod = (IECBridgeMethod) it2.next();
                if (iECBridgeMethod instanceof IECActivityResultListener) {
                    provider = new BaseStatefulMethod.Provider() { // from class: X.0E3p
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return externalJsBridgeMethodInjectorAdapter.liveBridgeMethodNeedActivityResultAdapter(iECBridgeMethod);
                        }
                    };
                } else {
                    provider = new BaseStatefulMethod.Provider() { // from class: X.0Nfn
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return externalJsBridgeMethodInjectorAdapter.liveBridgeMethodAdapter(iECBridgeMethod);
                        }
                    };
                }
                jsBridge2.LJ(iECBridgeMethod.getName(), provider);
            }
        }
        long jLongValue = LIZIZ("initJsBridge").longValue();
        C1533730puC.LIZ.getClass();
        C1533730puC.LIZIZ(jLongValue, "jsb", null, null);
        LJFF(context, str);
    }
}
