package X;

import com.bytedance.ies.abmock.ABManager;
import java.util.Date;

/* renamed from: X.13mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20153413mb {
    public static Integer LIZ;
    public static Date LIZIZ;
    public static Date LIZJ;
    public static Integer LIZLLL;
    public static Integer LJ;
    public static Float LJFF;
    public static Integer LJI;

    public static int LIZ() {
        if (LIZ == null) {
            LIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "enable_sleep_mode", 31744, 0));
        }
        return LIZ.intValue();
    }
}
