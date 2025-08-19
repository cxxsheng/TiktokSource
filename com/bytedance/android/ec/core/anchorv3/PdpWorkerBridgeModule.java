package com.bytedance.android.ec.core.anchorv3;

import X.C1517530pU4;
import X.C2339381Gaz;
import X.C333260CvB;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.vmsdk.IVmSdkService;
import com.bytedance.android.ec.core.vmsdk.module.BaseWorkerBridgeModule;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.DLog;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS15S2200000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class PdpWorkerBridgeModule extends BaseWorkerBridgeModule {
    public static final C2339381Gaz Companion = new Object() { // from class: X.1Gaz
    };
    public final Map<String, IECJsEventSubscriber> jsECJsEventSubscriberMap;

    public final Map<String, IECJsEventSubscriber> getJsECJsEventSubscriberMap() {
        return this.jsECJsEventSubscriberMap;
    }

    @JSMethod
    public final void removeStorage(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ECSPService.INSTANCE.erase(key);
    }

    @JSMethod
    public final void unSubscribeEvent(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IECJsEventSubscriber iECJsEventSubscriberRemove = this.jsECJsEventSubscriberMap.remove(eventName);
        if (iECJsEventSubscriberRemove == null) {
            return;
        }
        ECLiveHybridUtil.unregisterJsEventSubscriber(eventName, iECJsEventSubscriberRemove);
    }

    @JSMethod
    public final String getStorage(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return ECSPService.INSTANCE.getString(key, "");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.anc.PdpWorkerBridgeModule", "gsto2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    @JSMethod
    public final void updatePendantPosition(ReadableMap params) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            objCreateFailure = toJSONObject$ec_core_release(params);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.anc.PdpWorkerBridgeModule", "updatePendantPosition", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("pendant_id");
            int iOptInt = jSONObject.optJSONObject("position").optInt("left_margin");
            int iOptInt2 = jSONObject.optJSONObject("position").optInt("top_margin");
            int iOptInt3 = jSONObject.optJSONObject("position").optInt("right_margin");
            int iOptInt4 = jSONObject.optJSONObject("position").optInt("bottom_margin");
            Intrinsics.checkNotNull(strOptString);
            EventBusWrapper.post(new C333260CvB(strOptString, Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2), Integer.valueOf(iOptInt3), Integer.valueOf(iOptInt4)));
        }
    }

    @JSMethod
    public final void setStorage(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ECSPService.INSTANCE.putString(key, value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdpWorkerBridgeModule(Context context, Object params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.jsECJsEventSubscriberMap = new LinkedHashMap();
    }

    @JSMethod
    public final void subscribeEvent(String eventName, final String callbackFuncName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(callbackFuncName, "callbackFuncName");
        final String name = getName();
        IECJsEventSubscriber iECJsEventSubscriber = new IECJsEventSubscriber() { // from class: com.bytedance.android.ec.core.anchorv3.PdpWorkerBridgeModule$subscribeEvent$subscriber$1
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    ECSdk.INSTANCE.getService(IVmSdkService.class, new ALambdaS15S2200000_7(currentActivity, name, callbackFuncName, params, 1));
                }
            }
        };
        this.jsECJsEventSubscriberMap.put(eventName, iECJsEventSubscriber);
        ECLiveHybridUtil.registerJsEventSubscriber(eventName, iECJsEventSubscriber);
    }

    @JSMethod
    public final void publishEvent(String eventName, ReadableMap params) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            objCreateFailure = toJSONObject$ec_core_release(params);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.anc.PdpWorkerBridgeModule", "pube", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null) {
            ECLiveHybridUtil.enqueueEvent(eventName, jSONObject);
        }
    }

    @JSMethod
    public final void log(String message, Integer num) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (num != null) {
            try {
                if (num.intValue() == 0) {
                    DLog.INSTANCE.d("jsWorker", message);
                    return;
                }
                if (num.intValue() == 1) {
                    DLog.INSTANCE.i("jsWorker", message);
                    return;
                } else if (num.intValue() == 2) {
                    DLog.INSTANCE.w("jsWorker", message);
                    return;
                } else if (num.intValue() == 3) {
                    DLog.INSTANCE.e("jsWorker", message);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.anc.PdpWorkerBridgeModule", "l", "java/lang/Exception", ProfileManager.VERSION);
                DLog.INSTANCE.e("jsWorker", "Worker invoke log error:", e);
                return;
            }
        }
        DLog.INSTANCE.v("jsWorker", message);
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
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.anc.PdpWorkerBridgeModule", "cal", "java/lang/Throwable", ProfileManager.VERSION);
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
}
