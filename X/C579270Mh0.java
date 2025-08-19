package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_chatroom_right_icon_ui_fix")
/* renamed from: X.0Mh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579270Mh0 {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("im_chatroom_right_icon_ui_fix", 0);

    public static boolean LIZ() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
