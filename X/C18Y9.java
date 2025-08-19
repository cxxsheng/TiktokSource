package X;

import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.18Y9, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18Y9 {
    @JvmStatic
    public static C18YA LIZ(JSONObject jSONObject) {
        C18YC c18yc = null;
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("style");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("double_video_style");
        if (jSONObjectOptJSONObject != null) {
            c18yc = new C18YC(C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("bg_image")), C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("square_image")), C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("stream_image")), C21342218Xh.LIZ(jSONObjectOptJSONObject.optJSONObject("label_image")));
        }
        return new C18YA(iOptInt, c18yc);
    }
}
