package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C874160YAx {
    public final transient JSONObject LIZ = new JSONObject();

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObjectAnyToJsonObject = C1192580h1x.LIZIZ.anyToJsonObject(this, null);
        Iterator<String> itKeys = this.LIZ.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObjectAnyToJsonObject.put(next, this.LIZ.opt(next));
        }
        return jSONObjectAnyToJsonObject;
    }
}
