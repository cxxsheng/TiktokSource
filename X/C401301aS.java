package X;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01aS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C401301aS {
    public static final void LIZ(HashMap map, JSONObject jSONObject) throws JSONException {
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.putOpt(str, value);
                }
            }
        }
    }
}
