package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

@SettingsKey("enter_home_popview_splash_ad_task_timeout")
/* renamed from: X.00hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C191300hg {
    public static final int LIZ;

    static {
        int intValue = UserPublishActiveness.INVALID_VALUE;
        try {
            intValue = SettingsManager.getInstance().getIntValue("enter_home_popview_splash_ad_task_timeout", UserPublishActiveness.INVALID_VALUE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.gui1.EnterHomeSplashAdTaskTimeoutSettings", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }
}
