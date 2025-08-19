package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_singelchat_aidoublename_setting")
/* renamed from: X.0LqI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559550LqI {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("im_singelchat_aidoublename_setting", 1);

    public static boolean LIZ() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
