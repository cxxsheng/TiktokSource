package X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476280IfH {
    public final boolean LIZ;
    public final String LIZIZ;
    public List<String> LIZJ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("need_complete_info", this.LIZ);
        List<String> list = this.LIZJ;
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("msg_ids", jSONArray);
        }
        jSONObject.put("subscribe_request_from", this.LIZIZ);
        return jSONObject;
    }

    public C476280IfH(boolean z, String subscriberequestfrom) {
        Intrinsics.checkNotNullParameter(subscriberequestfrom, "subscriberequestfrom");
        this.LIZ = z;
        this.LIZIZ = subscriberequestfrom;
    }
}
