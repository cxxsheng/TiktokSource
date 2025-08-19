package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_ai_name_suffix")
/* renamed from: X.000J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C000J {
    public static final String LIZ;

    static {
        String str = "的AI分身";
        String stringValue = SettingsManager.getInstance().getStringValue("im_ai_name_suffix", "的AI分身");
        if (stringValue != null) {
            str = stringValue;
        }
        LIZ = str;
    }
}
