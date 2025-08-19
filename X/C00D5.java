package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("sidebar_notice_app_unread_count")
/* renamed from: X.00D5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00D5 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("sidebar_notice_app_unread_count", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
