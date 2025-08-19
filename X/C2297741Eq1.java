package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.core.spans.ListMarginInfo;
import io.noties.markwon.core.spans.MarkdownSpanInfo;

/* renamed from: X.1Eq1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2297741Eq1 implements LeadingMarginSpan {
    public final MarkwonTheme a;
    public final String b;
    public final Paint c;
    public int d;
    public final int e;
    public final boolean f;
    public final ListMarginInfo g;

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        int listMargin;
        ListMarginInfo listMarginInfo = this.g;
        if (listMarginInfo != null) {
            listMargin = listMarginInfo.getListMargin();
        } else {
            listMargin = this.a.LIZJ;
        }
        return Math.max(this.d, listMargin) + this.e;
    }

    public C2297741Eq1(MarkwonTheme markwonTheme, String str) {
        this.c = AbstractC2297601Epn.LIZJ;
        this.f = true;
        this.g = null;
        this.a = markwonTheme;
        this.b = str;
        this.e = 0;
    }

    public C2297741Eq1(MarkwonTheme markwonTheme, ListMarginInfo listMarginInfo, String str, int i, boolean z) {
        this.c = AbstractC2297601Epn.LIZJ;
        this.f = true;
        this.g = null;
        this.a = markwonTheme;
        this.g = listMarginInfo;
        this.b = str;
        this.e = i;
        this.f = z;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int listMargin;
        int i8;
        if (z && AbstractC2297511Epe.LIZ(charSequence, this, i6)) {
            this.c.set(paint);
            if (((MarkdownSpanInfo[]) ((Spanned) charSequence).getSpans(i6, Math.min(i6 + 1, i7), MarkdownSpanInfo.class)).length > 0) {
                this.c.setAlpha((int) (this.c.getAlpha() * (r1[0].getAlpha() / 255.0f)));
            }
            this.a.LIZJ(this.c, true);
            if (!this.f) {
                return;
            }
            int iMeasureText = (int) (this.c.measureText(this.b) + 0.5f);
            ListMarginInfo listMarginInfo = this.g;
            if (listMarginInfo != null) {
                listMargin = listMarginInfo.getListMargin();
            } else {
                listMargin = this.a.LIZJ;
            }
            if (iMeasureText > listMargin) {
                this.d = iMeasureText;
                listMargin = iMeasureText;
            } else {
                this.d = 0;
            }
            int i9 = listMargin + this.e;
            if (i2 > 0) {
                i8 = (i + (i9 * i2)) - iMeasureText;
            } else {
                i8 = i + (i2 * i9) + (i9 - iMeasureText);
            }
            canvas.drawText(this.b, i8, i4, this.c);
        }
    }
}
