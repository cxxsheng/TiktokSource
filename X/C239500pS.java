package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("live_life_anim_opt")
/* renamed from: X.00pS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C239500pS {
    @JvmStatic
    public static final int LIZ() {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "live_life_anim_opt", 31744, 0);
            return intValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.liv625", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            return intValue;
        }
    }
}
