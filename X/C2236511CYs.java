package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("mute_aweme_remind_translation_enable")
/* renamed from: X.1CYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236511CYs {
    public static final C2236511CYs LIZ = new C2236511CYs();

    public static boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("mute_aweme_remind_translation_enable", true);
    }
}
