package X;

import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.18dP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21370418dP {
    @JvmStatic
    public static C21371518da LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new C21371518da((float) jSONObject.optDouble("slide_distance", 0.0d), jSONObject.optLong("start"), jSONObject.optLong("end"));
    }
}
