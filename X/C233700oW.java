package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("live_preview_title_switch")
/* renamed from: X.00oW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C233700oW {
    public static boolean LIZ() {
        return !SettingsManager.getInstance().getBooleanValue("live_preview_title_switch", false);
    }
}
