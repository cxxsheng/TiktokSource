package X;

import android.graphics.Typeface;
import android.os.Build;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import androidx.compose.ui.text.platform.style.ShaderBrushSpan;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS630S0200000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0FIS, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FIS {
    public static final C0FI9 LIZ(C0FI9 c0fi9, C0FI9 c0fi92) {
        if (c0fi9 == null) {
            return c0fi92;
        }
        if (c0fi92 == null) {
            return c0fi9;
        }
        return C0FI7.LIZ(c0fi9, c0fi92.LIZ.LIZ(), c0fi92.LIZ.getBrush(), c0fi92.LIZ.getAlpha(), c0fi92.LIZIZ, c0fi92.LIZJ, c0fi92.LIZLLL, c0fi92.LJ, c0fi92.LJFF, c0fi92.LJI, c0fi92.LJII, c0fi92.LJIIIIZZ, c0fi92.LJIIIZ, c0fi92.LJIIJ, c0fi92.LJIIJJI, c0fi92.LJIIL, c0fi92.LJIILIIL, c0fi92.LJIILJJIL);
    }

    public static final float LIZIZ(long j, float f, InterfaceC371120Ea3 interfaceC371120Ea3) {
        float fLIZJ;
        long jLIZIZ = C0FIR.LIZIZ(j);
        if (C392090FIu.LIZ(jLIZIZ, 4294967296L)) {
            if (interfaceC371120Ea3.getFontScale() > 1.05d) {
                fLIZJ = C0FIR.LIZJ(j) / C0FIR.LIZJ(interfaceC371120Ea3.LJJIIZI(f));
            } else {
                return interfaceC371120Ea3.LJJIJIL(j);
            }
        } else if (C392090FIu.LIZ(jLIZIZ, 8589934592L)) {
            fLIZJ = C0FIR.LIZJ(j);
        } else {
            return Float.NaN;
        }
        return fLIZJ * f;
    }

    public static final void LIZJ(Spannable spannable, long j, int i, int i2) {
        int i3 = C0FBA.LJIIIIZZ;
        if (j != C0FBA.LJII) {
            spannable.setSpan(new ForegroundColorSpan(C0FB9.LJII(j)), i, i2, 33);
        }
    }

    public static final void LJ(Spannable spannable, C0FIV c0fiv, int i, int i2) {
        C392010FIm c392010FIm;
        Object localeSpan;
        if (c0fiv != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                localeSpan = C0FIW.LIZ.LIZ(c0fiv);
            } else {
                if (c0fiv.isEmpty()) {
                    c392010FIm = C0FJ0.LIZ.getCurrent().a.get(0);
                } else {
                    c392010FIm = c0fiv.a.get(0);
                }
                C0FJI c0fji = c392010FIm.LIZ;
                Intrinsics.checkNotNull(c0fji, "null cannot be cast to non-null type androidx.compose.ui.text.intl.AndroidLocale");
                localeSpan = new LocaleSpan(((C0FJ1) c0fji).LIZ);
            }
            spannable.setSpan(localeSpan, i, i2, 33);
        }
    }

    public static final void LIZLLL(Spannable spannable, long j, InterfaceC371120Ea3 interfaceC371120Ea3, int i, int i2) {
        long jLIZIZ = C0FIR.LIZIZ(j);
        if (C392090FIu.LIZ(jLIZIZ, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(interfaceC371120Ea3.LJJIJIL(j)), false), i, i2, 33);
        } else {
            if (!C392090FIu.LIZ(jLIZIZ, 8589934592L)) {
                return;
            }
            spannable.setSpan(new RelativeSizeSpan(C0FIR.LIZJ(j)), i, i2, 33);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LJFF(Spannable spannable, C0FI8 c0fi8, List<C391860FHx<C0FI9>> list, InterfaceC371120Ea3 interfaceC371120Ea3, Function4<? super C0FOV, ? super C387540F1h, ? super C0FD4, ? super C0FIK, ? extends Typeface> function4) {
        C0FI9 c0fi9;
        MetricAffectingSpan metricAffectingSpan;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C391860FHx<C0FI9> c391860FHx = list.get(i);
            C391860FHx<C0FI9> c391860FHx2 = c391860FHx;
            if (C391980FIj.LIZ(c391860FHx2.LIZ) || c391860FHx2.LIZ.LJ != null) {
                arrayList.add(c391860FHx);
            }
        }
        if (!C391980FIj.LIZ(c0fi8.LIZ) && c0fi8.LIZ.LJ == null) {
            c0fi9 = null;
        } else {
            C0FI9 c0fi92 = c0fi8.LIZ;
            c0fi9 = new C0FI9(0L, 0L, c0fi92.LIZJ, c0fi92.LIZLLL, c0fi92.LJ, c0fi92.LJFF, (String) null, 0L, (C369730EUu) null, (C0FIZ) null, (C0FIV) null, 0L, (C0FIX) null, (C0FD6) null, 65475);
        }
        ALambdaS630S0200000_8 aLambdaS630S0200000_8 = new ALambdaS630S0200000_8(spannable, (Spannable) function4, (Function4<? super C0FOV, ? super C387540F1h, ? super C0FD4, ? super C0FIK, ? extends Typeface>) 1);
        if (arrayList.size() <= 1) {
            if (!arrayList.isEmpty()) {
                aLambdaS630S0200000_8.invoke(LIZ(c0fi9, (C0FI9) ((C391860FHx) arrayList.get(0)).LIZ), Integer.valueOf(((C391860FHx) arrayList.get(0)).LIZIZ), Integer.valueOf(((C391860FHx) arrayList.get(0)).LIZJ));
            }
        } else {
            int size2 = arrayList.size();
            int i2 = size2 * 2;
            Integer[] numArr = new Integer[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                numArr[i3] = 0;
            }
            int size3 = arrayList.size();
            for (int i4 = 0; i4 < size3; i4++) {
                C391860FHx c391860FHx3 = (C391860FHx) arrayList.get(i4);
                numArr[i4] = Integer.valueOf(c391860FHx3.LIZIZ);
                numArr[i4 + size2] = Integer.valueOf(c391860FHx3.LIZJ);
            }
            ArraysKt___ArraysJvmKt.sort((Object[]) numArr);
            int iIntValue = ((Number) ArraysKt___ArraysKt.first(numArr)).intValue();
            for (int i5 = 0; i5 < i2; i5++) {
                int iIntValue2 = numArr[i5].intValue();
                if (iIntValue2 != iIntValue) {
                    int size4 = arrayList.size();
                    C0FI9 c0fi9LIZ = c0fi9;
                    for (int i6 = 0; i6 < size4; i6++) {
                        C391860FHx c391860FHx4 = (C391860FHx) arrayList.get(i6);
                        int i7 = c391860FHx4.LIZIZ;
                        int i8 = c391860FHx4.LIZJ;
                        if (i7 != i8 && C391840FHv.LIZIZ(iIntValue, iIntValue2, i7, i8)) {
                            c0fi9LIZ = LIZ(c0fi9LIZ, (C0FI9) c391860FHx4.LIZ);
                        }
                    }
                    if (c0fi9LIZ != null) {
                        aLambdaS630S0200000_8.invoke(c0fi9LIZ, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                    }
                    iIntValue = iIntValue2;
                }
            }
        }
        int size5 = list.size();
        boolean z = false;
        for (int i9 = 0; i9 < size5; i9++) {
            C391860FHx<C0FI9> c391860FHx5 = list.get(i9);
            int i10 = c391860FHx5.LIZIZ;
            int i11 = c391860FHx5.LIZJ;
            if (i10 >= 0 && i10 < spannable.length() && i11 > i10 && i11 <= spannable.length()) {
                int i12 = c391860FHx5.LIZIZ;
                int i13 = c391860FHx5.LIZJ;
                C0FI9 c0fi93 = c391860FHx5.LIZ;
                C369730EUu c369730EUu = c0fi93.LJIIIIZZ;
                if (c369730EUu != null) {
                    final float f = c369730EUu.LIZ;
                    spannable.setSpan(new MetricAffectingSpan(f) { // from class: X.0FJh
                        public final float a;

                        {
                            this.a = f;
                        }

                        @Override // android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint textPaint) {
                            textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.a);
                        }

                        @Override // android.text.style.MetricAffectingSpan
                        public final void updateMeasureState(TextPaint textPaint) {
                            textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.a);
                        }
                    }, i12, i13, 33);
                }
                LIZJ(spannable, c0fi93.LIZ(), i12, i13);
                C0F22 brush = c0fi93.LIZ.getBrush();
                float alpha = c0fi93.LIZ.getAlpha();
                if (brush != null) {
                    if (brush instanceof C0F4U) {
                        LIZJ(spannable, ((C0F4U) brush).LIZIZ, i12, i13);
                    } else if (brush instanceof C0F4T) {
                        spannable.setSpan(new ShaderBrushSpan((C0F4T) brush, alpha), i12, i13, 33);
                    }
                }
                C0FIX c0fix = c0fi93.LJIIL;
                if (c0fix != null) {
                    final boolean zLIZ = c0fix.LIZ(C0FIX.LIZJ);
                    final boolean zLIZ2 = c0fix.LIZ(C0FIX.LIZLLL);
                    spannable.setSpan(new CharacterStyle(zLIZ, zLIZ2) { // from class: X.0FIl
                        public final boolean LIZ;
                        public final boolean LIZIZ;

                        @Override // android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint textPaint) {
                            textPaint.setUnderlineText(this.LIZ);
                            textPaint.setStrikeThruText(this.LIZIZ);
                        }

                        {
                            this.LIZ = zLIZ;
                            this.LIZIZ = zLIZ2;
                        }
                    }, i12, i13, 33);
                }
                LIZLLL(spannable, c0fi93.LIZIZ, interfaceC371120Ea3, i12, i13);
                final String str = c0fi93.LJI;
                if (str != null) {
                    spannable.setSpan(new MetricAffectingSpan(str) { // from class: X.0FIt
                        public final String a;

                        {
                            this.a = str;
                        }

                        @Override // android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint textPaint) {
                            textPaint.setFontFeatureSettings(this.a);
                        }

                        @Override // android.text.style.MetricAffectingSpan
                        public final void updateMeasureState(TextPaint textPaint) {
                            textPaint.setFontFeatureSettings(this.a);
                        }
                    }, i12, i13, 33);
                }
                C0FIZ c0fiz = c0fi93.LJIIIZ;
                if (c0fiz != null) {
                    spannable.setSpan(new ScaleXSpan(c0fiz.LIZ), i12, i13, 33);
                    final float f2 = c0fiz.LIZIZ;
                    spannable.setSpan(new MetricAffectingSpan(f2) { // from class: X.0FIp
                        public final float a;

                        {
                            this.a = f2;
                        }

                        @Override // android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint textPaint) {
                            textPaint.setTextSkewX(this.a + textPaint.getTextSkewX());
                        }

                        @Override // android.text.style.MetricAffectingSpan
                        public final void updateMeasureState(TextPaint textPaint) {
                            textPaint.setTextSkewX(this.a + textPaint.getTextSkewX());
                        }
                    }, i12, i13, 33);
                }
                LJ(spannable, c0fi93.LJIIJ, i12, i13);
                long j = c0fi93.LJIIJJI;
                if (j != C0FBA.LJII) {
                    spannable.setSpan(new BackgroundColorSpan(C0FB9.LJII(j)), i12, i13, 33);
                }
                C0FD6 c0fd6 = c0fi93.LJIILIIL;
                if (c0fd6 != null) {
                    final int iLJII = C0FB9.LJII(c0fd6.LIZ);
                    final float fLIZLLL = C0EYM.LIZLLL(c0fd6.LIZIZ);
                    final float fLJ = C0EYM.LJ(c0fd6.LIZIZ);
                    final float f3 = c0fd6.LIZJ;
                    if (f3 == 0.0f) {
                        f3 = Float.MIN_VALUE;
                    }
                    spannable.setSpan(new CharacterStyle(fLIZLLL, fLJ, f3, iLJII) { // from class: X.0FIk
                        public final int LIZ;
                        public final float LIZIZ;
                        public final float LIZJ;
                        public final float LIZLLL;

                        @Override // android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint textPaint) {
                            textPaint.setShadowLayer(this.LIZLLL, this.LIZIZ, this.LIZJ, this.LIZ);
                        }

                        {
                            this.LIZ = iLJII;
                            this.LIZIZ = fLIZLLL;
                            this.LIZJ = fLJ;
                            this.LIZLLL = f3;
                        }
                    }, i12, i13, 33);
                }
                AbstractC390430FCk abstractC390430FCk = c0fi93.LJIILJJIL;
                if (abstractC390430FCk != null) {
                    spannable.setSpan(new C0FJM(abstractC390430FCk), i12, i13, 33);
                }
                C0FI9 c0fi94 = c391860FHx5.LIZ;
                if (C392090FIu.LIZ(C0FIR.LIZIZ(c0fi94.LJII), 4294967296L) || C392090FIu.LIZ(C0FIR.LIZIZ(c0fi94.LJII), 8589934592L)) {
                    z = true;
                }
            }
        }
        if (z) {
            int size6 = list.size();
            for (int i14 = 0; i14 < size6; i14++) {
                C391860FHx<C0FI9> c391860FHx6 = list.get(i14);
                int i15 = c391860FHx6.LIZIZ;
                int i16 = c391860FHx6.LIZJ;
                C0FI9 c0fi95 = c391860FHx6.LIZ;
                if (i15 >= 0 && i15 < spannable.length() && i16 > i15 && i16 <= spannable.length()) {
                    long j2 = c0fi95.LJII;
                    long jLIZIZ = C0FIR.LIZIZ(j2);
                    if (C392090FIu.LIZ(jLIZIZ, 4294967296L)) {
                        final float fLJJIJIL = interfaceC371120Ea3.LJJIJIL(j2);
                        metricAffectingSpan = new MetricAffectingSpan(fLJJIJIL) { // from class: X.0FIq
                            public final float a;

                            {
                                this.a = fLJJIJIL;
                            }

                            @Override // android.text.style.CharacterStyle
                            public final void updateDrawState(TextPaint textPaint) {
                                float textSize = textPaint.getTextSize() * textPaint.getTextScaleX();
                                if (textSize != 0.0f) {
                                    textPaint.setLetterSpacing(this.a / textSize);
                                }
                            }

                            @Override // android.text.style.MetricAffectingSpan
                            public final void updateMeasureState(TextPaint textPaint) {
                                float textSize = textPaint.getTextSize() * textPaint.getTextScaleX();
                                if (textSize != 0.0f) {
                                    textPaint.setLetterSpacing(this.a / textSize);
                                }
                            }
                        };
                    } else if (C392090FIu.LIZ(jLIZIZ, 8589934592L)) {
                        final float fLIZJ = C0FIR.LIZJ(j2);
                        metricAffectingSpan = new MetricAffectingSpan(fLIZJ) { // from class: X.0FIr
                            public final float a;

                            {
                                this.a = fLIZJ;
                            }

                            @Override // android.text.style.CharacterStyle
                            public final void updateDrawState(TextPaint textPaint) {
                                textPaint.setLetterSpacing(this.a);
                            }

                            @Override // android.text.style.MetricAffectingSpan
                            public final void updateMeasureState(TextPaint textPaint) {
                                textPaint.setLetterSpacing(this.a);
                            }
                        };
                    }
                    spannable.setSpan(metricAffectingSpan, i15, i16, 33);
                }
            }
        }
    }
}
