package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.094p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23552094p extends C23553094q {
    public int a;
    public final Context b;
    public Paint c;
    public int d;
    public int e;
    public final boolean f;

    public C23552094p(final Context context) {
        new ImageSpan(context) { // from class: X.094q
            {
                super(context.getApplicationContext(), R.drawable.__res_0x7f0816d0);
            }
        };
        this.e = 11;
        this.f = true;
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(applicationContext.getResources(), R.color.__res_0x7f06091a);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return 0;
        }
        Rect bounds = drawable.getBounds();
        if (fontMetricsInt != null) {
            int i3 = -bounds.bottom;
            fontMetricsInt.ascent = i3;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i3;
            fontMetricsInt.bottom = 0;
        }
        return this.a + bounds.width();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable;
        if (charSequence != null && this.b != null && (drawable = getDrawable()) != null) {
            canvas.save();
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            int iHeight = ((((fontMetricsInt.descent - fontMetricsInt.ascent) - drawable.getBounds().height()) / 2) + (i4 + fontMetricsInt.ascent)) - 2;
            float f2 = 0;
            canvas.translate(f + f2 + f2, iHeight);
            drawable.draw(canvas);
            if (this.c == null) {
                Paint paint2 = new Paint(5);
                this.c = paint2;
                paint2.setTextSize(UIUtils.sp2px(this.b, this.e));
                this.c.setColor(this.d);
                this.c.setStyle(Paint.Style.FILL);
                this.c.setFakeBoldText(this.f);
                this.c.setTextAlign(Paint.Align.RIGHT);
            }
            CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
            Rect rect = new Rect();
            this.c.getTextBounds(charSequenceSubSequence.toString(), 0, charSequenceSubSequence.length(), rect);
            float fWidth = rect.width();
            Paint.FontMetricsInt fontMetricsInt2 = this.c.getFontMetricsInt();
            int length = charSequenceSubSequence.length();
            float fWidth2 = (drawable.getBounds().width() - ((drawable.getBounds().width() - fWidth) / 2.0f)) + f2;
            int i6 = drawable.getBounds().bottom;
            int i7 = fontMetricsInt2.bottom;
            int i8 = fontMetricsInt2.top;
            canvas.drawText(charSequenceSubSequence, 0, length, fWidth2, ((i6 - (i7 - i8)) / 2.0f) + Math.abs(i8) + f2, this.c);
            canvas.restore();
        }
    }
}
