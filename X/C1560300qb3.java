package X;

import com.bytedance.iesgurd.core.ReqType;
import org.json.JSONObject;

/* renamed from: X.0qb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560300qb3 {
    public int LIZ;
    public int LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public ReqType LJFF = ReqType.NORMAL;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;

    public final void LIZ() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("api_version", "settings_v3");
        jSONObject.put("http_status", this.LIZ);
        jSONObject.put("err_msg", this.LIZJ);
        jSONObject.put("req_type", this.LJFF.getType());
        jSONObject.put("err_code", this.LIZIZ);
        jSONObject.put("x_tlb_probe", this.LJI);
        jSONObject.put("local_version", this.LJIIIIZZ);
        jSONObject.put("version", this.LJII);
        String str = this.LIZLLL;
        if (str != null && str.length() != 0) {
            jSONObject.put("x_tt_logid", this.LIZLLL);
        }
        if (this.LJ) {
            jSONObject.put("is_retry", 1);
        }
        C1559850qaK.LIZJ("geckosdk_query_settings", jSONObject);
    }
}
