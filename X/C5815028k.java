package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.028k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5815028k {
    @JvmStatic
    public static final boolean LIZ() {
        try {
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "life_live_room_id_fix");
            if (num != null) {
                if (num.intValue() == 1) {
                    return true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.LifeLiveRoomIdFixExperiment", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }
}
