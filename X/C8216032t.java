package X;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.032t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8216032t extends AbstractC8217032u {
    public final Map<String, String> LIZIZ = new HashMap();

    public C8216032t(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString)) {
                ((HashMap) this.LIZIZ).put(next, strOptString);
            }
        }
    }
}
