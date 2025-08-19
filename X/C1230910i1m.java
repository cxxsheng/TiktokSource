package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewConfig;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i1m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230910i1m {
    public static final /* synthetic */ int LIZ = 0;

    public static float LJIIIIZZ(Pair pos1, Pair pos2) {
        Intrinsics.checkNotNullParameter(pos1, "pos1");
        Intrinsics.checkNotNullParameter(pos2, "pos2");
        float fFloatValue = ((Number) pos2.getFirst()).floatValue() - ((Number) pos1.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pos2.getSecond()).floatValue() - ((Number) pos1.getSecond()).floatValue();
        return (fFloatValue * fFloatValue) + (fFloatValue2 * fFloatValue2);
    }

    public static Pair LIZ(View view, FloatViewConfig config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.LJIILIIL) {
            return new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY()));
        }
        Intrinsics.checkNotNull(view.getParent(), "null cannot be cast to non-null type android.view.View");
        return new Pair(Float.valueOf(Math.max(config.LJIJJ, Math.min(view.getX(), config.LJIJJLI - view.getWidth()))), Float.valueOf((((View) r5).getHeight() - view.getHeight()) - config.LJIIIZ));
    }

    public static Pair LIZIZ(View view, FloatViewConfig config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIJ) {
            if (config.LJIILIIL) {
                Pair pairLIZJ = LIZJ(view, config);
                Pair pairLIZ = LIZ(view, config);
                if (LJIIIIZZ(pairLIZJ, new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY()))) >= LJIIIIZZ(pairLIZ, new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY())))) {
                    return pairLIZ;
                }
                return pairLIZJ;
            }
            return LIZJ(view, config);
        }
        if (config.LJIILIIL) {
            return LIZ(view, config);
        }
        return new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY()));
    }

    public static Pair LIZJ(View view, FloatViewConfig config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.LJIIJ) {
            return new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY()));
        }
        return new Pair(Float.valueOf(config.LJI), Float.valueOf(Math.max(config.LJIILJJIL, Math.min(view.getY(), config.LJIILL - view.getHeight()))));
    }

    public static Pair LIZLLL(View view, FloatViewConfig config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIJ) {
            if (config.LJIIL) {
                Pair pairLIZJ = LIZJ(view, config);
                Pair pairLJII = LJII(view, config);
                if (LJIIIIZZ(pairLIZJ, new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY()))) >= LJIIIIZZ(pairLJII, new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY())))) {
                    return pairLJII;
                }
                return pairLIZJ;
            }
            return LIZJ(view, config);
        }
        if (config.LJIIL) {
            return LJII(view, config);
        }
        return new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY()));
    }

    public static Pair LJ(View view, FloatViewConfig config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIJJI) {
            if (config.LJIILIIL) {
                Pair pairLJFF = LJFF(view, config);
                Pair pairLIZ = LIZ(view, config);
                if (LJIIIIZZ(pairLJFF, new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY()))) >= LJIIIIZZ(pairLIZ, new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY())))) {
                    return pairLIZ;
                }
                return pairLJFF;
            }
            return LJFF(view, config);
        }
        if (config.LJIILIIL) {
            return LIZ(view, config);
        }
        return new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY()));
    }

    public static Pair LJFF(View view, FloatViewConfig config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.LJIIJJI) {
            return new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY()));
        }
        Intrinsics.checkNotNull(view.getParent(), "null cannot be cast to non-null type android.view.View");
        float width = (((View) r1).getWidth() - view.getWidth()) - config.LJII;
        if (view.getWidth() == 0) {
            width = config.LJI;
        }
        return new Pair(Float.valueOf(width), Float.valueOf(Math.max(config.LJIILLIIL, Math.min(view.getY(), config.LJIIZILJ - view.getHeight()))));
    }

    public static Pair LJI(View view, FloatViewConfig config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LJIIJJI) {
            if (config.LJIIL) {
                Pair pairLJFF = LJFF(view, config);
                Pair pairLJII = LJII(view, config);
                if (LJIIIIZZ(pairLJFF, new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY()))) >= LJIIIIZZ(pairLJII, new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY())))) {
                    return pairLJII;
                }
                return pairLJFF;
            }
            return LJFF(view, config);
        }
        if (config.LJIIL) {
            return LJII(view, config);
        }
        return new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY()));
    }

    public static Pair LJII(View view, FloatViewConfig config) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.LJIIL) {
            return new Pair(Float.valueOf(view.getX()), Float.valueOf(view.getY()));
        }
        return new Pair(Float.valueOf(Math.max(config.LJIJ, Math.min(view.getX(), config.LJIJI - view.getWidth()))), Float.valueOf(config.LJIIIIZZ));
    }
}
