package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("local_life_shelf_block_refresh")
/* renamed from: X.010K, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010K {
    @JvmStatic
    public static final boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv652", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "local_life_shelf_block_refresh", 31744, 0) != 1) {
            return false;
        }
        return true;
    }
}
