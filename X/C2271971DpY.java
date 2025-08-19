package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DpY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271971DpY {
    public static final JSONObject LIZ(int i, String vsSessionId, String labLuckPigObj) throws JSONException {
        Intrinsics.checkNotNullParameter(vsSessionId, "vsSessionId");
        Intrinsics.checkNotNullParameter(labLuckPigObj, "labLuckPigObj");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("index", i);
        jSONObject.put("vs_session_id", vsSessionId);
        jSONObject.put("lab_luckypig_obj", labLuckPigObj);
        return jSONObject;
    }
}
