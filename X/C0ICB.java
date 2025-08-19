package X;

import com.GlobalProxyLancet;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ICB, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0ICB {
    public final String LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Integer LJFF;
    public final Long LJI;

    public final String toString() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ());
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C0ICE.LJ("id", this.LIZ, jSONObject);
        C0ICE.LJ("req_id", this.LIZIZ, jSONObject);
        C0ICE.LJ("is_track_limited", this.LIZJ, jSONObject);
        C0ICE.LJ("take_ms", this.LIZLLL, jSONObject);
        C0ICE.LJ("time", this.LJ, jSONObject);
        C0ICE.LJ("query_times", this.LJFF, jSONObject);
        C0ICE.LJ("hw_id_version_code", this.LJI, jSONObject);
        return jSONObject;
    }

    public C0ICB(String str, String str2, Boolean bool, Long l, Long l2, Integer num, Long l3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
        this.LIZLLL = l;
        this.LJ = l2;
        this.LJFF = num;
        this.LJI = l3;
    }
}
