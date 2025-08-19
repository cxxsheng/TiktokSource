package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("homepage_leave_tracker_threshold")
/* renamed from: X.00zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C304400zv {
    @JvmStatic
    public static final int LIZ() {
        int intValue = 7200;
        try {
            intValue = SettingsManager.getInstance().getIntValue("homepage_leave_tracker_threshold", 7200);
            return intValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.set1.hom33", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return intValue;
        }
    }
}
