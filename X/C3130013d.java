package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

@SettingsKey("setting_search_disable_items")
/* renamed from: X.013d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3130013d {
    public static final C3130013d LIZ = new C3130013d();

    @Group(isDefault = true, value = "默认值")
    public static final Map<String, Object> LIZIZ;
    public static final Map<String, Object> LIZJ;

    static {
        Map<String, Object> mapEmptyMap = MapsKt__MapsKt.emptyMap();
        LIZIZ = mapEmptyMap;
        Map<String, Object> map = (Map) SettingsManager.getInstance().getValueSafely("setting_search_disable_items", Map.class, mapEmptyMap);
        if (map != null) {
            mapEmptyMap = map;
        }
        LIZJ = mapEmptyMap;
    }
}
