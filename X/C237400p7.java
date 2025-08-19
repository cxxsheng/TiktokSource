package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("lucky_sdk_init_opt_v2_ab")
/* renamed from: X.00p7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C237400p7 {
    public static final int LIZ;

    static {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "lucky_sdk_init_opt_v2_ab", 31744, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.LuckySdkInitOptV2AB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }
}
