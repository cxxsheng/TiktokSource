package X;

import android.view.View;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1130480fPn {
    public static final /* synthetic */ int LIZ = 0;

    public static float LJIIIZ(Pair pos1, Pair pos2) {
        Intrinsics.checkNotNullParameter(pos1, "pos1");
        Intrinsics.checkNotNullParameter(pos2, "pos2");
        float fFloatValue = ((Number) pos2.getFirst()).floatValue() - ((Number) pos1.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pos2.getSecond()).floatValue() - ((Number) pos1.getSecond()).floatValue();
        return (fFloatValue * fFloatValue) + (fFloatValue2 * fFloatValue2);
    }

    public static Pair LIZ(C1130510fPq view, C1130450fPk config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.LJIILIIL) {
            return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
        }
        return new Pair(Float.valueOf(Math.max(config.LJIJJ, Math.min(view.LIZ, config.LJIJJLI - view.LIZJ))), Float.valueOf((view.LJFF - view.LIZLLL) - config.LJIIIZ));
    }

    public static Pair LIZIZ(C1130510fPq view, C1130450fPk config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIJ) {
            if (config.LJIILIIL) {
                Pair pairLIZJ = LIZJ(view, config);
                Pair pairLIZ = LIZ(view, config);
                if (LJIIIZ(pairLIZJ, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ))) >= LJIIIZ(pairLIZ, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ)))) {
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

    public static Pair LIZJ(C1130510fPq view, C1130450fPk config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.LJIIJ) {
            return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
        }
        return new Pair(Float.valueOf(config.LJI), Float.valueOf(Math.max(config.LJIILJJIL, Math.min(view.LIZIZ, config.LJIILL - view.LIZLLL))));
    }

    public static Pair LIZLLL(C1130510fPq view, C1130450fPk config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIJ) {
            if (config.LJIIL) {
                Pair pairLIZJ = LIZJ(view, config);
                Pair pairLJIIIIZZ = LJIIIIZZ(view, config);
                if (LJIIIZ(pairLIZJ, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ))) >= LJIIIZ(pairLJIIIIZZ, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ)))) {
                    return pairLJIIIIZZ;
                }
                return pairLIZJ;
            }
            return LIZJ(view, config);
        }
        if (config.LJIIL) {
            return LJIIIIZZ(view, config);
        }
        return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
    }

    public static Pair LJFF(C1130510fPq view, C1130450fPk config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIJJI) {
            if (config.LJIILIIL) {
                Pair pairLJI = LJI(view, config);
                Pair pairLIZ = LIZ(view, config);
                if (LJIIIZ(pairLJI, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ))) >= LJIIIZ(pairLIZ, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ)))) {
                    return pairLIZ;
                }
                return pairLJI;
            }
            return LJI(view, config);
        }
        if (config.LJIILIIL) {
            return LIZ(view, config);
        }
        return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
    }

    public static Pair LJI(C1130510fPq view, C1130450fPk config) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIJJI && (i = view.LIZJ) != 0 && (i2 = view.LJ) != 0) {
            return new Pair(Float.valueOf((i2 - i) - config.LJII), Float.valueOf(Math.max(config.LJIILLIIL, Math.min(view.LIZIZ, config.LJIIZILJ - view.LIZLLL))));
        }
        return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
    }

    public static Pair LJII(C1130510fPq view, C1130450fPk config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIJJI) {
            if (config.LJIIL) {
                Pair pairLJI = LJI(view, config);
                Pair pairLJIIIIZZ = LJIIIIZZ(view, config);
                if (LJIIIZ(pairLJI, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ))) >= LJIIIZ(pairLJIIIIZZ, new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ)))) {
                    return pairLJIIIIZZ;
                }
                return pairLJI;
            }
            return LJI(view, config);
        }
        if (config.LJIIL) {
            return LJIIIIZZ(view, config);
        }
        return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
    }

    public static Pair LJIIIIZZ(C1130510fPq view, C1130450fPk config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.LJIIL) {
            return new Pair(Float.valueOf(view.LIZ), Float.valueOf(view.LIZIZ));
        }
        return new Pair(Float.valueOf(Math.max(config.LJIJ, Math.min(view.LIZ, config.LJIJI - view.LIZJ))), Float.valueOf(config.LJIIIIZZ));
    }

    public static Pair LJ(View view, C1130450fPk config, Pair pair) {
        int iLIZIZ;
        int iLIZ;
        float x;
        float y;
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.LJIIJ && !config.LJIIJJI && !config.LJIIL && !config.LJIILIIL) {
            return new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY()));
        }
        View rootView = view.getRootView();
        if (rootView != null) {
            iLIZIZ = rootView.getWidth();
            iLIZ = rootView.getHeight();
        } else {
            iLIZIZ = C303490BoG.LIZIZ(view.getContext());
            iLIZ = C303490BoG.LIZ(view.getContext());
        }
        if (pair != null) {
            x = ((Number) pair.getFirst()).floatValue();
            y = ((Number) pair.getSecond()).floatValue();
        } else {
            x = view.getX();
            y = view.getY();
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Object parent = view.getParent();
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            C1130510fPq c1130510fPq = new C1130510fPq(x, y, measuredWidth, measuredHeight, view2.getWidth(), view2.getHeight());
            float f = x + (measuredWidth / 2);
            float f2 = iLIZIZ / 2;
            if (f <= f2) {
                if ((measuredHeight / 2) + y <= iLIZ / 2) {
                    if (!config.LJIIJ && !config.LJIIL) {
                        return LJFF(c1130510fPq, config);
                    }
                    return LIZLLL(c1130510fPq, config);
                }
                if ((measuredHeight / 2) + y > iLIZ / 2) {
                    if (!config.LJIIJ && !config.LJIILIIL) {
                        return LJII(c1130510fPq, config);
                    }
                    return LIZIZ(c1130510fPq, config);
                }
            }
            if (f > f2 && y + (measuredHeight / 2) <= iLIZ / 2) {
                if (!config.LJIIJJI && !config.LJIIL) {
                    return LIZIZ(c1130510fPq, config);
                }
                return LJII(c1130510fPq, config);
            }
            if (!config.LJIIJJI && !config.LJIILIIL) {
                return LIZLLL(c1130510fPq, config);
            }
            return LJFF(c1130510fPq, config);
        }
        return new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY()));
    }
}
