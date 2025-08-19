package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0V3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795760V3j {
    public long LIZ;
    public long LIZIZ;
    public JSONObject LIZJ = new JSONObject();
    public boolean LIZLLL;

    public final void LIZIZ() {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = new JSONObject();
        this.LIZLLL = false;
    }

    public final void LIZJ() {
        if (this.LIZLLL) {
            this.LIZJ.put("network_duration", System.currentTimeMillis() - this.LIZIZ);
        }
    }

    public final void LIZ(String str) throws JSONException {
        LIZIZ();
        this.LIZ = System.currentTimeMillis();
        JSONObject jSONObject = this.LIZJ;
        if (str == null) {
            str = "";
        }
        jSONObject.put("enter_from", str);
        this.LIZLLL = true;
    }

    public final void LIZLLL(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!this.LIZLLL) {
            return;
        }
        this.LIZJ.put("total_duration", System.currentTimeMillis() - this.LIZ);
        C795680V3b.LIZ(eventName, this.LIZJ);
    }
}
