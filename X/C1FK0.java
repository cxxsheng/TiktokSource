package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageTabDotSizeV2Exp;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;

/* renamed from: X.1FK0, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FK0 {
    public static float LIZ = LargeFontModeService.LIZ().getCurrentFontScale();
    public static C1FK1 LIZIZ = (C1FK1) HomePageTabDotSizeV2Exp.LIZJ.getValue();

    public static float LIZ() {
        Float fLJ = LJ().LJ();
        if (fLJ != null) {
            return fLJ.floatValue();
        }
        return 0.0f;
    }

    public static float LIZIZ() {
        Float fLJII = LJ().LJII();
        if (fLJII != null) {
            return fLJII.floatValue();
        }
        return 0.0f;
    }

    public static float LIZJ() {
        Float fLJIIIZ = LJ().LJIIIZ();
        if (fLJIIIZ != null) {
            return fLJIIIZ.floatValue();
        }
        return 0.0f;
    }

    public static boolean LJFF() {
        Boolean boolLJIJ = LJ().LJIJ();
        if (boolLJIJ != null) {
            return boolLJIJ.booleanValue();
        }
        return false;
    }

    public static boolean LJI() {
        if (!LJFF()) {
            return false;
        }
        return LJII(LJ());
    }

    public static C1FK1 LJ() {
        int i;
        C1FK1 c1fk1LIZ;
        float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
        if (currentFontScale != LIZ && (c1fk1LIZ = ((C1FK6) HomePageTabDotSizeV2Exp.LIZ.getValue()).LIZ(currentFontScale)) != null) {
            LIZIZ = c1fk1LIZ;
        }
        LIZ = currentFontScale;
        C1FK1 c1fk1LIZLLL = LIZIZ;
        if (c1fk1LIZLLL == null) {
            if (LargeFontModeService.LIZ().isElderModeEnable()) {
                i = 3;
            } else if (LargeFontModeService.LIZ().isLargeFontMode()) {
                i = 2;
            } else {
                i = 1;
            }
            c1fk1LIZLLL = LIZLLL(i);
            if (i != 1) {
                c1fk1LIZLLL.LJJII(LIZLLL(1).LJIJ());
            }
        }
        return c1fk1LIZLLL;
    }

    public static C1FK1 LIZLLL(int i) {
        C1FK1[] c1fk1ArrLIZ;
        C1FK1 c1fk1;
        if (i == 3) {
            synchronized (C1FK5.LIZ) {
                c1fk1ArrLIZ = C1FK5.LIZIZ;
                if (c1fk1ArrLIZ == null) {
                    Object valueSafely = ABManager.getInstance().getValueSafely(true, "feed_tab_badge_config_elder", 31744, C1FK1[].class, C1FK5.LIZIZ);
                    C1FK5.LIZIZ = (C1FK1[]) valueSafely;
                    c1fk1ArrLIZ = (C1FK1[]) valueSafely;
                }
            }
        } else if (i == 2) {
            c1fk1ArrLIZ = C1FK4.LIZ.LIZ();
        } else {
            c1fk1ArrLIZ = C1FK3.LIZ.LIZ();
        }
        if (c1fk1ArrLIZ != null && c1fk1ArrLIZ.length != 0 && (c1fk1 = c1fk1ArrLIZ[0]) != null && LJII(c1fk1)) {
            if (i != 3 && i != 2) {
                Float fLJIILL = c1fk1.LJIILL();
                if (fLJIILL == null || fLJIILL.floatValue() <= 0.0f) {
                    c1fk1.LJJIFFI(Float.valueOf(18.0f));
                }
                Float fLJIIJJI = c1fk1.LJIIJJI();
                if (fLJIIJJI == null || fLJIIJJI.floatValue() <= 0.0f) {
                    c1fk1.LJJI(Float.valueOf(11.0f));
                }
            }
            return c1fk1;
        }
        return new C1FK1(Boolean.FALSE, Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
    }

    public static boolean LJII(C1FK1 c1fk1) {
        float fFloatValue;
        Integer numLJIJI;
        int iIntValue;
        Float fLJII;
        Float fLJII2;
        Integer numLJIJJ;
        Integer numLJIJJ2;
        Float fLJIIIZ;
        Float fLJIIIZ2;
        Integer numLJIJJLI;
        int iIntValue2;
        Integer numLJIL;
        Integer numLJIL2;
        Integer numLJJ;
        Integer numLJJ2;
        Float fLJIIJ;
        if (IMCoreService.createIIMCoreServicebyMonsterPlugin(false).getScale() > 1.0f || ((Boolean) HomePageTabDotSizeV2Exp.LIZIZ.getValue()).booleanValue()) {
            return true;
        }
        Float fLJ = c1fk1.LJ();
        if (fLJ != null && fLJ.floatValue() >= 7.0f) {
            Float fLJ2 = c1fk1.LJ();
            if (fLJ2 != null) {
                fFloatValue = fLJ2.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            if (fFloatValue <= 9.0f && (numLJIJI = c1fk1.LJIJI()) != null && numLJIJI.intValue() >= 7) {
                Integer numLJIJI2 = c1fk1.LJIJI();
                if (numLJIJI2 != null) {
                    iIntValue = numLJIJI2.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iIntValue <= 9 && (fLJII = c1fk1.LJII()) != null && fLJII.floatValue() >= 9.0f && (((fLJII2 = c1fk1.LJII()) == null || fLJII2.floatValue() <= 12.0f) && (numLJIJJ = c1fk1.LJIJJ()) != null && numLJIJJ.intValue() >= 9 && (((numLJIJJ2 = c1fk1.LJIJJ()) == null || numLJIJJ2.intValue() <= 12) && (fLJIIIZ = c1fk1.LJIIIZ()) != null && fLJIIIZ.floatValue() >= 14.0f && (((fLJIIIZ2 = c1fk1.LJIIIZ()) == null || fLJIIIZ2.floatValue() <= 18.0f) && (numLJIJJLI = c1fk1.LJIJJLI()) != null && numLJIJJLI.intValue() >= 14)))) {
                    Integer numLJIJJLI2 = c1fk1.LJIJJLI();
                    if (numLJIJJLI2 != null) {
                        iIntValue2 = numLJIJJLI2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    if (iIntValue2 <= 18 && (numLJIL = c1fk1.LJIL()) != null && numLJIL.intValue() >= 9 && (((numLJIL2 = c1fk1.LJIL()) == null || numLJIL2.intValue() <= 11) && (numLJJ = c1fk1.LJJ()) != null && numLJJ.intValue() >= 14 && (((numLJJ2 = c1fk1.LJJ()) == null || numLJJ2.intValue() <= 18) && (fLJIIJ = c1fk1.LJIIJ()) != null && fLJIIJ.floatValue() >= 16.0f))) {
                        Float fLJIIJ2 = c1fk1.LJIIJ();
                        if (fLJIIJ2 != null && fLJIIJ2.floatValue() > 17.0f) {
                            return false;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
