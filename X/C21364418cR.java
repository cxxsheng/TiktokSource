package X;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18cR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21364418cR {
    @JvmStatic
    public static C21364518cS LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("style");
        long jOptLong = jSONObject.optLong("server_time");
        int iOptInt2 = jSONObject.optInt("text_index");
        String buttonText = jSONObject.optString("button_text");
        String countdownText = jSONObject.optString("countdown_text");
        boolean zOptBoolean = jSONObject.optBoolean("hide_day_count", false);
        C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("atmosphere_image"));
        String firstCircleColor = jSONObject.optString("first_circle_color");
        String secondCircleColor = jSONObject.optString("second_circle_color");
        String thirdCircleColor = jSONObject.optString("third_circle_color");
        C21355518b0 c21355518b0LIZ = C21352118aS.LIZ(jSONObject.optJSONObject("sensitivity_info"));
        Intrinsics.checkNotNullExpressionValue(buttonText, "buttonText");
        Intrinsics.checkNotNullExpressionValue(countdownText, "countdownText");
        Intrinsics.checkNotNullExpressionValue(firstCircleColor, "firstCircleColor");
        Intrinsics.checkNotNullExpressionValue(secondCircleColor, "secondCircleColor");
        Intrinsics.checkNotNullExpressionValue(thirdCircleColor, "thirdCircleColor");
        return new C21364518cS(iOptInt, buttonText, iOptInt2, jOptLong, countdownText, zOptBoolean, c21342218XhLIZ, firstCircleColor, secondCircleColor, thirdCircleColor, c21355518b0LIZ);
    }
}
