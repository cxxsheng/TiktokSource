package X;

import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13J3, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13J3 {
    public final JSONObject LIZ;

    public C13J3(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        this.LIZ = jSONObject;
        jSONObject.put("timeZone", TimeZone.getDefault().getDisplayName(false, 0));
        jSONObject.put("creationTime", j);
    }
}
