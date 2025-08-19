package X;

import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.14Sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractC20310814Sp implements C1GZK {
    public final Map<String, String> a;

    public final JSONObject LIZ() {
        Map<String, String> map = this.a;
        if (map != null && !map.isEmpty()) {
            return new JSONObject(this.a);
        }
        return new JSONObject();
    }

    public AbstractC20310814Sp(Map<String, String> map) {
        this.a = map;
    }
}
