package com.bytedance.android.annie.lynx.bridge;

import O.O;
import X.C1482840oa7;
import X.C1484260ocP;
import X.C1516620pSb;
import X.C1521380paH;
import X.C1521390paI;
import X.C1538050q1A;
import X.C1538790q2M;
import X.C615460NyH;
import X.InterfaceC1482980oaL;
import X.InterfaceC1483190oag;
import X.InterfaceC1538840q2R;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieLynxBridgeModule extends LynxModule {
    public static final C1521390paI Companion = new Object() { // from class: X.0paI
    };
    public final C1521380paH bridgeImpl;
    public final ConcurrentHashMap<Js2JavaCall, Callback> callRegistry;

    public final void invokeFakeJsCallback$annie_lynx_release(Js2JavaCall call) {
        Unit unit;
        Intrinsics.checkNotNullParameter(call, "call");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 10086);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("errorMsg", "not authorized by ec security authenticator");
            jSONObject.put("data", jSONObject2);
            Callback callbackRemove = this.callRegistry.remove(call);
            if (callbackRemove != null) {
                callbackRemove.invoke(C1516620pSb.LIZLLL(jSONObject));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.br.ann21", "invokeFakeJsCallback$annie_lynx_release", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieLynxBridgeModule(Context context, Object param) {
        C1521380paH c1521380paH;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        this.callRegistry = new ConcurrentHashMap<>();
        if (param instanceof C1521380paH) {
            c1521380paH = (C1521380paH) param;
        } else {
            c1521380paH = null;
        }
        this.bridgeImpl = c1521380paH;
        if (c1521380paH != null) {
            c1521380paH.LJIJ = this;
        }
    }

    public final boolean checkIgnoreCallback(String str, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return false;
        }
        if ((!jSONObject.optBoolean("enable_ignore_callback") && ((jSONObjectOptJSONObject = jSONObject.optJSONObject("params")) == null || !jSONObjectOptJSONObject.optBoolean("enable_ignore_callback"))) || !((InterfaceC1482980oaL) Annie.LJIIIZ(InterfaceC1482980oaL.class, "host")).LJIL().contains(str)) {
            return false;
        }
        return true;
    }

    public final void invokeCallback$annie_lynx_release(JSONObject data, Js2JavaCall call) {
        boolean zLIZJ;
        Object objLIZLLL;
        String bizKey;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(call, "call");
        try {
            Object objRemove = 1;
            if (!Intrinsics.areEqual(objRemove, (Object) 1)) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
                C1484260ocP.LIZLLL("LynxBridgeImpl", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false);
            }
            if (!this.callRegistry.containsKey(call)) {
                return;
            }
            Object objRemove2 = data.remove("__params");
            if (objRemove2 == null || !(objRemove2 instanceof JSONObject)) {
                zLIZJ = false;
            } else {
                zLIZJ = C615460NyH.LIZJ((JSONObject) objRemove2);
                objRemove = ((JSONObject) objRemove2).remove("code");
                ((JSONObject) objRemove2).remove("__data");
                ((JSONObject) objRemove2).remove("__msg_type");
                String strOptString = ((JSONObject) objRemove2).optString("__callback_id", "0");
                Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(\"__callback_id\", \"0\")");
                data.put("eventId", Long.parseLong(strOptString));
                data.put("code", objRemove);
                data.put("data", objRemove2);
            }
            Callback callbackRemove = this.callRegistry.remove(call);
            if (callbackRemove != null) {
                Object[] objArr = new Object[1];
                if (zLIZJ) {
                    C1521380paH c1521380paH = this.bridgeImpl;
                    if (c1521380paH == null || (bizKey = c1521380paH.getBizKey()) == null) {
                        bizKey = "host";
                    }
                    InterfaceC1483190oag interfaceC1483190oag = C1482840oa7.LIZ(bizKey).LIZLLL;
                    if (interfaceC1483190oag == null || (objLIZLLL = interfaceC1483190oag.LIZ(data)) == null) {
                        objLIZLLL = C1516620pSb.LIZLLL(data);
                    }
                } else {
                    objLIZLLL = C1516620pSb.LIZLLL(data);
                }
                objArr[0] = objLIZLLL;
                callbackRemove.invoke(objArr);
            }
            if (!Intrinsics.areEqual(objRemove, (Object) 1)) {
                JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data));
                jSONObject.remove("__callback_id");
                jSONObject.remove("eventId");
                jSONObject.put("namespace", call.namespace);
                jSONObject.put("methodName", call.methodName);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "JSONObject(data.toString…             }.toString()");
                C1484260ocP.LIZLLL("LynxBridgeImpl", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, false);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.br.ann21", "invokeCallback$annie_lynx_release", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @LynxMethod
    public final void call(String func, ReadableMap params, Callback callback) {
        Js2JavaCall it;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObjectOptJSONObject;
        C1538790q2M c1538790q2M;
        InterfaceC1538840q2R interfaceC1538840q2R;
        CommonLifecycle commonLifecycle;
        Boolean boolValueOf;
        if (LynxBridgeHook.INSTANCE.hookParams(this.mContext, new String[]{"com/bytedance/android/annie/lynx/bridge/AnnieLynxBridgeModule", "call", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, func, params, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            JSONObject jSONObjectLIZIZ = C1516620pSb.LIZIZ(params);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectLIZIZ.optJSONObject("data");
            C1521380paH c1521380paH = this.bridgeImpl;
            if (c1521380paH != null) {
                String strOptString = jSONObjectLIZIZ.optString("namespace", "webcast");
                Intrinsics.checkNotNullExpressionValue(strOptString, "paramsObject.optString(\"namespace\", \"webcast\")");
                String strOptString2 = jSONObjectLIZIZ.optString("eventId", "0");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "paramsObject.optString(\"eventId\", \"0\")");
                Js2JavaCall.Builder builder = Js2JavaCall.builder();
                builder.setMethodName(func);
                if (jSONObjectOptJSONObject2 == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
                }
                builder.setParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                builder.setCallbackId(strOptString2);
                builder.setNamespace(strOptString);
                it = builder.build();
                Intrinsics.checkNotNullExpressionValue(it, "it");
                if (checkIgnoreCallback(func, jSONObjectOptJSONObject2)) {
                    C1484260ocP.LIZLLL("AnnieLynxBridgeModule", O.C("jsb ", func, "  is  ignore callback"), false);
                } else {
                    this.callRegistry.put(it, callback);
                }
                Iterator<C1538050q1A> it2 = c1521380paH.LJIILJJIL.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZLLL(it);
                }
                InterfaceC1538840q2R commonLifecycle2 = c1521380paH.LJIILLIIL.getCommonLifecycle();
                if ((commonLifecycle2 instanceof C1538790q2M) && (c1538790q2M = (C1538790q2M) commonLifecycle2) != null && (interfaceC1538840q2R = c1538790q2M.LIZ) != null && (interfaceC1538840q2R instanceof CommonLifecycle) && (commonLifecycle = (CommonLifecycle) interfaceC1538840q2R) != null && (boolValueOf = Boolean.valueOf(commonLifecycle.enableInvoke(func, jSONObjectOptJSONObject2, c1521380paH.LJIILL))) != null && !boolValueOf.booleanValue()) {
                    AnnieLynxBridgeModule annieLynxBridgeModule = c1521380paH.LJIJ;
                    if (annieLynxBridgeModule == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lynxBridgeModule");
                        annieLynxBridgeModule = null;
                    }
                    annieLynxBridgeModule.invokeFakeJsCallback$annie_lynx_release(it);
                } else if (!Js2JavaCall.LIZ(it) && it.methodName != null && jSONObjectOptJSONObject2 != null && ((jSONObjectOptJSONObject2.optBoolean("enable_async_jsb") || ((jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("params")) != null && jSONObjectOptJSONObject.optBoolean("enable_async_jsb"))) && ((InterfaceC1482980oaL) Annie.LJIIIZ(InterfaceC1482980oaL.class, "host")).LJIL().contains(it.methodName))) {
                    c1521380paH.LJIJ(it);
                    new StringBuilder();
                    C1484260ocP.LIZLLL("LynxBridgeImpl", O.C("jsb ", func, "  is  async run"), false);
                } else {
                    c1521380paH.LJIILJJIL(it);
                }
            } else {
                it = null;
            }
            Result.m1866constructorimpl(it);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.br.ann21", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LynxBridgeHook.INSTANCE.hookReturn(null);
    }
}
