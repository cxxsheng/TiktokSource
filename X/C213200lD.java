package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("groupon_feed_new_fmp_settings")
/* renamed from: X.00lD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C213200lD {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("groupon_feed_new_fmp_settings", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
