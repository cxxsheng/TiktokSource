package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.map.MapConfig;

@SettingsKey("nearby_base_map_config_settings")
/* renamed from: X.0UYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778340UYj {
    public static final MapConfig LIZ;

    static {
        MapConfig mapConfig = new MapConfig(false, false);
        MapConfig mapConfig2 = (MapConfig) SettingsManager.getInstance().getValueSafely("nearby_base_map_config_settings", MapConfig.class, mapConfig);
        if (mapConfig2 != null) {
            mapConfig = mapConfig2;
        }
        LIZ = mapConfig;
    }
}
