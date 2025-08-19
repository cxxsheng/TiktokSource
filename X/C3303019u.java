package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_network_monitor_config")
/* renamed from: X.019u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3303019u {

    @Group(isDefault = true, value = "默认综搜打开")
    public static final Map<String, Boolean> LIZ;
    public static final Map<String, Boolean> LIZIZ;

    static {
        Map<String, Boolean> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("general", Boolean.TRUE));
        LIZ = mapMutableMapOf;
        LIZIZ = (Map) ABManager.getInstance().getValueSafely(true, "search_network_monitor_config", 31744, Map.class, mapMutableMapOf);
    }

    public static boolean LIZ(String str) {
        Map<String, Boolean> map;
        if (str == null || str.length() == 0 || (map = LIZIZ) == null) {
            return false;
        }
        return Intrinsics.areEqual(map.get(str), Boolean.TRUE);
    }
}
