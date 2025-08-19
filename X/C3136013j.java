package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

@ABKey("not_see_him_feed_filter_config")
/* renamed from: X.013j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3136013j {

    @Group(isDefault = true, value = "线上样式")
    public static final Map<String, List<String>> LIZ;
    public static final Map<String, List<String>> LIZIZ;

    static {
        Map<String, List<String>> mapEmptyMap = MapsKt__MapsKt.emptyMap();
        LIZ = mapEmptyMap;
        Map<String, List<String>> map = (Map) ABManager.getInstance().getValueSafely(true, "not_see_him_feed_filter_config", 31744, Map.class, mapEmptyMap);
        if (map != null) {
            mapEmptyMap = map;
        }
        LIZIZ = mapEmptyMap;
    }
}
