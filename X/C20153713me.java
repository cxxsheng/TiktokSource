package X;

import com.bytedance.ies.abmock.ABManager;

/* renamed from: X.13me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20153713me {
    public static int LIZ = -1;
    public static int LIZIZ = -1;
    public static int LIZJ = -1;
    public static int LIZLLL = -1;
    public static int LJ = -1;
    public static int LJFF = -1;
    public static int LJI = -1;

    public static int LIZ() {
        if (LIZIZ == -1) {
            LIZIZ = ABManager.getInstance().getIntValue(true, "power_current_index_report", 31744, 0);
        }
        return LIZIZ;
    }

    public static boolean LIZIZ() {
        if (LIZJ == -1) {
            LIZJ = ABManager.getInstance().getIntValue(true, "power_report_add_args", 31744, 1);
        }
        if (LIZJ == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LJ == -1) {
            LJ = ABManager.getInstance().getIntValue(true, "power_report_add_power_detail", 31744, 0);
        }
        if (LJ != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL() {
        if (LJFF == -1) {
            LJFF = ABManager.getInstance().getIntValue(true, "watson_cpu_merge", 31744, 0);
        }
        if (LJFF != 1) {
            return false;
        }
        return true;
    }
}
