package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ih4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477390Ih4 {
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
        jSONObject.put("open_ids", jSONArray);
        jSONObject.put("client_key", this.LIZIZ);
        return jSONObject;
    }

    public C477390Ih4(List<String> openids, String clientkey) {
        Intrinsics.checkNotNullParameter(openids, "openids");
        Intrinsics.checkNotNullParameter(clientkey, "clientkey");
        this.LIZ = openids;
        this.LIZIZ = clientkey;
    }
}
