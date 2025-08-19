package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("try_fix_search_assemble_data")
/* renamed from: X.00Cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C082400Cl {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("try_fix_search_assemble_data", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
