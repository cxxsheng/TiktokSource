package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("xr_rtc_run_on_process_handler")
/* renamed from: X.00zj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C303200zj {
    public static boolean LIZ() {
        Integer numValueOf;
        try {
            numValueOf = Integer.valueOf(SettingsManager.getInstance().getIntValue("xr_rtc_run_on_process_handler", 1));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.im.set1.rtc7", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            numValueOf = 1;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return true;
        }
        return false;
    }
}
