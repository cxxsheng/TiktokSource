package com.bytedance.android.anniex.worker;

import X.C1510300pIP;
import X.C1522000pbH;
import X.C534130KqO;
import android.app.Application;
import android.content.Context;
import com.bytedance.android.anniex.worker.JSWorkerBDXBridge;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.worker.IWorkerCallback;
import com.bytedance.vmsdk.worker.InitParams;
import com.bytedance.vmsdk.worker.JsWorker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXJSWorkerManager$createWorkerTask$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AnnieXJSWorkerManager a;
    public final /* synthetic */ Application b;

    public AnnieXJSWorkerManager$createWorkerTask$1(AnnieXJSWorkerManager annieXJSWorkerManager, Application application) {
        this.a = annieXJSWorkerManager;
        this.b = application;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ISettingService iSettingService;
        BulletSettings bulletSettingsProvideBulletSettings;
        if (!AnnieXJSWorkerManager.LIZIZ && (iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class)) != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            final AnnieXJSWorkerManager annieXJSWorkerManager = this.a;
            final Application application = this.b;
            final String resUrl = bulletSettingsProvideBulletSettings.getResUrl();
            if (resUrl != null) {
                RequestParams requestParams = new RequestParams(null, 1, null);
                requestParams.setOnlyLocal(bulletSettingsProvideBulletSettings.isOnlyLocal());
                requestParams.LJIILLIIL = NetWorker.TTNet;
                Function5<Boolean, String, String, String, String, Unit> function5 = new Function5<Boolean, String, String, String, String, Unit>() { // from class: com.bytedance.android.anniex.worker.AnnieXJSWorkerManager$createWorkerTask$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(5);
                    }

                    @Override // kotlin.jvm.functions.Function5
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, String str2, String str3, String str4) throws JSONException {
                        String resUrl2;
                        BulletSettings bulletSettingsProvideBulletSettings2;
                        boolean zBooleanValue = bool.booleanValue();
                        String str5 = str;
                        String str6 = str2;
                        String str7 = str3;
                        String str8 = str4;
                        ServiceCenter.Companion companion = ServiceCenter.Companion;
                        IMonitorReportService iMonitorReportService = (IMonitorReportService) companion.instance().get(IMonitorReportService.class);
                        if (iMonitorReportService != null) {
                            ReportInfo reportInfo = new ReportInfo("anniex_worker_fetch_js", null, null, null, null, Boolean.FALSE, null, null);
                            String str9 = resUrl;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("res_url", str9);
                            jSONObject.put("is_success", zBooleanValue);
                            String str10 = "";
                            if (str6 == null) {
                                str6 = "";
                            }
                            jSONObject.put("msg", str6);
                            if (str7 == null) {
                                str7 = "";
                            }
                            jSONObject.put("version", str7);
                            if (str8 != null) {
                                str10 = str8;
                            }
                            jSONObject.put("md5", str10);
                            reportInfo.setCategory(jSONObject);
                            iMonitorReportService.report(reportInfo);
                        }
                        if (zBooleanValue && str5 != null) {
                            AnnieXJSWorkerManager annieXJSWorkerManager2 = annieXJSWorkerManager;
                            Application application2 = application;
                            annieXJSWorkerManager2.getClass();
                            final C1522000pbH c1522000pbH = new C1522000pbH(application2);
                            AnnieXJSWorkerManager.LIZJ = c1522000pbH;
                            JSModuleManager jSModuleManager = new JSModuleManager(c1522000pbH.LIZ);
                            InitParams.Builder builder = new InitParams.Builder();
                            builder.withEngineType(JsWorker.EngineType.QUICKJS);
                            builder.withJSModuleManager(jSModuleManager);
                            builder.withBizName("annieX");
                            JsWorker jsWorker = new JsWorker(builder.build());
                            jsWorker.setOnMessageCallback(new IWorkerCallback() { // from class: com.bytedance.android.anniex.worker.AnnieXJSWorker$startWorker$1$1
                                @Override // com.bytedance.vmsdk.worker.IWorkerCallback
                                public final void execute(String p0) {
                                    Intrinsics.checkNotNullParameter(p0, "p0");
                                    c1522000pbH.getClass();
                                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("handleMessage: ");
                                    sb.append(p0);
                                    hybridLogger.i("AnnieXJSWorker", StringBuilderCache.release(sb), null, null);
                                }
                            });
                            jsWorker.setOnErrorCallback(new IWorkerCallback() { // from class: com.bytedance.android.anniex.worker.AnnieXJSWorker$startWorker$1$2
                                @Override // com.bytedance.vmsdk.worker.IWorkerCallback
                                public final void execute(String p0) throws JSONException {
                                    Intrinsics.checkNotNullParameter(p0, "p0");
                                    c1522000pbH.getClass();
                                    IMonitorReportService iMonitorReportService2 = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
                                    if (iMonitorReportService2 != null) {
                                        ReportInfo reportInfo2 = new ReportInfo("anniex_worker_jsError", null, null, null, null, Boolean.FALSE, null, null);
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("msg", p0);
                                        reportInfo2.setCategory(jSONObject2);
                                        iMonitorReportService2.report(reportInfo2);
                                    }
                                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("handleError: ");
                                    sb.append(p0);
                                    hybridLogger.e("AnnieXJSWorker", StringBuilderCache.release(sb), null, null);
                                }
                            });
                            c1522000pbH.LIZIZ = jsWorker;
                            Context context = c1522000pbH.LIZ;
                            String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                            final JSWorkerBDXBridge jSWorkerBDXBridge = new JSWorkerBDXBridge(context, string);
                            jSWorkerBDXBridge.LIZJ();
                            IBridgeService iBridgeService = (IBridgeService) companion.instance().get("default_bid", IBridgeService.class);
                            if (iBridgeService != null) {
                                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                                c1522000pbH.LIZJ = contextProviderFactory;
                                contextProviderFactory.registerHolder(Context.class, jSWorkerBDXBridge.getContext());
                                ContextProviderFactory contextProviderFactory2 = c1522000pbH.LIZJ;
                                if (contextProviderFactory2 != null) {
                                    contextProviderFactory2.registerHolder(C534130KqO.class, new C534130KqO(0));
                                }
                                ContextProviderFactory contextProviderFactory3 = c1522000pbH.LIZJ;
                                if (contextProviderFactory3 != null) {
                                    contextProviderFactory3.registerHolder(IDLXBridgeMethod.JSEventDelegate.class, new IDLXBridgeMethod.JSEventDelegate() { // from class: X.0pIV
                                        @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod.JSEventDelegate
                                        public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
                                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                                            jSWorkerBDXBridge.sendJSEvent(eventName, map);
                                        }
                                    });
                                }
                                ContextProviderFactory contextProviderFactory4 = c1522000pbH.LIZJ;
                                if (contextProviderFactory4 != null) {
                                    contextProviderFactory4.registerHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0pIW
                                        @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
                                        public final void sendJsEvent(String eventName, XReadableMap xReadableMap) {
                                            Map<String, ? extends Object> map;
                                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                                            JSWorkerBDXBridge jSWorkerBDXBridge2 = jSWorkerBDXBridge;
                                            if (xReadableMap != null) {
                                                map = xReadableMap.toMap();
                                            } else {
                                                map = null;
                                            }
                                            jSWorkerBDXBridge2.sendJSEvent(eventName, map);
                                        }
                                    });
                                }
                                ContextProviderFactory contextProviderFactory5 = c1522000pbH.LIZJ;
                                if (contextProviderFactory5 == null) {
                                    contextProviderFactory5 = new ContextProviderFactory();
                                }
                                Iterator<T> it = iBridgeService.createMethodFinder(contextProviderFactory5).iterator();
                                while (it.hasNext()) {
                                    jSWorkerBDXBridge.addCustomMethodFinder((MethodFinder) it.next());
                                }
                            }
                            jSWorkerBDXBridge.LJIIL = c1522000pbH;
                            jSModuleManager.registerModule("bridge", AnnieXJSWorkerXBridgeModule.class, new C1510300pIP(jSWorkerBDXBridge));
                            ServiceCenter.Companion companion2 = ServiceCenter.Companion;
                            ISettingService iSettingService2 = (ISettingService) companion2.instance().get(ISettingService.class);
                            C1522000pbH c1522000pbH2 = null;
                            if (iSettingService2 != null && (bulletSettingsProvideBulletSettings2 = iSettingService2.provideBulletSettings()) != null) {
                                resUrl2 = bulletSettingsProvideBulletSettings2.getResUrl();
                            } else {
                                resUrl2 = null;
                            }
                            C1522000pbH c1522000pbH3 = AnnieXJSWorkerManager.LIZJ;
                            if (c1522000pbH3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("annieXJSWorker");
                            } else {
                                c1522000pbH2 = c1522000pbH3;
                            }
                            c1522000pbH2.getClass();
                            if (str5.length() == 0) {
                                HybridLogger.INSTANCE.e("AnnieXJSWorker", "js is empty", null, null);
                            } else {
                                JsWorker jsWorker2 = c1522000pbH2.LIZIZ;
                                if (jsWorker2 != null) {
                                    jsWorker2.evaluateJavaScript(str5);
                                }
                            }
                            IMonitorReportService iMonitorReportService2 = (IMonitorReportService) companion2.instance().get(IMonitorReportService.class);
                            if (iMonitorReportService2 != null) {
                                ReportInfo reportInfo2 = new ReportInfo("create_anniex_worker_success", null, null, null, null, Boolean.FALSE, null, null);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("res_url", resUrl2);
                                reportInfo2.setCategory(jSONObject2);
                                iMonitorReportService2.report(reportInfo2);
                            }
                            AnnieXJSWorkerManager.LIZIZ = true;
                        }
                        return Unit.INSTANCE;
                    }
                };
                annieXJSWorkerManager.getClass();
                if (IConditionCallKt.enableAnnieXFixDownloadWorkerJSByCDN()) {
                    ForestLoader.loadAsync$default(ForestLoader.INSTANCE, null, resUrl, "ttnet", Scene.OTHER, UUID.randomUUID().toString(), null, false, new ALambdaS915S0100000_31(requestParams, 33), new ALambdaS915S0100000_31(function5, (Function5<? super Boolean, ? super String, ? super String, ? super String, ? super String, Unit>) 34), 97, null);
                    return;
                }
                Forest forest = ForestLoader.INSTANCE.getDefault();
                if (forest == null) {
                    return;
                }
                forest.fetchResourceAsync(resUrl, requestParams, new ALambdaS915S0100000_31(function5, (Function5<? super Boolean, ? super String, ? super String, ? super String, ? super String, Unit>) 32));
            }
        }
    }
}
