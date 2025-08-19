package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_life_service_default_placeholder")
/* renamed from: X.000H, reason: invalid class name */
/* loaded from: classes.dex */
public final class C000H {
    public static final String LIZ;

    static {
        String str = "搜索感兴趣的团购";
        String str2 = (String) SettingsManager.getInstance().getValueSafely("search_life_service_default_placeholder", String.class, "搜索感兴趣的团购");
        if (str2 != null) {
            str = str2;
        }
        LIZ = str;
    }
}
