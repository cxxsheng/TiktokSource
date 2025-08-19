package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("listen_aweme_sky_light_show_strategy")
/* renamed from: X.13tv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20198813tv {
    public static final C20198913tw LIZ = new C20198913tw();

    public static C20198913tw LIZ() {
        C20198913tw c20198913tw = (C20198913tw) SettingsManager.getInstance().getValueSafely("listen_aweme_sky_light_show_strategy", C20198913tw.class, null);
        if (c20198913tw == null) {
            return LIZ;
        }
        return c20198913tw;
    }
}
