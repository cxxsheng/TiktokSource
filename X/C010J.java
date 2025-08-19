package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("live_life_auto_open_shelf_preload")
/* renamed from: X.010J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010J {
    @JvmStatic
    public static final boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv495", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "live_life_auto_open_shelf_preload", 31744, 0) != 1) {
            return false;
        }
        return true;
    }
}
