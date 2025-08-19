package X;

import X.C2239081Cdb;
import X.C2239091Cdc;
import X.InterfaceC2239111Cde;
import android.content.Context;
import com.bytedance.android.ec.core.eztf.EZTFJsModule;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.vmsdk.IVmSdkService;
import com.bytedance.android.ec.core.vmsdk.JsWorkerWrapper;
import com.bytedance.android.ec.core.vmsdk.VmSdkConfig;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS488S0000000_31;
import kotlin.jvm.internal.ALambdaS132S0400000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.ALambdaS633S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Cdb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2239081Cdb {
    public static final C2239081Cdb LIZ = new C2239081Cdb();
    public static final Map<String, InterfaceC2239111Cde> LIZIZ = new LinkedHashMap();
    public static final Map<InterfaceC2239111Cde, JsWorkerWrapper> LIZJ = new LinkedHashMap();
    public static final HashSet<JSONObject> LIZLLL = new HashSet<>();

    public final synchronized void LIZIZ(JSONObject jSONObject, Function0<Unit> function0) {
        HashSet<JSONObject> hashSet = LIZLLL;
        if (!hashSet.contains(jSONObject)) {
            return;
        }
        hashSet.remove(jSONObject);
        function0.invoke();
    }

    public static boolean LIZ(final JSONObject params, final Function2 cb) {
        IECHostAppInfo iECHostAppInfo;
        Context applicationContext;
        IVmSdkService iVmSdkService;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(cb, "cb");
        if (!BusinessSample.LJIIJJI()) {
            return false;
        }
        final InterfaceC2239111Cde interfaceC2239111Cde = (InterfaceC2239111Cde) ((LinkedHashMap) LIZIZ).get("iesec_goods_detail");
        if (interfaceC2239111Cde != null) {
            final C2239091Cdc c2239091Cdc = new C2239091Cdc(System.currentTimeMillis(), interfaceC2239111Cde);
            if (interfaceC2239111Cde.settings().enableJs()) {
                LIZLLL.add(params);
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "EZTFManager_generateSchema");
                transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.android.ec.core.eztf.EZTFManager$generateSchema$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2239081Cdb c2239081Cdb = C2239081Cdb.LIZ;
                        JSONObject jSONObject = params;
                        c2239081Cdb.LIZIZ(jSONObject, new ALambdaS132S0400000_12(interfaceC2239111Cde, (InterfaceC2239111Cde) jSONObject, (JSONObject) cb, (Function2<? super String, ? super Boolean, Unit>) c2239091Cdc, (C2239091Cdc) 0));
                    }
                }, 1000L);
                C2239081Cdb c2239081Cdb = LIZ;
                ALambdaS633S0200000_12 aLambdaS633S0200000_12 = new ALambdaS633S0200000_12(cb, (Function2<? super String, ? super Boolean, Unit>) c2239091Cdc, (C2239091Cdc) 0);
                c2239081Cdb.getClass();
                Map<InterfaceC2239111Cde, JsWorkerWrapper> map = LIZJ;
                final JsWorkerWrapper jsWorker = (JsWorkerWrapper) ((LinkedHashMap) map).get(interfaceC2239111Cde);
                if (jsWorker == null) {
                    ECSdk eCSdk = ECSdk.INSTANCE;
                    IECHostService iECHostService = (IECHostService) eCSdk.getService(IECHostService.class);
                    if (iECHostService != null && (iECHostAppInfo = iECHostService.getIECHostAppInfo()) != null && (applicationContext = iECHostAppInfo.getApplicationContext()) != null && (iVmSdkService = (IVmSdkService) eCSdk.getService(IVmSdkService.class)) != null) {
                        interfaceC2239111Cde.LIZIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("eztf_");
                        interfaceC2239111Cde.tag();
                        sb.append("iesec_goods_detail");
                        jsWorker = iVmSdkService.getJsWorker(applicationContext, new VmSdkConfig("https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_detail_ruler/eztf_iesec_goods_detail.js", StringBuilderCache.release(sb), true, false, "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_detail_ruler/init.js", AFLambdaS488S0000000_31.get$arr$(1), new InterfaceC1533710puA() { // from class: X.1CY5
                            @Override // X.InterfaceC1533710puA
                            public final void LIZ(JsWorkerWrapper jsWorkerWrapper, String str) {
                                Intrinsics.checkNotNullParameter(jsWorkerWrapper, "jsWorkerWrapper");
                                if (str == null) {
                                    return;
                                }
                                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("eztf");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("jsWorker: name: ");
                                sb2.append(jsWorkerWrapper.LIZIZ);
                                sb2.append(" init.js has loaded");
                                eCLoggerTag.d(StringBuilderCache.release(sb2));
                                jsWorkerWrapper.LIZIZ(str);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("eztf.log(\"VmSdkService: jsWorker: name: ");
                                sb3.append(jsWorkerWrapper.LIZIZ);
                                sb3.append(" init.js execute finish\");");
                                jsWorkerWrapper.LIZIZ(StringBuilderCache.release(sb3));
                            }
                        }, new InterfaceC1533710puA() { // from class: X.0pu8
                            @Override // X.InterfaceC1533710puA
                            public final void LIZ(JsWorkerWrapper jsWorkerWrapper, String str) {
                                Intrinsics.checkNotNullParameter(jsWorkerWrapper, "jsWorkerWrapper");
                                if (str == null) {
                                    return;
                                }
                                jsWorkerWrapper.executeJsFunction(str, jsWorkerWrapper.LIZIZ);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("app.log(\"VmSdkService: jsWorker: name: ");
                                sb2.append(jsWorkerWrapper.LIZIZ);
                                sb2.append(" business.js execute finish\");");
                                jsWorkerWrapper.LIZIZ(StringBuilderCache.release(sb2));
                            }
                        }, "eztf_sdk"));
                        if (jsWorker != null) {
                            jsWorker.LJFF(new ALambdaS235S0300000_12(params, (JSONObject) aLambdaS633S0200000_12, (Function3<? super String, ? super Boolean, ? super String, Unit>) interfaceC2239111Cde, (InterfaceC2239111Cde) 1));
                            map.put(interfaceC2239111Cde, jsWorker);
                            final Class<EZTFJsModule> cls = EZTFJsModule.class;
                            final ALambdaS270S0300000_48 aLambdaS270S0300000_48 = new ALambdaS270S0300000_48(interfaceC2239111Cde, (InterfaceC2239111Cde) params, (JSONObject) aLambdaS633S0200000_12, (Function3<? super String, ? super Boolean, ? super String, Unit>) 0);
                            jsWorker.LIZ.postOnJSRunner(new Runnable() { // from class: X.1Cdd
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    aLambdaS270S0300000_48.invoke(jsWorker.LIZ.getJavaScriptModule(cls));
                                }
                            });
                        }
                    }
                } else {
                    final Class<Object> cls2 = EZTFJsModule.class;
                    final Function1<Object, Unit> aLambdaS270S0300000_482 = new ALambdaS270S0300000_48(interfaceC2239111Cde, (InterfaceC2239111Cde) params, (JSONObject) aLambdaS633S0200000_12, (Function3<? super String, ? super Boolean, ? super String, Unit>) 0);
                    jsWorker.LIZ.postOnJSRunner(new Runnable() { // from class: X.1Cdd
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            aLambdaS270S0300000_482.invoke(jsWorker.LIZ.getJavaScriptModule(cls2));
                        }
                    });
                }
                return true;
            }
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("eztf");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("use native convertor, type: ");
            sb2.append("iesec_goods_detail");
            ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb2), null, 2, null);
            cb.invoke(interfaceC2239111Cde.LIZ(params), Boolean.FALSE);
            c2239091Cdc.LIZ(null, true);
            return true;
        }
        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("eztf");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("generate schema error: target router is empty, type: ");
        sb3.append("iesec_goods_detail");
        ILogger.DefaultImpls.e$default(eCLoggerTag2, StringBuilderCache.release(sb3), null, 2, null);
        return false;
    }
}
