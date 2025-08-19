package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("life_live_room_id_fix")
/* renamed from: X.00pP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C239200pP {
    @JvmStatic
    public static final boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.LifeLiveRoomIdFixExperiment", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "life_live_room_id_fix", 31744, 0) != 1) {
            return false;
        }
        return true;
    }
}
