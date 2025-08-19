package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.19mT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21681419mT {
    public final C21682519me LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final ConcurrentHashMap<Integer, C21682919mi> LIZLLL;

    public C21681419mT(JSONObject json) {
        int iOptInt;
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = new C21682519me(json.optJSONArray("config_ids"), json.optInt("version", 0));
        this.LIZIZ = json.optInt("backoff_ratio", 0);
        this.LIZJ = json.optInt("max_request_frequency", 10);
        this.LIZLLL = new ConcurrentHashMap<>();
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("priorities");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("global_priority")) > 0) {
                    this.LIZLLL.put(Integer.valueOf(iOptInt), new C21682919mi(jSONObjectOptJSONObject));
                }
            }
        }
    }
}
