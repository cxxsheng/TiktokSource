package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823480WBz {
    public static final /* synthetic */ int LJ = 0;
    public final C0WBX LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public final void LIZ(String str) {
        JSONObject jSONObject = new JSONObject(str);
        JSONObjectProtectorUtils.getInt(jSONObject, "JSSDK");
        this.LIZIZ = JSONObjectProtectorUtils.getString(jSONObject, "func");
        this.LIZJ = JSONObjectProtectorUtils.getString(jSONObject, "params");
        JSONObjectProtectorUtils.getString(jSONObject, "__msg_type");
        this.LIZLLL = JSONObjectProtectorUtils.getString(jSONObject, "__callback_id");
    }

    public final void LIZIZ(JSONObject jsonData) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonData, "jsonData");
        C0WBX c0wbx = this.LIZ;
        if (c0wbx != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("func", this.LIZIZ);
            jSONObject.put("__msg_type", "callback");
            jSONObject.put("data", jsonData);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__params", jSONObject);
            jSONObject2.put("__callback_id", this.LIZLLL);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "invokeJsCallback(\n      …\n            ).toString()");
            c0wbx.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    public C823480WBz(C0WBX jsBridge, String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        this.LIZ = jsBridge;
        try {
            LIZ(json);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.acc10.met1.JsCall", "<i", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
