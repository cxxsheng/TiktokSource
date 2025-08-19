package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I5Q, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I5Q extends C0I4R {
    public boolean LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public String LJII;

    @Override // X.C0I4R
    public final String LIZ() {
        return "mobile_wifi_switch_event";
    }

    @Override // X.C0I4R
    public final int LIZJ() {
        return C0I50.LIZ().LIZ().LIZJ.LIZJ;
    }

    @Override // X.C0I4R
    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("wifi_to_cellular_result", this.LIZIZ);
        jSONObject.put("cellular_to_wifi_result", this.LIZJ);
        jSONObject.put("errorMsg", this.LIZLLL);
        jSONObject.put("start_switch_cellular_timestamp", this.LJ);
        jSONObject.put("finish_switch_cellular_timestamp", this.LJFF);
        jSONObject.put("release_cellular_timestamp", this.LJI);
        long j = this.LJFF;
        long j2 = this.LJ;
        long j3 = j - j2;
        long j4 = this.LJI;
        long j5 = j4 - j2;
        long j6 = j4 - j;
        if (j3 < 0) {
            j3 = -1;
        }
        jSONObject.put("wifi_switch_cellular_duration", j3);
        if (j6 < 0) {
            j6 = -1;
        }
        jSONObject.put("network_duration", j6);
        if (j5 < 0) {
            j5 = -1;
        }
        jSONObject.put("duration", j5);
        jSONObject.put("cdid", this.LJII);
        return jSONObject;
    }
}
