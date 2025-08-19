package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.028p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5820028p {
    @JvmStatic
    public static final boolean LIZ() {
        try {
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 1, "disable_icon_controller_opt");
            if (num != null) {
                if (num.intValue() != 1) {
                    return false;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.liv589", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return true;
    }
}
