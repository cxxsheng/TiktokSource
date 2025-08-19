package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("poi_new_container_status_opt")
/* renamed from: X.00Eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C086600Eb {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("poi_new_container_status_opt", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
