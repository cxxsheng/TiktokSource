package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Gxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2353551Gxq {

    @SerializedName("confirm")
    public Boolean LIZ;

    @SerializedName("cancel")
    public Boolean LIZIZ;

    public final JSONObject LIZJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("confirm", this.LIZ);
            jSONObject.put("cancel", this.LIZIZ);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.ad.AlertMethod$Result", "tj", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public final void LIZ(Boolean bool) {
        this.LIZIZ = bool;
    }

    public final void LIZIZ(Boolean bool) {
        this.LIZ = bool;
    }
}
