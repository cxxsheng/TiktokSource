package X;

import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.verify.TwiceVerifyService;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C825500WJt implements InterfaceC825530WJw {
    public final /* synthetic */ AbstractC825440WJn LIZ;
    public final /* synthetic */ C0WJB LIZIZ;
    public final /* synthetic */ TwiceVerifyService LIZJ;

    public final void LIZIZ() throws JSONException {
        this.LIZJ.setOnVerify(false);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        C01ZZ.LIZIZ("subtype", this.LIZ.LJIIIIZZ(), jSONObject2);
        C01ZZ.LIZIZ("notify_data", jSONObject2, jSONObject);
        EventReport.LJJJJJ(true, null, this.LIZ);
        this.LIZIZ.onSuccess(0, null);
    }

    public final void LIZ(int i, String str) {
        this.LIZJ.setOnVerify(false);
        JSONObject jSONObject = new JSONObject();
        C01ZZ.LIZIZ("code", Integer.valueOf(i), jSONObject);
        C01ZZ.LIZIZ("message", str, jSONObject);
        EventReport.LJJJJJ(false, jSONObject, this.LIZ);
        this.LIZIZ.LIZ(i, null);
    }

    public C825500WJt(TwiceVerifyService twiceVerifyService, AbstractC825440WJn abstractC825440WJn, C0WJB c0wjb) {
        this.LIZJ = twiceVerifyService;
        this.LIZ = abstractC825440WJn;
        this.LIZIZ = c0wjb;
    }
}
