package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("music_request_count")
/* renamed from: X.1Ae3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188401Ae3 {
    public static int LIZ() {
        int intValue = SettingsManager.getInstance().getIntValue("music_request_count", 50);
        if (intValue == 0) {
            return 50;
        }
        return intValue;
    }
}
