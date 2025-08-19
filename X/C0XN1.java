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
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XN1, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XN1 extends MetricAffectingSpan implements LeadingMarginSpan, TypingFreeSpan {
    public final MarkwonTheme a;
    public final float b;
    public final int c;
    public final Integer d;
    public final int e;
    public final Paint f;
    public final Paint g;

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        return this.a.LJIILLIIL;
    }

    public C0XN1(MarkwonTheme theme, float f, int i, Integer num, int i2) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.a = theme;
        this.b = f;
        this.c = i;
        this.d = num;
        this.e = i2;
        new Rect();
        this.f = new Paint(1);
        this.g = new Paint(1);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas c, Paint p, int i, int i2, int i3, int i4, int i5, CharSequence text, int i6, int i7, boolean z, Layout layout) {
        int i8;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (i6 == i7) {
            return;
        }
        this.f.setStyle(Paint.Style.FILL);
        int width = layout.getWidth();
        if (i2 > 0) {
            i8 = i;
            i = width;
        } else {
            i8 = i - width;
        }
        int iLIZ = C0XN2.LIZ(Double.valueOf(0.5d));
        Integer num = this.d;
        if (num != null && i6 == num.intValue()) {
            Path path = new Path();
            float f = i - i8;
            float f2 = this.b;
            float f3 = i8;
            path.moveTo(f3 + f2, i3);
            float f4 = f - (2 * f2);
            path.rLineTo(f4, 0.0f);
            path.rQuadTo(f2, 0.0f, f2, f2);
            float f5 = (i5 - i3) - f2;
            path.rLineTo(0.0f, f5);
            path.rLineTo(-f, 0.0f);
            float f6 = -f5;
            path.rLineTo(0.0f, f6);
            float f7 = -f2;
            path.rQuadTo(0.0f, f7, f2, f7);
            path.close();
            this.f.setColor(this.c);
            c.drawPath(path, this.f);
            Path path2 = new Path();
            this.g.setColor(this.e);
            this.g.setStyle(Paint.Style.STROKE);
            this.g.setStrokeWidth(iLIZ);
            path2.moveTo(f3, i5);
            path2.rLineTo(0.0f, f6);
            path2.rQuadTo(0.0f, f7, f2, f7);
            path2.rLineTo(f4, 0.0f);
            path2.rQuadTo(f2, 0.0f, f2, f2);
            path2.rLineTo(0.0f, f5);
            c.drawPath(path2, this.g);
        }
    }
}
