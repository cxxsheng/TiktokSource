package com.bytedance.android.ec.core.vmsdk.module;

import X.AbstractC347600DdD;
import X.AbstractC347610DdE;
import X.C0CQ3;
import X.C1517530pU4;
import X.C347590DdC;
import X.C620102Ng;
import Y.AConsumerS138S0100000_51;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.apt.ActionType;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.core.monitor.attribution.ActionTrackerPlugin;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.Json;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.vmsdk.IVmSdkService;
import com.bytedance.android.ec.core.vmsdk.module.VmSdkApi;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.DLog;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.WritableMap;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class WorkerBridgeModule extends BaseWorkerBridgeModule {
    public static final C0CQ3 Companion = new Object() { // from class: X.0CQ3
    };

    private final boolean is32Bit() {
        String[] SUPPORTED_64_BIT_ABIS = Build.SUPPORTED_64_BIT_ABIS;
        Intrinsics.checkNotNullExpressionValue(SUPPORTED_64_BIT_ABIS, "SUPPORTED_64_BIT_ABIS");
        if (SUPPORTED_64_BIT_ABIS.length == 0) {
            return true;
        }
        return false;
    }

    @JSMethod
    public final WritableMap getUserInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ECUserService eCUserService = ECUserService.INSTANCE;
        jSONObject.put("isLogin", eCUserService.isLogin());
        jSONObject.put("secUserID", eCUserService.getCurrentSecUserId());
        return toWritableMap(jSONObject);
    }

    @JSMethod
    public final void terminate() {
        if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "WorkerBridgeModule_terminate");
            transmitHandler.post(new Runnable() { // from class: X.1Gay
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.terminate();
                }
            });
        } else {
            IVmSdkService iVmSdkService = (IVmSdkService) ECSdk.INSTANCE.getService(IVmSdkService.class);
            if (iVmSdkService != null) {
                iVmSdkService.LIZ(getName());
            }
        }
    }

    @JSMethod
    public final WritableMap getAppInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (ECBaseHostService.INSTANCE.getIECHostAppInfo() != null) {
            ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
            jSONObject.put("appID:", eCAppInfoService.getAppId());
            jSONObject.put("installID", eCAppInfoService.getInstallId());
            jSONObject.put("appVersion", eCAppInfoService.getAppVersion());
            jSONObject.put("updateVersionCode", eCAppInfoService.getUpdateVersionCode());
            jSONObject.put("channel", eCAppInfoService.getChannel());
            jSONObject.put("deviceID", eCAppInfoService.getServerDeviceId());
            jSONObject.put("osVersion", Build.VERSION.RELEASE);
            jSONObject.put("statusBarHeight", ScreenUtils.getStatusBarHeight());
            jSONObject.put("devicePlatform", "android");
            jSONObject.put("deviceModel", Build.MODEL);
            jSONObject.put("networkType", NetworkUtils.getNetworkAccessType(eCAppInfoService.getApplicationContext()));
            jSONObject.put("is32Bit", is32Bit());
            jSONObject.put("screenWidth", ScreenUtils.getScreenWidth());
            jSONObject.put("screenHeight", ScreenUtils.getScreenHeight());
        }
        return toWritableMap(jSONObject);
    }

    @JSMethod
    public final WritableMap getECActionData() throws JSONException {
        AbstractC347610DdE abstractC347610DdE;
        String strName;
        ActionTrackerPlugin instance = ActionTrackerPlugin.Companion.getINSTANCE();
        instance.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("btm", instance.getBtmChain());
        for (Map.Entry entry : ((LinkedHashMap) instance.LIZ).entrySet()) {
            String str = (String) entry.getKey();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ActionPath", Json.INSTANCE.toJson(((C347590DdC) entry.getValue()).LIZ));
            C620102Ng<ActionType> c620102Ng = ((C347590DdC) entry.getValue()).LIZIZ;
            Iterator<ActionType> it = c620102Ng.LIZ().iterator();
            while (it.hasNext()) {
                AbstractC347600DdD abstractC347600DdD = c620102Ng.get(it.next());
                if (abstractC347600DdD != null) {
                    ActionType actionTypeLIZJ = abstractC347600DdD.LIZJ();
                    if (actionTypeLIZJ == null || (strName = actionTypeLIZJ.name()) == null) {
                        strName = "";
                    }
                    jSONObject2.put(strName, GsonProtectorUtils.toJson(GsonHelper.get(), abstractC347600DdD));
                }
            }
            C620102Ng<String> c620102Ng2 = ((C347590DdC) entry.getValue()).LIZJ;
            JSONObject jSONObject3 = new JSONObject();
            Iterator<String> it2 = c620102Ng2.LIZ().iterator();
            while (it2.hasNext()) {
                AbstractC347600DdD abstractC347600DdD2 = c620102Ng2.get(it2.next());
                if (abstractC347600DdD2 != null && (!(abstractC347600DdD2 instanceof AbstractC347610DdE) || (abstractC347610DdE = (AbstractC347610DdE) abstractC347600DdD2) == null || abstractC347610DdE.LIZLLL(jSONObject3) == null)) {
                    StringExtensionsKt.putJSONString(jSONObject3, GsonProtectorUtils.toJson(GsonHelper.get(), abstractC347600DdD2));
                }
            }
            jSONObject2.put("NetWork", jSONObject3);
            jSONObject.put(str, jSONObject2);
        }
        return toWritableMap(jSONObject);
    }

    private final boolean isHttpUrl(String str) {
        if (str == null) {
            return false;
        }
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = str.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!StringsKt__StringsJVMKt.startsWith$default(lowerCase, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(lowerCase, "https://", false, 2, null)) {
            return false;
        }
        return true;
    }

    @JSMethod
    public final String getStorage(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return ECSPService.INSTANCE.getString(key, "");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.vms.mod.wor3", "gsto2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    @JSMethod
    public final void openSchema(final String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "WorkerBridgeModule_openSchema");
            transmitHandler.post(new Runnable() { // from class: X.1Gax
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.openSchema(schema);
                }
            });
            return;
        }
        ECRouterService.INSTANCE.openSchema(this.mContext, schema);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerBridgeModule(Context context, Object params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @JSMethod
    public final void setStorage(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ECSPService.INSTANCE.putString(key, value);
    }

    @JSMethod
    public final void sendLogV3(String eventName, ReadableMap readableMap) {
        Map<String, String> stringMap$ec_core_release;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        EventActionImpl eventAction = getEventAction();
        if (readableMap != null) {
            stringMap$ec_core_release = toStringMap$ec_core_release(readableMap);
        } else {
            stringMap$ec_core_release = null;
        }
        eventAction.doEventAction(eventName, stringMap$ec_core_release, new Pair[0]);
    }

    @JSMethod
    public final void log(String message, int i) {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            DLog.INSTANCE.v("jsWorker", message);
                            return;
                        } else {
                            DLog.INSTANCE.e("jsWorker", message);
                            return;
                        }
                    }
                    DLog.INSTANCE.w("jsWorker", message);
                    return;
                }
                DLog.INSTANCE.i("jsWorker", message);
                return;
            }
            DLog.INSTANCE.d("jsWorker", message);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.vms.mod.wor3", "l", "java/lang/Exception", ProfileManager.VERSION);
            DLog.INSTANCE.e("jsWorker", "Worker invoke log error:", e);
        }
    }

    @Override // com.bytedance.android.ec.core.vmsdk.module.BaseWorkerBridgeModule
    public void invokeCallback(JSONObject data, Js2JavaCall call) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(call, "call");
        Callback callbackRemove = getCallbackRegistry().remove(call);
        try {
            Object objRemove = data.remove("__params");
            if (objRemove != null && (objRemove instanceof JSONObject)) {
                ((JSONObject) objRemove).remove("__data");
                ((JSONObject) objRemove).remove("__msg_type");
                String strOptString = ((JSONObject) objRemove).optString("__callback_id", "0");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                data.put("eventId", Long.parseLong(strOptString));
                data.put("data", objRemove);
                data.put("code", ((JSONObject) objRemove).optInt("code"));
            }
            objCreateFailure = toWritableMap(data);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.vms.mod.wor3", "inv1cal1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null && callbackRemove != null) {
            callbackRemove.invoke(objCreateFailure);
        }
    }

    @JSMethod
    public final void call(String functionName, ReadableMap params, Callback callback) {
        Object objCreateFailure;
        C1517530pU4 workerBridgeImpl;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            objCreateFailure = toJSONObject$ec_core_release(params);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.vms.mod.wor3", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null && (workerBridgeImpl = getWorkerBridgeImpl()) != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
            }
            String strOptString = jSONObject.optString("namespace");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                str = strOptString;
            }
            String strOptString2 = jSONObject.optString("__callback_id", "0");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            Js2JavaCall.Builder builder = Js2JavaCall.builder();
            builder.setMethodName(functionName);
            builder.setParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            builder.setCallbackId(strOptString2);
            builder.setNamespace(str);
            Js2JavaCall js2JavaCallBuild = builder.build();
            Intrinsics.checkNotNull(js2JavaCallBuild);
            getCallbackRegistry().put(js2JavaCallBuild, callback);
            workerBridgeImpl.LJIILJJIL(js2JavaCallBuild);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001f  */
    @com.bytedance.vmsdk.jsbridge.JSMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.vmsdk.jsbridge.utils.WritableMap reportALog(java.lang.String r6, java.lang.String r7, java.lang.String r8) throws org.json.JSONException {
        /*
            r5 = this;
            java.lang.String r0 = "level"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            int r0 = r6.hashCode()
            r4 = 2
            java.lang.String r1 = "code"
            r3 = 0
            switch(r0) {
                case 3237038: goto L81;
                case 3641990: goto L6f;
                case 95458899: goto L5d;
                case 96784904: goto L4b;
                case 351107458: goto L39;
                default: goto L1f;
            }
        L1f:
            r0 = 0
            r2.put(r1, r0)
            java.lang.String r3 = "msg"
            java.lang.String r0 = "level is not in { \"verbose\" | \"debug\" | \"info\" | \"warn\" | \"error\" }"
            r2.put(r3, r0)
        L2a:
            int r0 = r2.length()
            if (r0 != 0) goto L34
            r0 = 1
            r2.put(r1, r0)
        L34:
            com.bytedance.vmsdk.jsbridge.utils.WritableMap r0 = r5.toWritableMap(r2)
            return r0
        L39:
            java.lang.String r0 = "verbose"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L1f
            com.bytedance.android.ec.sdk.log.ECLogService r0 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r0 = r0.tag(r8)
            r0.v(r7)
            goto L2a
        L4b:
            java.lang.String r0 = "error"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L1f
            com.bytedance.android.ec.sdk.log.ECLogService r0 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r0 = r0.tag(r8)
            com.bytedance.android.ec.sdk.log.ILogger.DefaultImpls.e$default(r0, r7, r3, r4, r3)
            goto L2a
        L5d:
            java.lang.String r0 = "debug"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L1f
            com.bytedance.android.ec.sdk.log.ECLogService r0 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r0 = r0.tag(r8)
            r0.d(r7)
            goto L2a
        L6f:
            java.lang.String r0 = "warn"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L1f
            com.bytedance.android.ec.sdk.log.ECLogService r0 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r0 = r0.tag(r8)
            com.bytedance.android.ec.sdk.log.ILogger.DefaultImpls.w$default(r0, r7, r3, r4, r3)
            goto L2a
        L81:
            java.lang.String r0 = "info"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L1f
            com.bytedance.android.ec.sdk.log.ECLogService r0 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r0 = r0.tag(r8)
            r0.i(r7)
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.vmsdk.module.WorkerBridgeModule.reportALog(java.lang.String, java.lang.String, java.lang.String):com.bytedance.vmsdk.jsbridge.utils.WritableMap");
    }

    @JSMethod
    public final void fetch(String str, ReadableMap readableMap, final String method, Callback callback, ReadableMap readableMap2, ReadableMap readableMap3) {
        final Map<String, String> stringMap$ec_core_release;
        final Map<String, String> stringMap$ec_core_release2;
        final Map<String, String> stringMap$ec_core_release3;
        final String url = str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (readableMap != null) {
            stringMap$ec_core_release = toStringMap$ec_core_release(readableMap);
        } else {
            stringMap$ec_core_release = null;
        }
        if (readableMap2 != null) {
            stringMap$ec_core_release2 = toStringMap$ec_core_release(readableMap2);
        } else {
            stringMap$ec_core_release2 = null;
        }
        if (readableMap3 != null) {
            stringMap$ec_core_release3 = toStringMap$ec_core_release(readableMap3);
        } else {
            stringMap$ec_core_release3 = null;
        }
        if (!isHttpUrl(url)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://ecom.snssdk.com");
            if (!StringsKt__StringsKt.startsWith$default((CharSequence) url, '/', false, 2, (Object) null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('/');
                sb2.append(url);
                url = StringBuilderCache.release(sb2);
            }
            sb.append(url);
            url = StringBuilderCache.release(sb);
        }
        Disposable disposableSubscribe = Observable.create(new ObservableOnSubscribe() { // from class: X.0G5A
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<JSONObject> emitter) {
                Object objCreateFailure;
                Call<String> callFetchGet;
                SsResponse<String> ssResponseExecute;
                String strBody;
                JSONObject jSONObjectOrNull;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                String str2 = method;
                String str3 = url;
                Map<String, String> map = stringMap$ec_core_release3;
                Map<String, String> map2 = stringMap$ec_core_release;
                Map<String, String> map3 = stringMap$ec_core_release2;
                try {
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = str2.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (Intrinsics.areEqual("post", lowerCase)) {
                        VmSdkApi.LIZ.getClass();
                        VmSdkApi vmSdkApi = C0G5B.LIZIZ;
                        if (vmSdkApi != null) {
                            callFetchGet = vmSdkApi.fetchPost(str3, map, map2, map3);
                            if (callFetchGet == null && (ssResponseExecute = callFetchGet.execute()) != null && (strBody = ssResponseExecute.body()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(strBody)) != null) {
                                emitter.onNext(jSONObjectOrNull);
                                objCreateFailure = Unit.INSTANCE;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        objCreateFailure = Boolean.valueOf(emitter.tryOnError(new Throwable("empty response error !")));
                        Result.m1866constructorimpl(objCreateFailure);
                    } else {
                        VmSdkApi.LIZ.getClass();
                        VmSdkApi vmSdkApi2 = C0G5B.LIZIZ;
                        if (vmSdkApi2 != null) {
                            callFetchGet = vmSdkApi2.fetchGet(str3, map, map2);
                            if (callFetchGet == null) {
                            }
                        }
                        objCreateFailure = Boolean.valueOf(emitter.tryOnError(new Throwable("empty response error !")));
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.vms.mod.WorkerBridgeModule$fetch$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    emitter.tryOnError(thM1869exceptionOrNullimpl);
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS504S0200000_31(callback, this, 8), 2), new AConsumerS138S0100000_51((Function1) new ALambdaS504S0200000_31(callback, this, 9), 2));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
    }
}
