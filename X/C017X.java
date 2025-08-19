package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.LinkedHashMap;
import java.util.Map;

@ABKey("enable_add_net_quality_info_mob_list")
/* renamed from: X.017X, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017X {

    @Group
    public static final Map<String, Integer> LIZ;
    public static final Map<String, Integer> LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        Map<String, Integer> map = (Map) ABManager.getInstance().getValueSafely(true, "enable_add_net_quality_info_mob_list", 31744, Map.class, linkedHashMap);
        LIZIZ = map;
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        LIZJ = !z;
    }
}
