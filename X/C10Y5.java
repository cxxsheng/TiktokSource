package X;

import com.bytedance.ies.abmock.SettingsManager;

/* renamed from: X.10Y5, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10Y5 {
    public static final C10Y5 LIZ = new C10Y5();

    public final int LIZ() {
        return SettingsManager.getInstance().getIntValue("story_24_tab_bubble_time_interval", 600);
    }

    public final C10Z6 LIZIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C10Z6 c10z6 = C10Y6.LIZ;
        C10Z6 c10z62 = (C10Z6) settingsManager.getValueSafely("not_mate_can_see_popover_config", C10Z6.class, c10z6);
        if (c10z62 != null) {
            return c10z62;
        }
        return c10z6;
    }
}
