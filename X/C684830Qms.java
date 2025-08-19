package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("slide_slip_bottom_fps_opt_config")
/* renamed from: X.0Qms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684830Qms {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "slide_slip_bottom_fps_opt_config", 31744, 0);
    public static final boolean LIZIZ = LIZ(2);
    public static final boolean LIZJ = LIZ(4);
    public static final boolean LIZLLL = LIZ(64);
    public static final boolean LJ = LIZ(32);
    public static final boolean LJFF = LIZ(16);

    @JvmStatic
    public static final boolean LIZ(int i) {
        if ((i & LIZ) != 0) {
            return true;
        }
        return false;
    }
}
