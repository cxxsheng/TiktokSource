package X;

import org.json.JSONObject;

/* renamed from: X.0WLI, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WLI {
    public static JSONObject LIZ;

    public static JSONObject LIZ() {
        JSONObject jSONObject = LIZ;
        if (jSONObject != null) {
            return jSONObject;
        }
        C825650WKi c825650WKi = C825650WKi.LIZ;
        JSONObject jSONObjectLJ = C825650WKi.LJ("nocaptcha");
        LIZ = jSONObjectLJ;
        return jSONObjectLJ;
    }
}
