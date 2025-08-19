package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("comment_keyboard_input_icon_config_setting")
/* renamed from: X.0dZJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059500dZJ {
    public static final String[] LIZ;

    static {
        String[] strArr = {"multi", "audio", "shoot", "image", "group_chat", "at", "emoji"};
        String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("comment_keyboard_input_icon_config_setting", String[].class, strArr);
        if (strArr2 != null) {
            strArr = strArr2;
        }
        LIZ = strArr;
    }
}
