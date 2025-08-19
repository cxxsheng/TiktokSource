package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("nearby_show_location_dialog")
/* renamed from: X.00lB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C213000lB {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("nearby_show_location_dialog", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
