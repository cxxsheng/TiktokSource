package X;

import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.18cT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21364618cT {
    @JvmStatic
    public static C21364118cO LIZ(JSONObject jSONObject) {
        boolean z;
        if (jSONObject == null) {
            return null;
        }
        String slideTitle = jSONObject.optString("slide_title");
        int iOptInt = jSONObject.optInt("slide_strategy");
        float fOptDouble = (float) jSONObject.optDouble("track_slide_distance");
        float fOptDouble2 = (float) jSONObject.optDouble("slide_distance", 0.0d);
        int iOptInt2 = jSONObject.optInt("slide_direction");
        if (jSONObject.optInt("should_in_guide") == 1) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("full_periods");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                C21371518da c21371518daLIZ = C21370418dP.LIZ(jSONArrayOptJSONArray.optJSONObject(i));
                if (c21371518daLIZ != null) {
                    arrayList.add(c21371518daLIZ);
                }
            }
        }
        C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("slide_guide_icon"));
        Intrinsics.checkNotNullExpressionValue(slideTitle, "slideTitle");
        return new C21364118cO(slideTitle, iOptInt, fOptDouble, fOptDouble2, iOptInt2, z, arrayList, c21342218XhLIZ);
    }
}
