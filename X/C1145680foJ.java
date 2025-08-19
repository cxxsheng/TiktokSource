package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0foJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145680foJ implements InterfaceC1145690foK {
    @Override // X.InterfaceC1145690foK
    public final void LIZ(int i, String dataMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(dataMsg, "dataMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("err_code", i);
        jSONObject.put("err_message", dataMsg);
        C639802Uv.LIZ(null, 1, "success", jSONObject);
    }
}
