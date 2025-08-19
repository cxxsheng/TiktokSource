package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_widget_style_v2_red_dot_settings")
/* renamed from: X.0USx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776920USx {
    public static final C776910USw LIZ;

    static {
        C776910USw c776910USw = new C776910USw(2, 14);
        C776910USw c776910USw2 = (C776910USw) SettingsManager.getInstance().getValueSafely("search_widget_style_v2_red_dot_settings", C776910USw.class, c776910USw);
        if (c776910USw2 != null) {
            c776910USw = c776910USw2;
        }
        LIZ = c776910USw;
    }
}
