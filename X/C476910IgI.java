package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476910IgI {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", this.LIZ);
        List<String> list = this.LIZIZ;
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("paths", jSONArray);
        jSONObject.put("origin", this.LIZJ);
        return jSONObject;
    }

    public C476910IgI(String appId, List<String> paths, String origin) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = appId;
        this.LIZIZ = paths;
        this.LIZJ = origin;
    }
}
