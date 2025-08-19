package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.028m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5817028m {
    @JvmStatic
    public static final int LIZ() {
        int iIntValue = 0;
        try {
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "live_life_anim_opt");
            if (num != null) {
                iIntValue = num.intValue();
                return iIntValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.liv625", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return iIntValue;
    }
}
