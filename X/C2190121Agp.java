package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("music_app_switch")
/* renamed from: X.1Agp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190121Agp {
    public static boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("music_app_switch", true);
    }
}
