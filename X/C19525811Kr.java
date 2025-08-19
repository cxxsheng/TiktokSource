package X;

import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11Kr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19525811Kr {
    public final Set<String> LIZ;

    public C19525811Kr(JSONObject jSONObject) {
        int length;
        if (jSONObject != null) {
            jSONObject.optBoolean("can_skip_confirm");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(MiPushMessage.KEY_CONTENT);
            if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
                this.LIZ = new HashSet();
                int i = 0;
                do {
                    this.LIZ.add(jSONArrayOptJSONArray.optString(i));
                    i++;
                } while (i < length);
            }
        }
    }
}
