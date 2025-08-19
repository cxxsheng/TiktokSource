package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import io.noties.markwon.core.MarkwonTheme;

/* renamed from: X.1Epp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297621Epp implements LeadingMarginSpan {
    public final MarkwonTheme a;
    public final Rect b = AbstractC2297601Epn.LIZ;
    public final Paint c = AbstractC2297601Epn.LIZJ;

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        return 0;
    }

    public C2297621Epp(MarkwonTheme markwonTheme) {
        this.a = markwonTheme;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int width;
        int i8 = i3 + ((i5 - i3) / 2);
        this.c.set(paint);
        this.a.applyThematicBreakStyle(this.c);
        int strokeWidth = (int) ((((int) (this.c.getStrokeWidth() + 0.5f)) / 2.0f) + 0.5f);
        if (i2 > 0) {
            width = canvas.getWidth();
        } else {
            width = i;
            i -= canvas.getWidth();
        }
        this.b.set(i, i8 - strokeWidth, width, i8 + strokeWidth);
        canvas.drawRect(this.b, this.c);
    }
}
