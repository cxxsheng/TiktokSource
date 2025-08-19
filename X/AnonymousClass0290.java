package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0290, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0290 {
    public static boolean LIZ() {
        try {
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "locallife_dsl_cell_type");
            if (num != null) {
                if (1 == num.intValue()) {
                    return true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.liv711", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }
}
