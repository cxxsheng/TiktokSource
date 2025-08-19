package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.IWTNStream;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0P2J, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2J {
    public static final C0P43 LIZ = new C0P43();

    public static final C0P0O LIZ(InterfaceC642470P1u service, HashMap config) {
        String strOptString;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(config, "config");
        Object obj = config.get("context");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.content.Context");
        Context context = (Context) obj;
        Object obj2 = config.get("rtcExtInfo");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type org.json.JSONObject");
        JSONObject jSONObjectOptJSONObject = ((JSONObject) obj2).optJSONObject("live_rtc_engine_config");
        Integer numValueOf = null;
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("rtc_app_id");
        } else {
            strOptString = null;
        }
        String strValueOf = String.valueOf(strOptString);
        Object obj3 = config.get("eglContext");
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Any");
        Object obj4 = config.get("parameters");
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type org.json.JSONObject");
        C0P5U c0p5u = new C0P5U();
        c0p5u.a = new ALambdaS952S0100000_15(service, 86);
        C0P2K c0p2k = new C0P2K();
        c0p2k.LIZ = new ALambdaS952S0100000_15(service, 87);
        C0P43 c0p43 = LIZ;
        c0p43.LIZ = new ALambdaS952S0100000_15(service, 88);
        C0P0O c0p0o = new C0P0O(context, strValueOf, c0p5u, c0p2k, obj3, (JSONObject) obj4);
        IWTNStream iWTNStreamLJIIJ = c0p0o.LJIIJ();
        if (iWTNStreamLJIIJ != null) {
            numValueOf = Integer.valueOf(iWTNStreamLJIIJ.setWTNStreamEventHandler(c0p43));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getEngineWrapper setWTNStreamEventHandler.result=");
        sb.append(numValueOf);
        C0P9S.LIZJ("RTCEngineWrapper", StringBuilderCache.release(sb));
        return c0p0o;
    }
}
