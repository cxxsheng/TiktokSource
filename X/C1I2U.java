package X;

import android.graphics.ColorSpace;
import androidx.compose.ui.graphics.colorspace.Rgb;
import java.util.function.DoubleUnaryOperator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I2U, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I2U {
    @JvmStatic
    public static final ColorSpace LIZ(C0FBE c0fbe) {
        if (Intrinsics.areEqual(c0fbe, C1I2V.LIZJ)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LJIILJJIL)) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LJIILL)) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LJIIL)) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LJII)) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LJI)) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LJIIZILJ)) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LJIILLIIL)) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LJIIIIZZ)) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LJIIIZ)) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LJ)) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LJFF)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LIZLLL)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LJIIJ)) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LJIILIIL)) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (Intrinsics.areEqual(c0fbe, C1I2V.LJIIJJI)) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (c0fbe instanceof Rgb) {
            Rgb rgb = (Rgb) c0fbe;
            float[] fArrLIZIZ = rgb.LIZLLL.LIZIZ();
            C1I2I c1i2i = rgb.LJI;
            if (c1i2i != null) {
                return new ColorSpace.Rgb(c0fbe.LIZ, ((Rgb) c0fbe).LJII, fArrLIZIZ, new ColorSpace.Rgb.TransferParameters(c1i2i.LIZIZ, c1i2i.LIZJ, c1i2i.LIZLLL, c1i2i.LJ, c1i2i.LJFF, c1i2i.LJI, c1i2i.LIZ));
            }
            String str = c0fbe.LIZ;
            Rgb rgb2 = (Rgb) c0fbe;
            float[] fArr = rgb2.LJII;
            final Function1<Double, Double> function1 = rgb2.LJIIJJI;
            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: X.12rI
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d) {
                    return ((Number) function1.invoke(Double.valueOf(d))).doubleValue();
                }
            };
            final Function1<Double, Double> function12 = rgb2.LJIILJJIL;
            return new ColorSpace.Rgb(str, fArr, fArrLIZIZ, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: X.12rJ
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d) {
                    return ((Number) function12.invoke(Double.valueOf(d))).doubleValue();
                }
            }, c0fbe.LIZJ(0), c0fbe.LIZIZ(0));
        }
        return ColorSpace.get(ColorSpace.Named.SRGB);
    }

    @JvmStatic
    public static final C0FBE LIZIZ(final ColorSpace colorSpace) {
        C1GTJ c1gtj;
        C1I2I c1i2i;
        int id = colorSpace.getId();
        if (id == ColorSpace.Named.SRGB.ordinal()) {
            return C1I2V.LIZJ;
        }
        if (id == ColorSpace.Named.ACES.ordinal()) {
            return C1I2V.LJIILJJIL;
        }
        if (id == ColorSpace.Named.ACESCG.ordinal()) {
            return C1I2V.LJIILL;
        }
        if (id == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return C1I2V.LJIIL;
        }
        if (id == ColorSpace.Named.BT2020.ordinal()) {
            return C1I2V.LJII;
        }
        if (id == ColorSpace.Named.BT709.ordinal()) {
            return C1I2V.LJI;
        }
        if (id == ColorSpace.Named.CIE_LAB.ordinal()) {
            return C1I2V.LJIIZILJ;
        }
        if (id == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return C1I2V.LJIILLIIL;
        }
        if (id == ColorSpace.Named.DCI_P3.ordinal()) {
            return C1I2V.LJIIIIZZ;
        }
        if (id == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return C1I2V.LJIIIZ;
        }
        if (id == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return C1I2V.LJ;
        }
        if (id == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return C1I2V.LJFF;
        }
        if (id == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return C1I2V.LIZLLL;
        }
        if (id == ColorSpace.Named.NTSC_1953.ordinal()) {
            return C1I2V.LJIIJ;
        }
        if (id == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return C1I2V.LJIILIIL;
        }
        if (id == ColorSpace.Named.SMPTE_C.ordinal()) {
            return C1I2V.LJIIJJI;
        }
        if (colorSpace instanceof ColorSpace.Rgb) {
            ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
            ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
            if (rgb.getWhitePoint().length == 3) {
                float f = rgb.getWhitePoint()[0];
                float f2 = rgb.getWhitePoint()[1];
                float f3 = f + f2 + rgb.getWhitePoint()[2];
                c1gtj = new C1GTJ(f / f3, f2 / f3);
            } else {
                c1gtj = new C1GTJ(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]);
            }
            if (transferParameters != null) {
                c1i2i = new C1I2I(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f);
            } else {
                c1i2i = null;
            }
            return new Rgb(rgb.getName(), rgb.getPrimaries(), c1gtj, rgb.getTransform(), new InterfaceC2380931I2e() { // from class: X.1I2Z
                @Override // X.InterfaceC2380931I2e
                public final double LIZ(double d) {
                    return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d);
                }
            }, new InterfaceC2380931I2e() { // from class: X.1I2a
                @Override // X.InterfaceC2380931I2e
                public final double LIZ(double d) {
                    return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d);
                }
            }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), c1i2i, rgb.getId());
        }
        return C1I2V.LIZJ;
    }
}
