package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;

@SettingsKey("ec_mall_launch_render_process_annie_proof")
/* renamed from: X.00k9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C206600k9 {
    public static Map<String, Boolean> LIZ;

    public static Map LIZ() {
        Map<String, Boolean> map = LIZ;
        if (map != null) {
            return map;
        }
        Map<String, Boolean> map2 = (Map) SettingsManager.getInstance().getValueSafely("ec_mall_launch_render_process_annie_proof", Map.class, null);
        LIZ = map2;
        return map2;
    }
}
