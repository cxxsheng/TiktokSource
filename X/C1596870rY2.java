package X;

import com.bytedance.live.richcontent.model.style.ImageStyle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rY2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596870rY2 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(C1596900rY5 span, ImageStyle style) {
        Intrinsics.checkNotNullParameter(span, "span");
        Intrinsics.checkNotNullParameter(style, "style");
        int i = style.LJIIIZ;
        int i2 = style.LJIIJ;
        span.a = i;
        span.b = i2;
        int i3 = style.LJIILIIL;
        int i4 = style.LJIILJJIL;
        span.e = i3;
        span.f = i4;
        span.c = style.LJIIJJI.getValue();
        span.d = style.LJIIL;
    }

    @JvmStatic
    public static final void LIZIZ(InterfaceC1596920rY7 span, ImageStyle style, int i, int i2) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(span, "span");
        Intrinsics.checkNotNullParameter(style, "style");
        int i3 = style.LIZIZ;
        int i4 = style.LIZJ;
        float f3 = style.LIZLLL;
        int i5 = C1596940rY9.LIZ[style.LIZ.ordinal()];
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 != 3) {
                    float f4 = 0.0f;
                    if (i5 != 4) {
                        if (i5 == 5) {
                            f2 = i4;
                            if (i == 0) {
                                f3 = 0.0f;
                            } else {
                                f3 = i2 / i;
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        float f5 = i3;
                        if (i2 != 0) {
                            f4 = i / i2;
                        }
                        i4 = (int) (f5 * f4);
                    }
                } else {
                    i4 = (int) (i * f3);
                    f2 = i2;
                }
                i3 = (int) (f2 * f3);
            }
        } else {
            i4 = i;
            i3 = i2;
        }
        if (i4 > 0 && i3 > 0) {
            i2 = i3;
            i = i4;
        }
        if (i > 0 && i2 > 0) {
            int i6 = style.LJ;
            if (i6 > 0 || style.LJFF > 0) {
                float f6 = 1.0f;
                if (i2 > i6 && i6 > 0) {
                    f = i6 / i2;
                } else {
                    f = 1.0f;
                }
                int i7 = style.LJFF;
                if (i > i7 && i7 > 0) {
                    f6 = i7 / i;
                }
                float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(f, f6);
                if (fCoerceAtMost > 0 && fCoerceAtMost < 1) {
                    i = (int) (i * fCoerceAtMost);
                    i2 = (int) (i2 * fCoerceAtMost);
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        Pair pair = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
        span.LIZ(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
        span.LIZIZ(style.LJIILIIL, style.LJIILJJIL);
        span.LIZJ(style.LJIIJJI.getValue());
        span.Q8(style.LJIIL);
        span.LIZLLL(style.LJIJI);
        span.setAlpha(style.LJIJJ);
        span.LJ(style.LJIIZILJ);
        span.LJII(style.LJIJ);
        span.LJI(style.LJIILLIIL);
        span.LJFF(style.LJIILL);
    }
}
