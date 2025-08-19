package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_privacy_setting_check")
/* renamed from: X.00if, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C197400if {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        int intValue;
        boolean z = true;
        try {
            intValue = SettingsManager.getInstance().getIntValue("im_privacy_setting_check", 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMPrivacySettingCheck", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            intValue = 1;
        }
        LIZ = intValue;
        if (intValue <= 0) {
            z = false;
        }
        LIZIZ = z;
    }
}
