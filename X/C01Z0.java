package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01Z0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Z0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map map, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
    }
}
