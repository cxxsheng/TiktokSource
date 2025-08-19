package X;

import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443410HKe {
    public static JSONObject LIZ;
    public static boolean LIZIZ;
    public static final C444940HQb LIZJ = new C444940HQb(null, true);
    public static final C444940HQb LIZLLL = new C444940HQb(null, true);
    public static final C444940HQb LJ = new C444940HQb(null, true);

    public static void LIZ() {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObjectLIZIZ = C0VRX.LIZIZ();
        JSONArray jSONArrayOptJSONArray3 = null;
        if (jSONObjectLIZIZ != null) {
            jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject("handle_passport_extra_header");
        } else {
            jSONObjectOptJSONObject = null;
        }
        boolean zOptBoolean = false;
        if (LIZ != jSONObjectOptJSONObject) {
            LIZ = jSONObjectOptJSONObject;
            if (jSONObjectOptJSONObject != null) {
                zOptBoolean = jSONObjectOptJSONObject.optBoolean("enable", false);
            }
            LIZIZ = zOptBoolean;
            LIZ();
            C444940HQb c444940HQb = LIZJ;
            JSONObject jSONObject = LIZ;
            if (jSONObject != null) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("save_headers");
            } else {
                jSONArrayOptJSONArray = null;
            }
            c444940HQb.LJ(jSONArrayOptJSONArray);
            LIZ();
            C444940HQb c444940HQb2 = LIZLLL;
            JSONObject jSONObject2 = LIZ;
            if (jSONObject2 != null) {
                jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("deprecate_headers");
            } else {
                jSONArrayOptJSONArray2 = null;
            }
            c444940HQb2.LJ(jSONArrayOptJSONArray2);
            LIZ();
            C444940HQb c444940HQb3 = LJ;
            JSONObject jSONObject3 = LIZ;
            if (jSONObject3 != null) {
                jSONArrayOptJSONArray3 = jSONObject3.optJSONArray("logout_clear_headers");
            }
            c444940HQb3.LJ(jSONArrayOptJSONArray3);
        }
    }
}
