package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.Map;

@ABKey("gateway_traffic_experiment_opt")
/* renamed from: X.0145, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0145 {
    public static final Map<String, Object> LIZ;

    static {
        Map<String, Object> map = (Map) ABManager.getInstance().getValueSafely(true, "gateway_traffic_experiment_opt", 31744, Map.class, null);
        if (map == null) {
            map = null;
        }
        LIZ = map;
    }
}
