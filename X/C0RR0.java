package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("slide_slip_do_trace_opti")
/* renamed from: X.0RR0, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RR0 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "slide_slip_do_trace_opti", 31744, 0);
        if ((intValue & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if ((intValue & 2) == 0) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
