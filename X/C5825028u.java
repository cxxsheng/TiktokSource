package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.028u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5825028u {
    @JvmStatic
    public static final boolean LIZ() {
        try {
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "local_life_shelf_block_refresh");
            if (num != null) {
                if (num.intValue() == 1) {
                    return true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.liv652", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }
}
