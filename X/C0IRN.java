package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IRN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IRN extends C0IRM {
    public String LJ = "";

    @Override // X.C0IRM
    public final JSONObject LIZLLL() throws JSONException {
        JSONObject jSONObjectLIZLLL = super.LIZLLL();
        jSONObjectLIZLLL.putOpt("date", this.LJ);
        return jSONObjectLIZLLL;
    }

    @Override // X.C0IRM
    public final void LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        super.LIZ(json);
        Object objOpt = json.opt("date");
        if (objOpt != null && (objOpt instanceof String)) {
            this.LJ = (String) objOpt;
        }
    }

    public final void LJFF(C0IRN other) {
        Intrinsics.checkNotNullParameter(other, "other");
        long j = other.LIZ;
        if (j > 0 && j < this.LIZ) {
            this.LIZ = j;
        }
        for (Map.Entry<String, Object> entry : other.LIZLLL.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Number) {
                LIZIZ(((Number) value).longValue(), entry.getKey());
            } else if (!this.LIZLLL.containsKey(entry.getKey())) {
                LIZJ(entry.getKey(), value);
            }
        }
    }
}
