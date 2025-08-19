package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("correct_record_history")
/* renamed from: X.00EZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00EZ {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("correct_record_history", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
