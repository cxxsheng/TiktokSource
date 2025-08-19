package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;

/* renamed from: X.01Kb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C357001Kb {
    public static final boolean LIZ;

    static {
        boolean booleanValue = false;
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            booleanValue = true;
            if (SettingsManager.getInstance().getIntValue("mix_permission", 0) != 1) {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "is_show_video_mix", 31744, true);
            }
        }
        LIZ = booleanValue;
    }
}
