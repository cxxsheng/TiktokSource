package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03UK, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UK {
    public static boolean LIZ = true;

    public static float LIZ(Aweme aweme, String str) throws JSONException {
        Number numberLJIIIIZZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("awemeId", str);
        jSONObject.putOpt("type", "cloud");
        jSONObject.putOpt("awemeObj", aweme);
        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("feed_aweme");
        if (c19948612ufLJIIL != null && (numberLJIIIIZZ = c19948612ufLJIIL.LJIIIIZZ("r_42", jSONObject)) != null) {
            return numberLJIIIIZZ.floatValue();
        }
        return -1.0f;
    }
}
