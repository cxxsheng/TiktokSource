package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("hcomponent_init_view_delay")
/* renamed from: X.0b40, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963210b40 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        int intValue;
        boolean z;
        boolean z2;
        boolean z3 = true;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "hcomponent_init_view_delay", 31744, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.HComponentInitViewDelay", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            intValue = 0;
        }
        if ((intValue & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if ((2 & intValue) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        if ((intValue & 4) == 0) {
            z3 = false;
        }
        LIZJ = z3;
    }
}
