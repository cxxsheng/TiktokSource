package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_flame_dismiss_sender_self")
/* renamed from: X.0MbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575770MbM {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("im_flame_dismiss_sender_self", 1);

    public static boolean LIZ() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
