package X;

import com.bytedance.common.utility.StringUtils;
import org.json.JSONObject;

/* renamed from: X.0ilc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1259330ilc {
    public String LIZ;
    public long LIZIZ;

    public final int hashCode() {
        return super.hashCode();
    }

    public static C1259330ilc LIZ(JSONObject jSONObject) {
        C1259330ilc c1259330ilc = new C1259330ilc();
        c1259330ilc.LIZ = jSONObject.optString("aid", "");
        c1259330ilc.LIZIZ = jSONObject.optLong("time", 0L);
        return c1259330ilc;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C1259330ilc) && StringUtils.equal(((C1259330ilc) obj).LIZ, this.LIZ)) {
            return true;
        }
        return false;
    }
}
