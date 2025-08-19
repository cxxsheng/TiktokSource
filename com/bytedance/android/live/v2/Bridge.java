package com.bytedance.android.live.v2;

import X.C1503100p6n;
import X.C1508310pFC;
import X.C949300ahZ;
import X.C950350ajG;
import X.C950500ajV;
import X.C950880ak7;
import X.InterfaceC950150aiw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.bridge.common.IdlCallbackKt$createCallback$1;
import com.lynx.react.bridge.JavaOnlyMap;
import java.io.IOException;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes16.dex */
public final class Bridge {
    public static final Bridge LIZIZ = new Bridge();
    public InterfaceC950150aiw LIZ;

    public static void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C950880ak7.LIZIZ(message);
    }

    public static void LIZJ(String message) throws IOException {
        Intrinsics.checkNotNullParameter(message, "message");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("file", ""), TuplesKt.to("function", ""), TuplesKt.to("line", 0));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("level", "INFO"), TuplesKt.to("tag", "strategy_tag"), TuplesKt.to("message", message), TuplesKt.to("codePosition", TypeIntrinsics.asMutableMap(mapMutableMapOf)));
        Intrinsics.checkNotNull(mapMutableMapOf2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        Map params = TypeIntrinsics.asMutableMap(mapMutableMapOf2);
        AFLambdaS364S0000000_11 callback = AFLambdaS364S0000000_11.get$arr$(3);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            new C1503100p6n().realHandle(new C950350ajG(new C1508310pFC("rts:name", new JavaOnlyMap(), ""), null), C950500ajV.LIZ(C1503100p6n.class, params), new IdlCallbackKt$createCallback$1(callback));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sal1.br.ReportALogImplKt", "reportALogImpl", "java/lang/Exception", ProfileManager.VERSION);
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("code", 0), TuplesKt.to("msg", e.getMessage()));
            if (mapMapOf != null) {
                callback.invoke(mapMapOf);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[strategy_tag]: ");
        sb.append(message);
        C950880ak7.LIZIZ(StringBuilderCache.release(sb));
    }

    public final void LIZIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC950150aiw interfaceC950150aiw = this.LIZ;
        Intrinsics.checkNotNull(interfaceC950150aiw);
        interfaceC950150aiw.LJ(key, value);
    }

    public static void LIZLLL(String event_name, Map params) {
        Intrinsics.checkNotNullParameter(event_name, "event_name");
        Intrinsics.checkNotNullParameter(params, "params");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("eventName", event_name), TuplesKt.to("params", params));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C949300ahZ.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf), AFLambdaS362S0000000_9.get$arr$(17));
    }
}
