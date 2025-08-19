package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_multi_column_divider")
/* renamed from: X.00Ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C086700Ec {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("search_multi_column_divider", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
