package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.028t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5824028t {
    @JvmStatic
    public static final boolean LIZ() {
        try {
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "live_life_auto_open_shelf_preload");
            if (num != null) {
                if (num.intValue() == 1) {
                    return true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.liv495", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }
}
