package X;

import org.json.JSONObject;

/* renamed from: X.0J0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C489190J0g {
    public final boolean LIZ;

    public C489190J0g(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.LIZ = jSONObject.optInt("state", 0) != 0;
        jSONObject.optString("name", "");
        jSONObject.optInt("pos", -1);
        jSONObject.optLong("id", -1L);
        jSONObject.optInt("plagiarize_type", 321);
        jSONObject.optInt("infringement_type", 314);
        jSONObject.optString("plagiarize_original_link_img", "");
        jSONObject.optString("infringement_todo_tip_img", "");
    }
}
