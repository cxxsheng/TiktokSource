package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("local_life_shelf_stream_auto")
/* renamed from: X.00pR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C239400pR {
    @JvmStatic
    public static final boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv410", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "local_life_shelf_stream_auto", 31744, 0) != 1) {
            return false;
        }
        return true;
    }
}
