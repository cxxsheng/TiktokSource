package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823470WBy {
    public static void LIZ(JSONObject jsonData, C0WBX c0wbx) {
        Intrinsics.checkNotNullParameter(jsonData, "jsonData");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("func", "unblock.pageClose");
            jSONObject.put("__msg_type", "call");
            jSONObject.put("data", jsonData);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__params", jSONObject);
            jSONObject2.put("__callback_id", "unblock.pageClose");
            if (c0wbx != null) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsCall.toString()");
                c0wbx.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("name", "unblock.pageClose");
            C0WKZ.LIZ("self_unpunish_bridge_2_fe", jSONObject3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.acc10.met1.JsCall$Companion", "inv1js", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
