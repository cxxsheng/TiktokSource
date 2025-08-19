package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.028n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5818028n {
    @JvmStatic
    public static final boolean LIZ() {
        try {
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 1, "live_life_memory_leak");
            if (num != null) {
                if (num.intValue() != 1) {
                    return false;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.liv386", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return true;
    }
}
