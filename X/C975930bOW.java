package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("groupon_feed_new_user_mock")
/* renamed from: X.0bOW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975930bOW {
    public static final boolean LIZ;
    public static final String LIZIZ;

    static {
        boolean z;
        String str;
        if (SettingsManager.getInstance().getIntValue("groupon_feed_new_user_mock", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (SettingsManager.getInstance().getIntValue("groupon_feed_new_user_mock", 0) == 1) {
            str = "life_new_user_with_rollback_uid_newdiscount";
        } else {
            str = null;
        }
        LIZIZ = str;
    }
}
