package com.bytedance.android.live.lynx.open;

import X.C1516110pRm;
import X.C1516590pSY;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class OpenLynxBridgeModule extends LynxModule {
    public final C1516110pRm bridgeImpl;
    public final ConcurrentHashMap<Js2JavaCall, Callback> callRegistry;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenLynxBridgeModule(Context context, Object param) {
        C1516110pRm c1516110pRm;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        this.callRegistry = new ConcurrentHashMap<>();
        if (param instanceof C1516110pRm) {
            c1516110pRm = (C1516110pRm) param;
        } else {
            c1516110pRm = null;
        }
        this.bridgeImpl = c1516110pRm;
        if (c1516110pRm != null) {
            c1516110pRm.LJIILL = this;
        }
    }

    public final void invokeCallback$livehybrid_impl_release(JSONObject data, Js2JavaCall call) {
        Unit unit;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(call, "call");
        try {
            Callback callbackRemove = this.callRegistry.remove(call);
            if (callbackRemove != null) {
                Object[] objArr = new Object[1];
                Object objRemove = data.remove("__params");
                if (objRemove != null && (objRemove instanceof JSONObject)) {
                    ((JSONObject) objRemove).remove("__data");
                    ((JSONObject) objRemove).remove("__msg_type");
                    ((JSONObject) objRemove).remove("__callback_id");
                    data.put("code", ((JSONObject) objRemove).remove("code"));
                    data.put("data", objRemove);
                }
                objArr[0] = C1516590pSY.LIZLLL(data);
                callbackRemove.invoke(objArr);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ly.ope1.ope64", "invokeCallback$livehybrid_impl_release", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    @com.lynx.jsbridge.LynxMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void call(java.lang.String r9, com.lynx.react.bridge.ReadableMap r10, com.lynx.react.bridge.Callback r11) {
        /*
            r8 = this;
            java.lang.String r6 = "optString(...)"
            com.bytedance.ies.security.lancet.lynx.LynxBridgeHook r4 = com.bytedance.ies.security.lancet.lynx.LynxBridgeHook.INSTANCE
            android.content.Context r3 = r8.mContext
            java.lang.String r2 = "call"
            java.lang.String r1 = "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"
            java.lang.String r0 = "com/bytedance/android/live/lynx/open/OpenLynxBridgeModule"
            java.lang.String[] r2 = new java.lang.String[]{r0, r2, r1}
            r0 = 3
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 0
            r1[r0] = r9
            r0 = 1
            r1[r0] = r10
            r0 = 2
            r1[r0] = r11
            boolean r0 = r4.hookParams(r3, r2, r1)
            if (r0 == 0) goto L23
            return
        L23:
            java.lang.String r0 = "func"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r5 = 0
            org.json.JSONObject r7 = X.C1516590pSY.LIZIZ(r10)     // Catch: java.lang.Throwable -> L72
            X.0pRm r4 = r8.bridgeImpl     // Catch: java.lang.Throwable -> L72
            if (r4 == 0) goto L70
            java.lang.String r0 = "data"
            org.json.JSONObject r0 = r7.optJSONObject(r0)     // Catch: java.lang.Throwable -> L72
            if (r0 == 0) goto L49
            java.lang.String r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Throwable -> L72
            if (r3 != 0) goto L4b
        L49:
            java.lang.String r3 = "{}"
        L4b:
            java.lang.String r1 = "namespace"
            java.lang.String r0 = "webcast"
            java.lang.String r2 = r7.optString(r1, r0)     // Catch: java.lang.Throwable -> L72
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r6)     // Catch: java.lang.Throwable -> L72
            java.lang.String r1 = "eventId"
            java.lang.String r0 = "lynx"
            java.lang.String r0 = r7.optString(r1, r0)     // Catch: java.lang.Throwable -> L72
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)     // Catch: java.lang.Throwable -> L72
            com.bytedance.ies.web.jsbridge2.Js2JavaCall r1 = r4.LJIJ(r9, r3, r2, r0)     // Catch: java.lang.Throwable -> L72
            if (r1 == 0) goto L70
            java.util.concurrent.ConcurrentHashMap<com.bytedance.ies.web.jsbridge2.Js2JavaCall, com.lynx.react.bridge.Callback> r0 = r8.callRegistry     // Catch: java.lang.Throwable -> L72
            r0.put(r1, r11)     // Catch: java.lang.Throwable -> L72
        L6c:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L72
            goto L85
        L70:
            r1 = r5
            goto L6c
        L72:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.ly.ope1.ope64"
            java.lang.String r0 = "cal"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L85:
            com.bytedance.ies.security.lancet.lynx.LynxBridgeHook r0 = com.bytedance.ies.security.lancet.lynx.LynxBridgeHook.INSTANCE
            r0.hookReturn(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.open.OpenLynxBridgeModule.call(java.lang.String, com.lynx.react.bridge.ReadableMap, com.lynx.react.bridge.Callback):void");
    }
}
