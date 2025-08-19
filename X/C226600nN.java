package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_continues_chat_double_check")
/* renamed from: X.00nN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C226600nN {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("im_continues_chat_double_check", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
