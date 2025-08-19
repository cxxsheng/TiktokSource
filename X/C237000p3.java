package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("search_fluency_limit")
/* renamed from: X.00p3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C237000p3 {
    public static final int LIZ;

    static {
        int intValue = 0;
        try {
            intValue = SettingsManager.getInstance().getIntValue("search_fluency_limit", 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.mon.ex.FluencyReportSetting", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }
}
