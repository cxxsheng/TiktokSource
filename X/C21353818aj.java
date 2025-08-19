package X;

import android.graphics.PointF;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18aj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21353818aj {
    public static boolean LIZIZ(String str) {
        return !C21342318Xi.LJ(str);
    }

    @JvmStatic
    public static C21353718ai LIZ(JSONObject jSONObject) {
        PointF pointF;
        C21349218Zz c21349218Zz;
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("style_edition");
        C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("first_image_info"));
        C21342218Xh c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObject.optJSONObject("second_image_info"));
        C21342218Xh c21342218XhLIZ3 = C21342218Xh.LIZ(jSONObject.optJSONObject("third_image_info"));
        long jOptLong = jSONObject.optLong("twist_delay_time");
        int iOptInt2 = jSONObject.optInt("twist_angle_x", 45);
        int iOptInt3 = jSONObject.optInt("twist_angle_y", 45);
        int iOptInt4 = jSONObject.optInt("twist_angle_z", 45);
        String twistText = jSONObject.optString("twist_text");
        C21342218Xh c21342218XhLIZ4 = C21342218Xh.LIZ(jSONObject.optJSONObject("guide_image_info"));
        C21342218Xh c21342218XhLIZ5 = C21342218Xh.LIZ(jSONObject.optJSONObject("button_image_info"));
        C21342218Xh c21342218XhLIZ6 = C21342218Xh.LIZ(jSONObject.optJSONObject("twist_image_info"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("guide_image_point");
        if (jSONObjectOptJSONObject == null) {
            pointF = new PointF();
        } else {
            pointF = new PointF((float) jSONObjectOptJSONObject.optDouble("center_x", 0.5d), (float) jSONObjectOptJSONObject.optDouble("center_y", 0.5d));
        }
        String guideBGColor = jSONObject.optString("guide_image_color");
        String guideText = jSONObject.optString("guide_text");
        float fOptDouble = (float) jSONObject.optDouble("animation_alpha", 1.0d);
        int iOptInt5 = jSONObject.optInt("twist_click_style", 0);
        int iOptInt6 = jSONObject.optInt("tips_line_break_index", 4);
        int iOptInt7 = jSONObject.optInt("splash_twist_after_ms", 0);
        float fOptDouble2 = (float) jSONObject.optDouble("angular_sensitivity", 0.0d);
        float fOptDouble3 = (float) jSONObject.optDouble("acceleration_sensitivity", 0.0d);
        int iOptInt8 = jSONObject.optInt("reset_when_overflow", 0);
        int iOptInt9 = jSONObject.optInt("is_bidirection", 0);
        C21355518b0 c21355518b0LIZ = C21352118aS.LIZ(jSONObject.optJSONObject("sensitivity_info"));
        Intrinsics.checkNotNullExpressionValue(twistText, "twistText");
        Intrinsics.checkNotNullExpressionValue(guideBGColor, "guideBGColor");
        Intrinsics.checkNotNullExpressionValue(guideText, "guideText");
        C21353718ai c21353718ai = new C21353718ai(iOptInt, c21342218XhLIZ3, c21342218XhLIZ2, c21342218XhLIZ, iOptInt2, iOptInt3, iOptInt4, twistText, c21342218XhLIZ4, c21342218XhLIZ5, c21342218XhLIZ6, pointF, guideBGColor, guideText, jOptLong, fOptDouble, iOptInt5, iOptInt6, iOptInt7, fOptDouble2, fOptDouble3, iOptInt8, iOptInt9, c21355518b0LIZ);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("splash_twist_compliance");
        if (jSONObjectOptJSONObject2 == null) {
            c21349218Zz = null;
        } else {
            c21349218Zz = new C21349218Zz(jSONObjectOptJSONObject2.optInt("type"), jSONObjectOptJSONObject2.optInt("twist_count", -1), jSONObjectOptJSONObject2.optInt("twist_time_ms", -1));
        }
        c21353718ai.LJJI = c21349218Zz;
        return c21353718ai;
    }
}
