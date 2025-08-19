package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.028y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5829028y {
    @JvmStatic
    public static final int LIZ() {
        int iIntValue = 1;
        try {
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 1, "agg_card_dynamic_type_control");
            if (num != null) {
                iIntValue = num.intValue();
                return iIntValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.liv749", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return iIntValue;
    }
}
