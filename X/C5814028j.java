package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.028j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5814028j {
    @JvmStatic
    public static final boolean LIZ() {
        Integer num;
        try {
            num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "live_local_life_dsl_bitmap_cache");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.liv587", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (num == null) {
            return false;
        }
        if (num.intValue() != 1) {
            return false;
        }
        return true;
    }
}
