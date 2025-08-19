package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("life_use_publish_btm")
/* renamed from: X.011e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3079011e {
    public static boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.as.ab.lif26", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (1 != ABManager.getInstance().getIntValue(true, "life_use_publish_btm", 31744, 0)) {
            return false;
        }
        return true;
    }
}
