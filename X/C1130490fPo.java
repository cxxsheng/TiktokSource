package X;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1130490fPo {
    public static final /* synthetic */ int LIZ = 0;

    public static float LJIIIIZZ(Pair pos1, Pair pos2) {
        Intrinsics.checkNotNullParameter(pos1, "pos1");
        Intrinsics.checkNotNullParameter(pos2, "pos2");
        float fFloatValue = ((Number) pos2.getFirst()).floatValue() - ((Number) pos1.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pos2.getSecond()).floatValue() - ((Number) pos1.getSecond()).floatValue();
        return (fFloatValue * fFloatValue) + (fFloatValue2 * fFloatValue2);
    }

    public static Pair LIZ(C1130520fPr view, C1130460fPl config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.LJIILIIL) {
            return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
        }
        return new Pair(Float.valueOf(Math.max(config.LJIJJ, Math.min(view.LIZ, config.LJIJJLI - view.LIZJ))), Float.valueOf((view.LJFF - view.LIZLLL) - config.LJIIIZ));
    }

    public static Pair LIZIZ(C1130520fPr view, C1130460fPl config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIJ) {
            if (config.LJIILIIL) {
                Pair pairLIZJ = LIZJ(view, config);
                Pair pairLIZ = LIZ(view, config);
                if (LJIIIIZZ(pairLIZJ, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ))) >= LJIIIIZZ(pairLIZ, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ)))) {
                    return pairLIZ;
                }
                return pairLIZJ;
            }
            return LIZJ(view, config);
        }
        if (config.LJIILIIL) {
            return LIZ(view, config);
        }
        return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
    }

    public static Pair LIZJ(C1130520fPr view, C1130460fPl config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.LJIIJ) {
            return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
        }
        return new Pair(Float.valueOf(config.LJI), Float.valueOf(Math.max(config.LJIILJJIL, Math.min(view.LIZIZ, config.LJIILL - view.LIZLLL))));
    }

    public static Pair LIZLLL(C1130520fPr view, C1130460fPl config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIJ) {
            if (config.LJIIL) {
                Pair pairLIZJ = LIZJ(view, config);
                Pair pairLJII = LJII(view, config);
                if (LJIIIIZZ(pairLIZJ, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ))) >= LJIIIIZZ(pairLJII, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ)))) {
                    return pairLJII;
                }
                return pairLIZJ;
            }
            return LIZJ(view, config);
        }
        if (config.LJIIL) {
            return LJII(view, config);
        }
        return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
    }

    public static Pair LJ(C1130520fPr view, C1130460fPl config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIJJI) {
            if (config.LJIILIIL) {
                Pair pairLJFF = LJFF(view, config);
                Pair pairLIZ = LIZ(view, config);
                if (LJIIIIZZ(pairLJFF, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ))) >= LJIIIIZZ(pairLIZ, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ)))) {
                    return pairLIZ;
                }
                return pairLJFF;
            }
            return LJFF(view, config);
        }
        if (config.LJIILIIL) {
            return LIZ(view, config);
        }
        return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
    }

    public static Pair LJFF(C1130520fPr view, C1130460fPl config) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIJJI && (i = view.LIZJ) != 0 && (i2 = view.LJ) != 0) {
            return new Pair(Float.valueOf((i2 - i) - config.LJII), Float.valueOf(Math.max(config.LJIILLIIL, Math.min(view.LIZIZ, config.LJIIZILJ - view.LIZLLL))));
        }
        return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
    }

    public static Pair LJI(C1130520fPr view, C1130460fPl config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIJJI) {
            if (config.LJIIL) {
                Pair pairLJFF = LJFF(view, config);
                Pair pairLJII = LJII(view, config);
                if (LJIIIIZZ(pairLJFF, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ))) >= LJIIIIZZ(pairLJII, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ)))) {
                    return pairLJII;
                }
                return pairLJFF;
            }
            return LJFF(view, config);
        }
        if (config.LJIIL) {
            return LJII(view, config);
        }
        return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
    }

    public static Pair LJII(C1130520fPr view, C1130460fPl config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.LJIIL) {
            return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
        }
        return new Pair(Float.valueOf(Math.max(config.LJIJ, Math.min(view.LIZ, config.LJIJI - view.LIZJ))), Float.valueOf(config.LJIIIIZZ));
    }
}
