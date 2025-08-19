package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("exp_collect_feed")
/* renamed from: X.00pJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C238600pJ {
    @JvmStatic
    public static final boolean LIZ() {
        try {
            if (ABManager.getInstance().getIntValue(true, "exp_collect_feed", 31744, 1) != 2) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.p.fee73.ex.col43", "dis2favcarviafee2api", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
