package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("groupon_feed_delay_show_enable_new")
/* renamed from: X.00lC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C213100lC {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("groupon_feed_delay_show_enable_new", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
