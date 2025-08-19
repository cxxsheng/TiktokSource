package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.utils.ColorUtils;

/* renamed from: X.1Eq9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297821Eq9 implements SpanFactory {
    public final int LIZ;
    public final int LIZIZ;

    public C2297821Eq9(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }

    @Override // io.noties.markwon.SpanFactory
    public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
        final MarkwonTheme markwonThemeTheme = markwonConfiguration.theme();
        final int i = this.LIZ;
        final int i2 = this.LIZIZ;
        return new LeadingMarginSpan(markwonThemeTheme, i, i2) { // from class: X.1Epm
            public final MarkwonTheme a;
            public final Rect b = AbstractC2297601Epn.LIZ;
            public final Paint c = AbstractC2297601Epn.LIZJ;
            public final Path d = new Path();
            public final int e;
            public final int f;

            @Override // android.text.style.LeadingMarginSpan
            public final int getLeadingMargin(boolean z) {
                int i3 = this.f;
                if (i3 <= 0) {
                    return this.a.LIZJ;
                }
                return i3;
            }

            {
                this.a = markwonThemeTheme;
                this.e = i;
                this.f = i2;
            }

            @Override // android.text.style.LeadingMarginSpan
            public final void drawLeadingMargin(Canvas canvas, Paint paint, int i3, int i4, int i5, int i6, int i7, CharSequence charSequence, int i8, int i9, boolean z, Layout layout) {
                int i10 = this.a.LIZLLL;
                if (i10 == 0) {
                    i10 = (int) ((r0.LIZJ * 0.25f) + 0.5f);
                }
                this.c.set(paint);
                MarkwonTheme markwonTheme = this.a;
                Paint paint2 = this.c;
                int iApplyAlpha = markwonTheme.LJ;
                if (iApplyAlpha == 0) {
                    iApplyAlpha = ColorUtils.applyAlpha(paint2.getColor(), 25);
                }
                paint2.setStyle(Paint.Style.FILL);
                paint2.setColor(iApplyAlpha);
                int i11 = i4 * i10;
                int i12 = i3 + i11;
                int i13 = i11 + i12;
                int iMin = Math.min(i12, i13);
                int iMax = Math.max(i12, i13);
                if (this.e > 0 && (charSequence instanceof Spanned)) {
                    Spanned spanned = (Spanned) charSequence;
                    if (spanned.getSpanStart(this) == i8) {
                        float f = iMin;
                        float f2 = i5;
                        float f3 = iMax;
                        float f4 = i7;
                        float f5 = this.e;
                        Path path = this.d;
                        RectF rectF = AbstractC2297601Epn.LIZIZ;
                        path.reset();
                        path.moveTo(f, f2 + f5);
                        float f6 = 2.0f * f5;
                        float f7 = f2 + f6;
                        rectF.set(f, f2, f + f6, f7);
                        path.arcTo(rectF, 180.0f, 90.0f);
                        path.lineTo(f3 - f5, f2);
                        rectF.set(f3 - f6, f2, f3, f7);
                        path.arcTo(rectF, 270.0f, 90.0f);
                        path.lineTo(f3, f4);
                        path.lineTo(f, f4);
                        path.close();
                        canvas.drawPath(path, this.c);
                        return;
                    }
                    if (spanned.getSpanEnd(this) == i9) {
                        float f8 = iMin;
                        float f9 = i5;
                        float f10 = iMax;
                        float f11 = i7;
                        float f12 = this.e;
                        Path path2 = this.d;
                        RectF rectF2 = AbstractC2297601Epn.LIZIZ;
                        path2.reset();
                        path2.moveTo(f8, f9);
                        path2.lineTo(f10, f9);
                        path2.lineTo(f10, f11 - f12);
                        float f13 = 2.0f * f12;
                        float f14 = f11 - f13;
                        rectF2.set(f10 - f13, f14, f10, f11);
                        path2.arcTo(rectF2, 0.0f, 90.0f);
                        path2.lineTo(f12 + f8, f11);
                        rectF2.set(f8, f14, f13 + f8, f11);
                        path2.arcTo(rectF2, 90.0f, 90.0f);
                        path2.close();
                        canvas.drawPath(path2, this.c);
                        return;
                    }
                    this.b.set(iMin, i5, iMax, i7);
                    canvas.drawRect(this.b, this.c);
                    return;
                }
                this.b.set(iMin, i5, iMax, i7);
                canvas.drawRect(this.b, this.c);
            }
        };
    }
}
