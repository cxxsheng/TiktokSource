package X;

import android.app.Activity;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WKl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C825680WKl implements InterfaceC825730WKq {
    public final /* synthetic */ Activity LIZ;
    public final /* synthetic */ C0WJB LIZIZ;
    public final /* synthetic */ AbstractC825440WJn LIZJ;
    public final /* synthetic */ C825670WKk LIZLLL;

    public final void LIZ() {
        C0WJB c0wjb = new C0WJB() { // from class: X.0WKm
            @Override // X.C0WJB
            public final void onSuccess(int i, JSONObject jSONObject) {
                this.a.LIZIZ.onSuccess(i, jSONObject);
            }

            @Override // X.C0WJB
            public final void LIZ(int i, JSONObject jSONObject) throws JSONException {
                if (i == 10 && jSONObject != null && !TextUtils.isEmpty(jSONObject.optString("decision"))) {
                    String strOptString = jSONObject.optString("decision");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("query");
                    C825680WKl c825680WKl = this.a;
                    c825680WKl.LIZLLL.LJIIIZ(c825680WKl.LIZ, strOptString, c825680WKl.LIZIZ, jSONObjectOptJSONObject);
                    return;
                }
                this.a.LIZIZ.LIZ(i, jSONObject);
            }
        };
        C825670WKk c825670WKk = this.LIZLLL;
        Activity activity = this.LIZ;
        AbstractC825440WJn abstractC825440WJn = this.LIZJ;
        c825670WKk.getClass();
        if (abstractC825440WJn.LJFF) {
            c825670WKk.LJI(activity, abstractC825440WJn, c0wjb);
        } else {
            c825670WKk.LJ(abstractC825440WJn, c0wjb);
        }
    }

    public C825680WKl(C825670WKk c825670WKk, Activity activity, C0WJB c0wjb, AbstractC825440WJn abstractC825440WJn) {
        this.LIZLLL = c825670WKk;
        this.LIZ = activity;
        this.LIZIZ = c0wjb;
        this.LIZJ = abstractC825440WJn;
    }
}
