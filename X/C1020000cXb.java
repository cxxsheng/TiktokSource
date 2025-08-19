package X;

import com.bytedance.android.btm.api.util.BtmExtKt;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0cXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020000cXb {
    public static final Map<String, Object> LIZ(Object obj) {
        if (obj instanceof String) {
            JSONObject jSONObjectLIZIZ = C20665315my.LIZIZ((String) obj);
            if (jSONObjectLIZIZ == null) {
                return null;
            }
            return BtmExtKt.toMap(jSONObjectLIZIZ);
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        return (Map) obj;
    }
}
