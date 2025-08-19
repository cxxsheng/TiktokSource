package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("gender_text_normalize_settings")
/* renamed from: X.00oP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C233000oP {
    public static boolean LIZ() {
        return SettingsManager.getInstance().getBooleanValue("gender_text_normalize_settings", true);
    }
}
