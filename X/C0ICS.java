package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.oaid.Oaid;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ICS, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0ICS {
    public final String LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Integer LJFF;
    public final Long LJI;

    public final String toString() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZIZ());
    }

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Oaid.LIZLLL("id", this.LIZ, jSONObject);
        Oaid.LIZLLL("req_id", this.LIZIZ, jSONObject);
        Oaid.LIZLLL("is_track_limited", this.LIZJ, jSONObject);
        Oaid.LIZLLL("take_ms", this.LIZLLL, jSONObject);
        Oaid.LIZLLL("time", this.LJ, jSONObject);
        Oaid.LIZLLL("query_times", this.LJFF, jSONObject);
        Oaid.LIZLLL("hw_id_version_code", this.LJI, jSONObject);
        return jSONObject;
    }

    public static C0ICS LIZ(String str) {
        Boolean boolValueOf;
        Long lValueOf;
        Long lValueOf2;
        Integer numValueOf;
        Long lValueOf3;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("id", null);
            String strOptString2 = jSONObject.optString("req_id", null);
            if (jSONObject.has("is_track_limited")) {
                boolValueOf = Boolean.valueOf(jSONObject.optBoolean("is_track_limited"));
            } else {
                boolValueOf = null;
            }
            if (jSONObject.has("take_ms")) {
                lValueOf = Long.valueOf(jSONObject.optLong("take_ms", -1L));
            } else {
                lValueOf = null;
            }
            if (jSONObject.has("time")) {
                lValueOf2 = Long.valueOf(jSONObject.optLong("time", -1L));
            } else {
                lValueOf2 = null;
            }
            if (jSONObject.has("query_times")) {
                numValueOf = Integer.valueOf(jSONObject.optInt("query_times", -1));
            } else {
                numValueOf = null;
            }
            if (jSONObject.has("hw_id_version_code")) {
                lValueOf3 = Long.valueOf(jSONObject.optLong("hw_id_version_code", -1L));
            } else {
                lValueOf3 = null;
            }
            return new C0ICS(strOptString, strOptString2, boolValueOf, lValueOf, lValueOf2, numValueOf, lValueOf3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.oaid.OaidModel", "c", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public C0ICS(String str, String str2, Boolean bool, Long l, Long l2, Integer num, Long l3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
        this.LIZLLL = l;
        this.LJ = l2;
        this.LJFF = num;
        this.LJI = l3;
    }
}
