package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("comment_preload_test_setting")
/* renamed from: X.00Ej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C087400Ej {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("comment_preload_test_setting", 0) == 1) {
            z = true;
        }
        LIZ = z;
    }
}
