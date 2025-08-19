package X;

import com.bytedance.iesgurd.IESGurdUpdatePriority;
import com.bytedance.iesgurd.core.ReqType;
import org.json.JSONObject;

/* renamed from: X.0qaL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1559860qaL {
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public C1559740qa9 LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;
    public ReqType LIZ = ReqType.NORMAL;
    public String LJII = "";
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";

    public final void LIZ() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("api_version", this.LJI);
        jSONObject.put("http_status", this.LIZIZ);
        jSONObject.put("err_msg", this.LJ);
        jSONObject.put("req_type", this.LIZ.getType());
        jSONObject.put("is_intercept", this.LIZJ);
        jSONObject.put("err_code", this.LIZLLL);
        jSONObject.put("x_tlb_probe", this.LJIIJJI);
        String str = this.LJFF;
        if (str != null && str.length() != 0) {
            jSONObject.put("x_tt_logid", this.LJFF);
        }
        if (this.LJII.length() > 0) {
            jSONObject.put("access_key", this.LJII);
        }
        if (this.LJIIIIZZ.length() > 0) {
            jSONObject.put("channels", this.LJIIIIZZ);
        }
        if (this.LJIIIZ.length() > 0) {
            jSONObject.put("group_name", this.LJIIIZ);
        }
        if (this.LJIIL) {
            jSONObject.put("is_retry", 1);
        }
        C1559740qa9 c1559740qa9 = this.LJIIJ;
        if (c1559740qa9 != null) {
            jSONObject.put("lazy_model", c1559740qa9.LJIIIZ);
            IESGurdUpdatePriority iESGurdUpdatePriority = c1559740qa9.LJIIJ;
            if (iESGurdUpdatePriority != IESGurdUpdatePriority.MIDDLE) {
                jSONObject.put("download_priority", iESGurdUpdatePriority);
            }
            if (c1559740qa9.LJFF.length() > 0) {
                jSONObject.put("tag", c1559740qa9.LJFF);
            }
        }
        C1559850qaK.LIZJ("geckosdk_query_pkgs", jSONObject);
    }
}
