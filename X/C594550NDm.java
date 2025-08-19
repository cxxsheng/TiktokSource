package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("ec_mall_launch_render_process")
/* renamed from: X.0NDm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594550NDm {
    public static Map<String, Boolean> LIZ;

    public static boolean LIZ() {
        Map mapLIZLLL = LIZLLL();
        if (mapLIZLLL != null) {
            return Intrinsics.areEqual(mapLIZLLL.get("pre_render_on_idle_v1"), Boolean.TRUE);
        }
        return false;
    }

    public static boolean LIZIZ() {
        Map mapLIZLLL = LIZLLL();
        if (mapLIZLLL != null) {
            return Intrinsics.areEqual(mapLIZLLL.get("pre_render_on_idle_v2"), Boolean.TRUE);
        }
        return false;
    }

    public static boolean LIZJ() {
        Map mapLIZLLL = LIZLLL();
        if (mapLIZLLL != null) {
            return Intrinsics.areEqual(mapLIZLLL.get("pre_render_on_launch"), Boolean.TRUE);
        }
        return false;
    }

    public static Map LIZLLL() {
        Map<String, Boolean> map = LIZ;
        if (map != null) {
            return map;
        }
        Map<String, Boolean> map2 = (Map) SettingsManager.getInstance().getValueSafely("ec_mall_launch_render_process", Map.class, null);
        LIZ = map2;
        return map2;
    }
}
