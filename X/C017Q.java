package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("hybrid_sec_route_monitor_switch")
/* renamed from: X.017Q, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017Q {
    public static final C017Q LIZ = new C017Q();

    public static boolean LIZ() {
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("hybrid_sec_route_monitor_switch", false);
            return booleanValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.set1.hyb45", "ena", "java/lang/Throwable", ProfileManager.VERSION);
            return booleanValue;
        }
    }
}
