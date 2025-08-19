package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_check_live_module")
/* renamed from: X.00ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C211700ky {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!SettingsManager.getInstance().getBooleanValue("enable_check_live_module", true)) {
            z = false;
        }
        LIZ = z;
    }
}
