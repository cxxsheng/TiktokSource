package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0bpN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992580bpN {
    public static final JSONObject LIZ(C992570bpM c992570bpM) throws JSONException {
        Intrinsics.checkNotNullParameter(c992570bpM, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("card_id", c992570bpM.LJ);
        jSONObject.put("load_type", c992570bpM.LIZLLL);
        jSONObject.put("reuse", c992570bpM.LIZJ);
        jSONObject.put("success", c992570bpM.LIZ);
        jSONObject.put("error_code", c992570bpM.LJFF);
        jSONObject.put("error_msg", c992570bpM.LJI);
        return jSONObject;
    }

    public static final JSONObject LIZIZ(C992650bpU c992650bpU) throws JSONException {
        if (c992650bpU != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("card_id", c992650bpU.LIZIZ);
            jSONObject.put("load_type", c992650bpU.LIZJ);
            jSONObject.put("reuse", c992650bpU.LIZLLL);
            jSONObject.put("load_duration", c992650bpU.LJFF - c992650bpU.LJ);
            return jSONObject;
        }
        return null;
    }
}
