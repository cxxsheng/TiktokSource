package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("skylight_show_mob_opt_2")
/* renamed from: X.00pY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C240100pY {
    public static final boolean LIZ;

    static {
        boolean z = false;
        try {
            if (SettingsManager.getInstance().getIntValue("skylight_show_mob_opt_2", 1) == 1) {
                z = true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.HComponentShowMobOpt2", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = z;
    }
}
