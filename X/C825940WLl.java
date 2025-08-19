package X;

import android.text.TextUtils;
import com.bytedance.bdturing.EventReport;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WLl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C825940WLl implements C0WJB {
    public final /* synthetic */ C0WJB a;
    public final /* synthetic */ C0WK6 b;
    public final /* synthetic */ JSONObject c;

    @Override // X.C0WJB
    public final void LIZ(int i, JSONObject jSONObject) throws JSONException {
        this.a.LIZ(i, jSONObject);
        EventReport.LJJJJLL(i, jSONObject, this.b);
    }

    @Override // X.C0WJB
    public final void onSuccess(int i, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        EventReport.LJJJJLL(i, jSONObject, this.b);
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("notify_data")) != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("subtype"))) {
            if (C825950WLm.LIZJ == null) {
                synchronized (C825950WLm.class) {
                    if (C825950WLm.LIZJ == null) {
                        C825950WLm.LIZJ = new C825950WLm();
                    }
                }
            }
            C825950WLm c825950WLm = C825950WLm.LIZJ;
            JSONObject jSONObject2 = this.c;
            C825990WLq c825990WLq = new C825990WLq(this, i, jSONObject);
            c825950WLm.getClass();
            C825650WKi c825650WKi = C825650WKi.LIZ;
            String strLIZLLL = C825650WKi.LIZLLL("verify");
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(strLIZLLL)) {
                if (!strLIZLLL.startsWith("https://")) {
                    sb.append("https://");
                }
                sb.append(strLIZLLL);
                if (!strLIZLLL.endsWith("/")) {
                    sb.append("/");
                }
            }
            String string = sb.toString();
            if (TextUtils.isEmpty(string)) {
                c825990WLq.LIZ(3, "");
                return;
            }
            c825950WLm.LIZ = 0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(string);
            sb2.append("combined_verify/notify");
            c825950WLm.LIZIZ(StringBuilderCache.release(sb2), C01ZZ.LIZ(jSONObject2), C01ZZ.LIZ(jSONObjectOptJSONObject), c825990WLq);
            return;
        }
        this.a.onSuccess(i, jSONObject);
    }

    public C825940WLl(C0WJB c0wjb, C0WK6 c0wk6, JSONObject jSONObject) {
        this.a = c0wjb;
        this.b = c0wk6;
        this.c = jSONObject;
    }
}
