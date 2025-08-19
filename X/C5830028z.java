package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.028z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5830028z {
    public static boolean LIZ() {
        try {
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "local_life_expound_card_type");
            if (num != null) {
                if (1 == num.intValue()) {
                    return true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.liv605", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }
}
