package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("lucky_sdk_init_opt_v3_ab")
/* renamed from: X.010F, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010F {
    public static final int LIZ;

    static {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "lucky_sdk_init_opt_v3_ab", 31744, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.LuckySdkInitOptV3AB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }

    @JvmStatic
    public static final boolean LIZ(int i) {
        if ((i & LIZ) > 0) {
            return true;
        }
        return false;
    }
}
