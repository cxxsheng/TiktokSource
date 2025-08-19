package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("stranger_notice_opt")
/* renamed from: X.0uZ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712860uZ7 {
    public static boolean LIZ() {
        if (SettingsManager.getInstance().getIntValue("stranger_notice_opt", 0) != 0) {
            return false;
        }
        return true;
    }
}
