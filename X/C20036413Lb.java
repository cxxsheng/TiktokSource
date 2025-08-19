package X;

import com.bytedance.ies.abmock.ABManager;

/* renamed from: X.13Lb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20036413Lb {
    public static Integer LIZ;
    public static C822350W7q LIZIZ;
    public static C822350W7q LIZJ;
    public static C822350W7q LIZLLL;
    public static Boolean LJ;
    public static Boolean LJFF;
    public static Boolean LJI;

    public static C822350W7q LIZ() {
        if (LIZIZ == null) {
            if (C13LY.LJ()) {
                C13LY.LIZIZ();
                LIZIZ = C13LY.LIZIZ.get("thermal_light_degrade_config");
            } else {
                LIZIZ = (C822350W7q) ABManager.getInstance().getValueSafely(true, "thermal_light_degrade_config", 31744, C822350W7q.class, null);
            }
        }
        return LIZIZ;
    }

    public static C822350W7q LIZIZ() {
        if (LIZJ == null) {
            if (C13LY.LJ()) {
                C13LY.LIZIZ();
                LIZJ = C13LY.LIZIZ.get("thermal_mid_degrade_config");
            } else {
                LIZJ = (C822350W7q) ABManager.getInstance().getValueSafely(true, "thermal_mid_degrade_config", 31744, C822350W7q.class, null);
            }
        }
        return LIZJ;
    }

    public static C822350W7q LIZJ() {
        if (LIZLLL == null) {
            if (C13LY.LJ()) {
                C13LY.LIZIZ();
                LIZLLL = C13LY.LIZIZ.get("thermal_severe_degrade_config");
            } else {
                LIZLLL = (C822350W7q) ABManager.getInstance().getValueSafely(true, "thermal_severe_degrade_config", 31744, C822350W7q.class, null);
            }
        }
        return LIZLLL;
    }
}
