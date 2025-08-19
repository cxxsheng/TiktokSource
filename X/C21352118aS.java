package X;

import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.18aS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21352118aS {
    @JvmStatic
    public static C21355518b0 LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        boolean z = true;
        if (jSONObject.optInt("enable_sensitivity") != 1) {
            z = false;
        }
        int iOptInt = jSONObject.optInt("slide_distance");
        int iOptInt2 = jSONObject.optInt("track_slide_distance");
        jSONObject.optInt("slide_strategy");
        return new C21355518b0(iOptInt, iOptInt2, jSONObject.optLong("time_limit"), z);
    }
}
