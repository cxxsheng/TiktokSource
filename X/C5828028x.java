package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.028x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5828028x {
    @JvmStatic
    public static final boolean LIZ() {
        try {
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 1, "locallife_shelf_paging_experiment");
            if (num != null) {
                if (num.intValue() != 1) {
                    return false;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.LiveLocalLifeShelfPaging", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return true;
    }
}
