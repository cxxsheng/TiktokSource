package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.annotations.ConfigKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ConfigKey("xrtc_enable_pre_init_rtc_engine")
/* renamed from: X.01dQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C419701dQ {
    public static boolean LIZ() {
        try {
            if (ConfigCenter.getInstance().getIntValue("xrtc_enable_pre_init_rtc_engine", 1, true) != 1) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.xrs.ba.ab.xrt8", "enapre1inrteng", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
