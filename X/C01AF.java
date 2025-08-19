package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("teen_enable_new_alert_manager")
/* renamed from: X.01AF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01AF {
    @JvmStatic
    public static final int LIZ() {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "teen_enable_new_alert_manager", 31744, 0);
            return intValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.ex.tee71", "res", "java/lang/Exception", ProfileManager.VERSION);
            return intValue;
        }
    }
}
