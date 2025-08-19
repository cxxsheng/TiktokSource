package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.custom.TypingFreeSpan;
import io.noties.markwon.utils.ColorUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EpR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297381EpR extends MetricAffectingSpan implements LeadingMarginSpan, TypingFreeSpan {
    public final MarkwonTheme a;
    public final C2297371EpQ b;
    public final Rect c;
    public final Paint d;

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        return this.a.LJIILLIIL;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        this.a.LIZ(ds);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint p) {
        Intrinsics.checkNotNullParameter(p, "p");
        this.a.LIZ(p);
    }

    public C2297381EpR(MarkwonTheme theme, C2297371EpQ info) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(info, "info");
        this.a = theme;
        this.b = info;
        this.c = new Rect();
        this.d = new Paint(1);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas c, Paint p, int i, int i2, int i3, int i4, int i5, CharSequence text, int i6, int i7, boolean z, Layout layout) {
        int i8;
        int i9 = i;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(layout, "layout");
        int width = layout.getWidth();
        if (i2 > 0) {
            i8 = i9;
            i9 = width;
        } else {
            i8 = i9 - width;
        }
        if (this.b.LJI) {
            this.d.setStyle(Paint.Style.FILL);
            Paint paint = this.d;
            MarkwonTheme markwonTheme = this.a;
            int iApplyAlpha = markwonTheme.LJIILL;
            if (iApplyAlpha == 0 && (iApplyAlpha = markwonTheme.LJIILJJIL) == 0) {
                iApplyAlpha = ColorUtils.applyAlpha(p.getColor(), 25);
            }
            paint.setColor(iApplyAlpha);
            Integer num = this.b.LIZ;
            if (num != null && i6 == num.intValue()) {
                Path path = new Path();
                float f = i9 - i8;
                float f2 = this.b.LIZLLL;
                path.moveTo(i8 + f2, i3);
                path.rLineTo(f - (2 * f2), 0.0f);
                path.rQuadTo(f2, 0.0f, f2, f2);
                float f3 = (i5 - i3) - f2;
                path.rLineTo(0.0f, f3);
                path.rLineTo(-f, 0.0f);
                path.rLineTo(0.0f, -f3);
                float f4 = -f2;
                path.rQuadTo(0.0f, f4, f2, f4);
                path.close();
                this.d.setColor(this.b.LIZJ);
                c.drawPath(path, this.d);
            } else {
                Integer num2 = this.b.LIZIZ;
                if (num2 != null && i7 == num2.intValue()) {
                    Path path2 = new Path();
                    float f5 = i9 - i8;
                    float f6 = this.b.LIZLLL;
                    path2.moveTo(i8, i3);
                    path2.rLineTo(f5, 0.0f);
                    float f7 = (i5 - i3) - f6;
                    path2.rLineTo(0.0f, f7);
                    float f8 = -f6;
                    path2.rQuadTo(0.0f, f6, f8, f6);
                    path2.rLineTo(-(f5 - (2 * f6)), 0.0f);
                    path2.rQuadTo(f8, 0.0f, f8, f8);
                    path2.rLineTo(0.0f, -f7);
                    path2.close();
                    c.drawPath(path2, this.d);
                } else {
                    this.c.set(i8, i3, i9, i5);
                    c.drawRect(this.c, this.d);
                }
            }
        }
        C2297371EpQ c2297371EpQ = this.b;
        if (c2297371EpQ.LJFF != 0 && c2297371EpQ.LJ != 0.0f) {
            this.d.setStyle(Paint.Style.STROKE);
            this.d.setStrokeWidth(this.b.LJ);
            this.d.setColor(this.b.LJFF);
            Integer num3 = this.b.LIZ;
            if (num3 != null && i6 == num3.intValue()) {
                Path path3 = new Path();
                float f9 = this.b.LIZLLL;
                path3.moveTo(i8, i5);
                float f10 = (i5 - i3) - f9;
                path3.rLineTo(0.0f, -f10);
                float f11 = -f9;
                path3.rQuadTo(0.0f, f11, f9, f11);
                path3.rLineTo((i9 - i8) - (2 * f9), 0.0f);
                path3.rQuadTo(f9, 0.0f, f9, f9);
                path3.rLineTo(0.0f, f10);
                c.drawPath(path3, this.d);
                return;
            }
            Integer num4 = this.b.LIZIZ;
            if (num4 != null && i7 == num4.intValue()) {
                Path path4 = new Path();
                float f12 = this.b.LIZLLL;
                path4.moveTo(i8, i3);
                float f13 = (i5 - i3) - f12;
                path4.rLineTo(0.0f, f13);
                path4.rQuadTo(0.0f, f12, f12, f12);
                path4.rLineTo((i9 - i8) - (2 * f12), 0.0f);
                path4.rQuadTo(f12, 0.0f, f12, -f12);
                path4.rLineTo(0.0f, -f13);
                c.drawPath(path4, this.d);
                return;
            }
            float f14 = i8;
            float f15 = i3;
            float f16 = i5;
            c.drawLine(f14, f15, f14, f16, this.d);
            float f17 = i9;
            c.drawLine(f17, f15, f17, f16, this.d);
        }
    }
}
