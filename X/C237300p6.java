package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("setting_callback_opt_ab")
/* renamed from: X.00p6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C237300p6 {
    public static final boolean LIZ;

    static {
        boolean booleanValue = false;
        try {
            if (!C2319031FjG.LJ()) {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "setting_callback_opt_ab", 31744, false);
            } else {
                booleanValue = true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.SettingCallbackOptAB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
