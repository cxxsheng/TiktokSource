package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.utils.ColorUtils;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: X.1Epo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2297611Epo extends MetricAffectingSpan implements LeadingMarginSpan {
    public final MarkwonTheme a;
    public final Rect b = AbstractC2297601Epn.LIZ;
    public final Paint c = AbstractC2297601Epn.LIZJ;
    public final int d;

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        return 0;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        LIZ(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        LIZ(textPaint);
    }

    public final void LIZ(TextPaint textPaint) {
        MarkwonTheme markwonTheme = this.a;
        int i = this.d;
        Typeface typeface = markwonTheme.LJIJJLI;
        if (typeface == null) {
            textPaint.setFakeBoldText(true);
        } else {
            textPaint.setTypeface(typeface);
        }
        float[] fArr = markwonTheme.LJIL;
        if (fArr == null) {
            fArr = MarkwonTheme.LJJIII;
        }
        if (fArr.length >= i) {
            textPaint.setTextSize(textPaint.getTextSize() * fArr[i - 1]);
            return;
        }
        throw new IllegalStateException(String.format(Locale.US, "Supplied heading level: %d is invalid, where configured heading sizes are: `%s`", Integer.valueOf(i), Arrays.toString(fArr)));
    }

    public C2297611Epo(MarkwonTheme markwonTheme, int i) {
        this.a = markwonTheme;
        this.d = i;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int width;
        int i8 = this.d;
        if ((i8 == 1 || i8 == 2) && (charSequence instanceof Spanned) && ((Spanned) charSequence).getSpanEnd(this) == i7) {
            this.c.set(paint);
            MarkwonTheme markwonTheme = this.a;
            Paint paint2 = this.c;
            int iApplyAlpha = markwonTheme.LJIJJ;
            if (iApplyAlpha == 0) {
                iApplyAlpha = ColorUtils.applyAlpha(paint2.getColor(), 75);
            }
            paint2.setColor(iApplyAlpha);
            paint2.setStyle(Paint.Style.FILL);
            int i9 = markwonTheme.LJIJI;
            if (i9 >= 0) {
                paint2.setStrokeWidth(i9);
            }
            float strokeWidth = this.c.getStrokeWidth();
            if (strokeWidth > 0.0f) {
                int i10 = (int) ((i5 - strokeWidth) + 0.5f);
                if (i2 > 0) {
                    width = canvas.getWidth();
                } else {
                    width = i;
                    i -= canvas.getWidth();
                }
                this.b.set(i, i10, width, i5);
                canvas.drawRect(this.b, this.c);
            }
        }
    }
}
