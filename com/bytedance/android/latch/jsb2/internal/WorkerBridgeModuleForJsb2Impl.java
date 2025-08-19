package com.bytedance.android.latch.jsb2.internal;

import X.C1516860pSz;
import X.C1516930pT6;
import X.C1517570pU8;
import X.C607202Ih;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.latch.internal.LatchStateHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import io.reactivex.functions.Consumer;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class WorkerBridgeModuleForJsb2Impl extends JSModule {
    public final ConcurrentHashMap<Js2JavaCall, Callback> callbackRegistry;
    public boolean jsFunctionReturned;
    public final C1517570pU8 jsb2BridgeForWorker;
    public final LatchStateHolder stateHolder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerBridgeModuleForJsb2Impl(Context context, Object params) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.callbackRegistry = new ConcurrentHashMap<>();
        C1516860pSz c1516860pSz = (C1516860pSz) params;
        C1517570pU8 c1517570pU8 = c1516860pSz.LIZ;
        c1517570pU8.LJIJ = this;
        this.jsb2BridgeForWorker = c1517570pU8;
        LatchStateHolder latchStateHolder = c1516860pSz.LIZIZ;
        final ALambdaS862S0100000_31 aLambdaS862S0100000_31 = new ALambdaS862S0100000_31(this, 68);
        latchStateHolder.getClass();
        C607202Ih.LIZLLL(latchStateHolder.i.subscribe(new Consumer() { // from class: X.01ip
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                aLambdaS862S0100000_31.invoke();
            }
        }), latchStateHolder.h);
        this.stateHolder = latchStateHolder;
    }

    public final void invokeCallback$latch_jsb2_release(JSONObject data, Js2JavaCall call) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(call, "call");
        Callback callbackRemove = this.callbackRegistry.remove(call);
        if (this.jsFunctionReturned) {
            return;
        }
        try {
            Object objRemove = data.remove("__params");
            if (objRemove != null && (objRemove instanceof JSONObject)) {
                ((JSONObject) objRemove).remove("__data");
                ((JSONObject) objRemove).remove("__msg_type");
                String strOptString = ((JSONObject) objRemove).optString("__callback_id", "0");
                Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(\"__callback_id\", \"0\")");
                data.put("eventId", Long.parseLong(strOptString));
                data.put("data", objRemove);
                data.put("code", ((JSONObject) objRemove).optInt("code"));
            }
            objCreateFailure = C1516930pT6.LJI(data);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.lat.jsb12.in.wor7", "invokeCallback$latch_jsb2_release", "java/lang/Throwable", ProfileManager.VERSION);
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
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            objCreateFailure = C1516930pT6.LIZLLL(params);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.lat.jsb12.in.wor7", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null) {
            C1517570pU8 c1517570pU8 = this.jsb2BridgeForWorker;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
            }
            String it = jSONObject.optString("namespace");
            Intrinsics.checkNotNullExpressionValue(it, "it");
            if (it.length() > 0) {
                str = it;
            }
            String strOptString = jSONObject.optString("__callback_id", "0");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(\"__callback_id\", \"0\")");
            Js2JavaCall.Builder builder = Js2JavaCall.builder();
            builder.setMethodName(functionName);
            builder.setParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            builder.setCallbackId(strOptString);
            builder.setNamespace(str);
            Js2JavaCall it2 = builder.build();
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            this.callbackRegistry.put(it2, callback);
            c1517570pU8.LJIILJJIL(it2);
        }
    }
}
