package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_enterprise_clonex_settings")
/* renamed from: X.00DG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00DG {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (SettingsManager.getInstance().getIntValue("im_enterprise_clonex_settings", 0) == 0) {
            z = true;
        }
        LIZ = z;
    }
}
