package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18d3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21368218d3 {
    public static C21368118d2 LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String firstTitle = jSONObject.optString("first_title");
        String secondTitle = jSONObject.optString("second_title");
        C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("guide_image"));
        long jOptLong = jSONObject.optLong("display_after");
        int iOptInt = jSONObject.optInt("slide_strategy");
        float fOptDouble = (float) jSONObject.optDouble("track_slide_distance");
        float fOptDouble2 = (float) jSONObject.optDouble("slide_distance", 0.0d);
        Intrinsics.checkNotNullExpressionValue(firstTitle, "firstTitle");
        Intrinsics.checkNotNullExpressionValue(secondTitle, "secondTitle");
        return new C21368118d2(firstTitle, secondTitle, c21342218XhLIZ, jOptLong, iOptInt, fOptDouble, fOptDouble2);
    }
}
