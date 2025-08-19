package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IRT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IRT extends C0IRM {
    public String LJ = "";

    @Override // X.C0IRM
    public final JSONObject LIZLLL() throws JSONException {
        JSONObject jSONObjectLIZLLL = super.LIZLLL();
        jSONObjectLIZLLL.putOpt("sessionId", this.LJ);
        return jSONObjectLIZLLL;
    }

    @Override // X.C0IRM
    public final void LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        super.LIZ(json);
        Object objOpt = json.opt("sessionId");
        if (objOpt != null && (objOpt instanceof String)) {
            this.LJ = (String) objOpt;
        }
    }
}
