package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("teen_gold_url_config")
/* renamed from: X.00ia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C196900ia {
    @JvmStatic
    public static final String LIZ() {
        try {
            String str = (String) SettingsManager.getInstance().getValueSafely("teen_gold_url_config", String.class, "sslocal://polaris?url=https%3A%2F%2Fapi.amemv.com%2Fluckycat%2Faweme_fission%2Fpage%2Fteenager_withdraw%3Fenter_from%3Dteenager_mode&hide_bar=1&bounce_disable=1&status_bar_bg_color=white&hide_back_button=0");
            if (str == null) {
                return "sslocal://polaris?url=https%3A%2F%2Fapi.amemv.com%2Fluckycat%2Faweme_fission%2Fpage%2Fteenager_withdraw%3Fenter_from%3Dteenager_mode&hide_bar=1&bounce_disable=1&status_bar_bg_color=white&hide_back_button=0";
            }
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.hos.set1.tee42", "gur", "java/lang/Exception", ProfileManager.VERSION);
            return "sslocal://polaris?url=https%3A%2F%2Fapi.amemv.com%2Fluckycat%2Faweme_fission%2Fpage%2Fteenager_withdraw%3Fenter_from%3Dteenager_mode&hide_bar=1&bounce_disable=1&status_bar_bg_color=white&hide_back_button=0";
        }
    }
}
