package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.utils.ColorUtils;

/* renamed from: X.1Epl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297581Epl extends MetricAffectingSpan implements LeadingMarginSpan {
    public final MarkwonTheme a;
    public final Rect b = AbstractC2297601Epn.LIZ;
    public final Paint c = AbstractC2297601Epn.LIZJ;

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        return this.a.LJIILLIIL;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        this.a.LIZ(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        this.a.LIZ(textPaint);
    }

    public C2297581Epl(MarkwonTheme markwonTheme) {
        this.a = markwonTheme;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int width;
        this.c.setStyle(Paint.Style.FILL);
        Paint paint2 = this.c;
        MarkwonTheme markwonTheme = this.a;
        int iApplyAlpha = markwonTheme.LJIILL;
        if (iApplyAlpha == 0 && (iApplyAlpha = markwonTheme.LJIILJJIL) == 0) {
            iApplyAlpha = ColorUtils.applyAlpha(paint.getColor(), 25);
        }
        paint2.setColor(iApplyAlpha);
        if (i2 > 0) {
            width = canvas.getWidth();
        } else {
            width = i;
            i -= canvas.getWidth();
        }
        this.b.set(i, i3, width, i5);
        canvas.drawRect(this.b, this.c);
    }
}
