package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("im_replace_emojipanel_icon_setting")
/* renamed from: X.010q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3065010q {
    @JvmStatic
    public static final boolean LIZ() {
        if (SettingsManager.getInstance().getIntValue("im_replace_emojipanel_icon_setting", 1) == 1) {
            return true;
        }
        return false;
    }
}
