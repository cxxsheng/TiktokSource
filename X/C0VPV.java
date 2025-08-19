package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VPV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VPV {
    public long LIZ;
    public long LIZIZ;
    public JSONObject LIZJ = new JSONObject();
    public boolean LIZLLL;

    public final void LIZ(boolean z) throws JSONException {
        if (this.LIZLLL) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LIZJ.put("account_total_duration", jCurrentTimeMillis - this.LIZ);
            this.LIZJ.put("account_handle_duration", jCurrentTimeMillis - this.LIZIZ);
            this.LIZJ.put("is_vcd", z);
        }
    }
}
