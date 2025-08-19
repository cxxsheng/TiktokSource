package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("live_local_life_dsl_bitmap_cache")
/* renamed from: X.00pQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C239300pQ {
    @JvmStatic
    public static final boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv587", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "live_local_life_dsl_bitmap_cache", 31744, 0) != 1) {
            return false;
        }
        return true;
    }
}
