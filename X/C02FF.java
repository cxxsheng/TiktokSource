package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.ss.android.ugc.aweme.school.experiment.SchoolSafeABManager;

@NoCache
@ABKey("school_story_enabled")
/* renamed from: X.02FF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FF {
    public static boolean LIZ() {
        if (SettingsManager.getInstance().getBooleanValue("school_config_reading_downgrade", false)) {
            if (!ABManager.getInstance().getBooleanValue(false, "school_story_enabled", 31744, false)) {
                return false;
            }
            return true;
        }
        if (SchoolSafeABManager.LIZ) {
            return false;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigRepoLancet_getBooleanValue(C02F2.INSTANCE, "school_story_enabled", false);
    }
}
