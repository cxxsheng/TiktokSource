package com.bytedance.android.live.lynx.bridge;

import X.C1516100pRl;
import X.C1516590pSY;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LiveLynxBridgeModule extends LynxModule {
    public final C1516100pRl bridgeImpl;
    public final ConcurrentHashMap<Js2JavaCall, Callback> callRegistry;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLynxBridgeModule(Context context, Object param) {
        C1516100pRl c1516100pRl;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        this.callRegistry = new ConcurrentHashMap<>();
        if (param instanceof C1516100pRl) {
            c1516100pRl = (C1516100pRl) param;
        } else {
            c1516100pRl = null;
        }
        this.bridgeImpl = c1516100pRl;
        if (c1516100pRl != null) {
            c1516100pRl.LJIILIIL = this;
        }
    }

    public final void invokeCallback$livehybrid_impl_release(JSONObject data, Js2JavaCall call) {
        Unit unit;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(call, "call");
        try {
            Object objRemove = data.remove("__params");
            if (objRemove != null && (objRemove instanceof JSONObject)) {
                ((JSONObject) objRemove).remove("__data");
                ((JSONObject) objRemove).remove("__msg_type");
                String strOptString = ((JSONObject) objRemove).optString("__callback_id", "0");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                data.put("eventId", Long.parseLong(strOptString));
                if (!((JSONObject) objRemove).has("___error___")) {
                    data.put("code", ((JSONObject) objRemove).remove("code"));
                } else {
                    data.put("code", 0);
                    data.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, ((JSONObject) objRemove).remove("___error___"));
                }
                data.put("data", objRemove);
            }
            WritableMap writableMapLIZLLL = C1516590pSY.LIZLLL(data);
            Callback callbackRemove = this.callRegistry.remove(call);
            if (callbackRemove != null) {
                callbackRemove.invoke(writableMapLIZLLL);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ly.br.liv204", "invokeCallback$livehybrid_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @LynxMethod
    public final void call(String func, ReadableMap params, Callback callback) {
        Js2JavaCall js2JavaCallBuild;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (LynxBridgeHook.INSTANCE.hookParams(this.mContext, new String[]{"com/bytedance/android/live/lynx/bridge/LiveLynxBridgeModule", "call", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, func, params, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            JSONObject jSONObjectLIZIZ = C1516590pSY.LIZIZ(params);
            C1516100pRl c1516100pRl = this.bridgeImpl;
            if (c1516100pRl != null) {
                JSONObject jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject("data");
                if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
                }
                String strOptString = jSONObjectLIZIZ.optString("namespace", "webcast");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString2 = jSONObjectLIZIZ.optString("eventId", "0");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                Js2JavaCall.Builder builder = Js2JavaCall.builder();
                builder.setMethodName(func);
                builder.setParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                builder.setCallbackId(strOptString2);
                builder.setNamespace(strOptString);
                js2JavaCallBuild = builder.build();
                Intrinsics.checkNotNull(js2JavaCallBuild);
                this.callRegistry.put(js2JavaCallBuild, callback);
                c1516100pRl.LJIILJJIL(js2JavaCallBuild);
                Intrinsics.checkNotNullExpressionValue(js2JavaCallBuild, "also(...)");
            } else {
                js2JavaCallBuild = null;
            }
            Result.m1866constructorimpl(js2JavaCallBuild);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ly.br.liv204", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LynxBridgeHook.INSTANCE.hookReturn(null);
    }
}
