package X;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.13DG, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13DG implements InterfaceC1796760wkR<JSONArray> {
    @Override // X.InterfaceC1796760wkR
    public final Object LIZIZ(List<? extends JSONArray> input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new JSONArray((Collection) input);
    }

    @Override // X.InterfaceC1796760wkR
    public final JSONArray LIZ(JSONObject event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        String strLIZ = C13DH.LIZ(event, jSONObject);
        if (strLIZ != null) {
            Object objOpt = event.opt(strLIZ);
            Object objOpt2 = event.opt("timestamp_ms");
            if (objOpt != null && objOpt2 != null) {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(objOpt);
                jSONArray.put(objOpt2);
                return jSONArray;
            }
            return null;
        }
        return null;
    }
}
