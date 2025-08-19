package X;

import O.O;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0xXS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827150xXS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String funcName, String msg) {
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        XrALogGlobal.LIZ.LJ("ImKefuJsbDebugTools", O.C("func invoke:  funcName->", funcName, " msg->", msg), true);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("func_name", funcName);
        jSONObject.put("msg", msg);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("xrtc_kefu_jsb_invoke", jSONObject, "com.bytedance.android.xrtc.js.xbridge.impl.ImKefuJsbDebugTools", "com.bytedance.android.xrtc.js.xbridge.impl.ImKefuJsbDebugTools", "logFuncInvoke", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String funcName, String msg) {
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        XrALogGlobal.LIZ.LJ("ImKefuJsbDebugTools", O.C("func invoke result:  funcName->", funcName, " msg->", msg), true);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("func_name", funcName);
        jSONObject.put("msg", msg);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("xrtc_kefu_jsb_invoke_result", jSONObject, "com.bytedance.android.xrtc.js.xbridge.impl.ImKefuJsbDebugTools", "com.bytedance.android.xrtc.js.xbridge.impl.ImKefuJsbDebugTools", "logFuncInvokeResult", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
