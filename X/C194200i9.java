package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_skylight_hotsoon_des_margin_fix")
/* renamed from: X.00i9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C194200i9 {
    public static final int LIZ;

    static {
        int intValue = 0;
        try {
            intValue = SettingsManager.getInstance().getIntValue("im_skylight_hotsoon_des_margin_fix", 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ImSkylightHotsoonDesMarginFix", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }
}
