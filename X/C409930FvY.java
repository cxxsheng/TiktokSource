package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0FvY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409930FvY {
    public final List<String> LIZ;
    public final String LIZIZ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        List<String> list = this.LIZ;
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("cloudPaths", jSONArray);
        jSONObject.put("action", this.LIZIZ);
        return jSONObject;
    }

    public C409930FvY(List<String> cloudPaths, String action) {
        Intrinsics.checkNotNullParameter(cloudPaths, "cloudPaths");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = cloudPaths;
        this.LIZIZ = action;
    }
}
