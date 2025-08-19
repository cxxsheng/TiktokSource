package X;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0wkQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796750wkQ implements InterfaceC1796760wkR<JSONObject> {
    @Override // X.InterfaceC1796760wkR
    public final Object LIZIZ(List<? extends JSONObject> input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new JSONArray((Collection) input);
    }

    @Override // X.InterfaceC1796760wkR
    public final JSONObject LIZ(JSONObject event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        return event;
    }
}
