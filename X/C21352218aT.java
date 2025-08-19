package X;

import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.18aT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21352218aT {
    @JvmStatic
    public static C21352418aV LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C21352318aU c21352318aU = new C21352318aU();
        c21352318aU.LIZ = jSONObject.optInt("style");
        c21352318aU.LIZIZ = C21351718aO.LIZ(jSONObject.optJSONObject("slide_button"));
        c21352318aU.LIZJ = C21364618cT.LIZ(jSONObject.optJSONObject("slide_area"));
        c21352318aU.LIZLLL = SplashAdLiveParam.Companion.LIZ(jSONObject.optJSONObject("live_param"));
        c21352318aU.LJ = C21351718aO.LIZ(jSONObject.optJSONObject("click_button"));
        return new C21352418aV(c21352318aU.LIZ, c21352318aU.LIZIZ, c21352318aU.LIZJ, c21352318aU.LIZLLL, c21352318aU.LJ);
    }
}
