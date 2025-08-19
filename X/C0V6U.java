package X;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0V6U, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V6U {
    public long LIZ;
    public long LIZIZ;
    public boolean LIZLLL;
    public JSONObject LIZJ = new JSONObject();
    public String LJ = "";

    public final void LIZ() {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = new JSONObject();
        this.LIZLLL = false;
        this.LJ = "";
        this.LIZ = System.currentTimeMillis();
        this.LIZLLL = true;
    }

    public final void LIZIZ() throws JSONException {
        if (this.LIZLLL) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LIZJ.put("account_total_duration", jCurrentTimeMillis - this.LIZ);
            this.LIZJ.put("account_handle_duration", jCurrentTimeMillis - this.LIZIZ);
        }
    }

    public final void LIZJ(boolean z) throws JSONException {
        if (!this.LIZLLL) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZJ.put("total_duration", jCurrentTimeMillis - this.LIZ);
        this.LIZJ.put("handle_duration", jCurrentTimeMillis - this.LIZIZ);
        this.LIZJ.put("is_first_login", z);
        if (!TextUtils.isEmpty(this.LJ)) {
            this.LIZJ.put("platform", this.LJ);
        }
        C795680V3b.LIZ("login_success_monitor", this.LIZJ);
        this.LIZLLL = false;
    }
}
