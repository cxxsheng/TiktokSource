package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_group_aidouble_auto_reply_setting")
/* renamed from: X.00oX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C233800oX {
    public static boolean LIZ() {
        if (SettingsManager.getInstance().getIntValue("im_group_aidouble_auto_reply_setting", 1) == 1) {
            return true;
        }
        return false;
    }
}
