package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashMap;
import java.util.Map;

@SettingsKey("photos_flow_anchor_weak_icons_config_common")
/* renamed from: X.014B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C014B {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, Map<String, String>> LIZ;
    public static final Map<String, Map<String, String>> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Map] */
    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        ?? r0 = (Map) SettingsManager.getInstance().getValueSafely("photos_flow_anchor_weak_icons_config_common", Map.class, linkedHashMap);
        if (r0 != 0) {
            linkedHashMap = r0;
        }
        LIZIZ = linkedHashMap;
    }
}
