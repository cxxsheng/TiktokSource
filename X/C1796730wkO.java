package X;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0wkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796730wkO implements InterfaceC1796760wkR<JSONArray> {
    @Override // X.InterfaceC1796760wkR
    public final Object LIZIZ(List<? extends JSONArray> input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new JSONArray((Collection) input);
    }

    @Override // X.InterfaceC1796760wkR
    public final JSONArray LIZ(JSONObject event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("param_a");
        String strOptString2 = jSONObject.optString("param_b");
        if (strOptString == null || strOptString2 == null) {
            return null;
        }
        Object objOpt = event.opt(strOptString);
        Object objOpt2 = event.opt(strOptString2);
        if (objOpt == null || objOpt2 == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(objOpt);
        jSONArray.put(objOpt2);
        return jSONArray;
    }
}
