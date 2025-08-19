package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VPS, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VPS {
    public long LIZ;
    public long LIZIZ;
    public int LIZJ;
    public JSONObject LIZLLL = new JSONObject();
    public boolean LJ;

    public final void LIZIZ(boolean z) throws JSONException {
        if (this.LJ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LIZLLL.put("account_total_duration", jCurrentTimeMillis - this.LIZ);
            this.LIZLLL.put("account_handle_duration", jCurrentTimeMillis - this.LIZIZ);
            this.LIZLLL.put("is_login", z);
        }
    }

    public final void LIZ(String str, String str2) throws JSONException {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = 0;
        this.LIZLLL = new JSONObject();
        this.LJ = false;
        this.LIZ = System.currentTimeMillis();
        JSONObject jSONObject = this.LIZLLL;
        if (str == null) {
            str = "";
        }
        jSONObject.put("enter_from", str);
        JSONObject jSONObject2 = this.LIZLLL;
        if (str2 == null) {
            str2 = "";
        }
        jSONObject2.put("enter_method", str2);
        this.LJ = true;
    }
}
