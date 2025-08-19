package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("exp_new_container_status_opt")
/* renamed from: X.00Ea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C086500Ea {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (SettingsManager.getInstance().getIntValue("exp_new_container_status_opt", 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
