package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("multi_groupon_tab_forward_guides")
/* renamed from: X.0bZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983010bZw {
    public static final C983010bZw LIZ = new C983010bZw();

    @Group(isDefault = true)
    public static final C983000bZv LIZIZ = new C983000bZv(null, null, null, null);

    public static C983000bZv LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C983000bZv c983000bZv = LIZIZ;
        C983000bZv c983000bZv2 = (C983000bZv) settingsManager.getValueSafely("multi_groupon_tab_forward_guides", C983000bZv.class, c983000bZv);
        if (c983000bZv2 != null) {
            return c983000bZv2;
        }
        return c983000bZv;
    }
}
