package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("feed_crash_custom_data_setting")
/* renamed from: X.00Er, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C088200Er {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("feed_crash_custom_data_setting", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
