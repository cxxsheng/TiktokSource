package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.mate.experiment.MateEnableExperiment;
import java.util.Map;

@SettingsKey("mate_onboarding_enabled")
/* renamed from: X.0jdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292780jdZ {
    public static boolean LIZ() {
        if (AccountProxyService.userService().isLogin()) {
            Map<String, Integer> map = MateEnableExperiment.LIZ;
            if (MateEnableExperiment.LIZ() && SettingsManager.getInstance().getBooleanValue("mate_onboarding_enabled", true)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
