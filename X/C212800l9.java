package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("is_nearby_low_active_user")
/* renamed from: X.00l9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C212800l9 {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("is_nearby_low_active_user", 0) == 1) {
            z = true;
        }
        LIZ = z;
    }
}
