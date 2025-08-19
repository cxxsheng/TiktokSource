package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_widget_mob_opt_exp")
/* renamed from: X.00on, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C235400on {
    public static boolean LIZ() {
        try {
            if (SettingsManager.getInstance().getIntValue("im_widget_mob_opt_exp", 1) == 1) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.imw2", "isena", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
