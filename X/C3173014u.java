package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("tool_image_editor_sticker_max_count")
/* renamed from: X.014u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3173014u {
    @JvmStatic
    public static final int LIZ() {
        int intValue = SettingsManager.getInstance().getIntValue("tool_image_editor_sticker_max_count", 5);
        if (intValue <= 0) {
            return 5;
        }
        return intValue;
    }
}
