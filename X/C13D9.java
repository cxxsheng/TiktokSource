package X;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.13D9, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13D9 implements InterfaceC1796760wkR<Object> {
    @Override // X.InterfaceC1796760wkR
    public final Object LIZIZ(List<? extends Object> input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new JSONArray((Collection) input);
    }

    @Override // X.InterfaceC1796760wkR
    public final Object LIZ(JSONObject event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        String strLIZ = C13DH.LIZ(event, jSONObject);
        if (strLIZ != null) {
            return event.opt(strLIZ);
        }
        return null;
    }
}
