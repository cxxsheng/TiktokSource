package X;

import org.json.JSONObject;

/* renamed from: X.1G1U, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1G1U {
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILLIIL;
    public int LIZ = 10;
    public int LJ = 900;
    public int LJFF = 307200;
    public int LJI = 120;
    public int LJII = 120;
    public int LJIIIIZZ = 600;
    public int LJIIIZ = 3600;
    public int LJIIJ = 86400;
    public boolean LJIILL = true;

    public final void LIZ(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3;
        if (jSONObject != null) {
            boolean z4 = true;
            if (jSONObject.optInt("is_enable", 0) == 1) {
                z = true;
            } else {
                z = false;
            }
            this.LIZJ = z;
            if (jSONObject.optInt("is_show_order_tips", 0) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.LIZLLL = z2;
            if (jSONObject.optInt("cmcc_enable", 0) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.LIZIZ = z3;
            int iOptInt = jSONObject.optInt("server_request_interval", 900);
            this.LJ = iOptInt;
            if (iOptInt <= 0) {
                this.LJ = 900;
            }
            this.LJFF = jSONObject.optInt("remain_flow_thold", 307200);
            int iOptInt2 = jSONObject.optInt("local_query_interval", 120);
            this.LJI = iOptInt2;
            if (iOptInt2 <= 0) {
                this.LJI = 120;
            }
            int iOptInt3 = jSONObject.optInt("server_update_interval", 120);
            this.LJII = iOptInt3;
            if (iOptInt3 <= 0) {
                this.LJII = 120;
            }
            int iOptInt4 = jSONObject.optInt("last_request_interval", 3600);
            this.LJIIIZ = iOptInt4;
            if (iOptInt4 <= 0) {
                this.LJIIIZ = 3600;
            }
            int iOptInt5 = jSONObject.optInt("cmcc_request_interval_low_threshold", 600);
            this.LJIIIIZZ = iOptInt5;
            if (iOptInt5 <= 0) {
                this.LJIIIIZZ = 600;
            }
            int iOptInt6 = jSONObject.optInt("remain_flow_threshold_cmcc", 10);
            this.LIZ = iOptInt6;
            if (iOptInt6 <= 0) {
                this.LIZ = 10;
            }
            if (jSONObject.optInt("is_enable_upload_flow", 0) != 1) {
                z4 = false;
            }
            this.LJIIJJI = z4;
            this.LJIIL = jSONObject.optString("cmcc_request_url");
            this.LJIILIIL = jSONObject.optString("telecom_request_url");
            this.LJIILJJIL = jSONObject.optBoolean("enable_get_host_address_opt", false);
        }
    }
}
