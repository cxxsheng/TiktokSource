package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.Map;

@ABKey("nearby_c2_feed_lynx_append_query")
/* renamed from: X.013Z, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013Z {
    public static final C013Z LIZ = new C013Z();
    public static final Map<String, Object> LIZIZ;
    public static Map<String, String> LIZJ;

    static {
        Map<String, Object> map = (Map) ABManager.getInstance().getValueSafely(true, "nearby_c2_feed_lynx_append_query", 31744, Map.class, null);
        if (map == null) {
            map = null;
        }
        LIZIZ = map;
    }
}
