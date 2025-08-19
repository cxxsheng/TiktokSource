package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;

@SettingsKey("mall_lynx_config")
/* renamed from: X.0N5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592470N5m {
    public static final C592470N5m LIZ = new C592470N5m();
    public static Map<String, ? extends Object> LIZIZ;

    public static Map LIZ() {
        Map<String, ? extends Object> map = LIZIZ;
        if (map != null) {
            return map;
        }
        Map<String, ? extends Object> map2 = (Map) SettingsManager.getInstance().getValueSafely("mall_lynx_config", Map.class, null);
        LIZIZ = map2;
        return map2;
    }
}
