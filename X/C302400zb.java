package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("disable_icon_controller_opt")
/* renamed from: X.00zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C302400zb {
    @JvmStatic
    public static final boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv589", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "disable_icon_controller_opt", 31744, 1) == 1) {
            return true;
        }
        return false;
    }
}
