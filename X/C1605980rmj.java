package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0rmj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605980rmj extends ImageSpan {
    public int a;
    public final Integer b;
    public boolean c;
    public final Paint.FontMetricsInt d;
    public int e;

    public C1605980rmj(Context context) {
        super(context, R.drawable.__res_0x7f08526c);
        this.d = new Paint.FontMetricsInt();
    }

    public C1605980rmj(Drawable drawable) {
        super(drawable);
        this.d = new Paint.FontMetricsInt();
        this.b = null;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Integer num = this.b;
        if (num != null && num.intValue() != i2 - i && this.c) {
            return 0;
        }
        Rect bounds = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            Paint.FontMetricsInt fontMetricsInt3 = this.d;
            fontMetricsInt3.leading = fontMetricsInt2.leading;
            fontMetricsInt3.top = fontMetricsInt2.top;
            fontMetricsInt3.bottom = fontMetricsInt2.bottom;
            fontMetricsInt3.ascent = fontMetricsInt2.ascent;
            fontMetricsInt3.descent = fontMetricsInt.descent;
            int i3 = -bounds.bottom;
            fontMetricsInt.ascent = i3;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i3;
            fontMetricsInt.bottom = this.e;
        }
        return bounds.right + this.a;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Integer num = this.b;
        if (num != null && num.intValue() != i2 - i && this.c) {
            this.c = false;
            return;
        }
        Drawable drawable = getDrawable();
        paint.getFontMetricsInt();
        canvas.save();
        if (f > 0.0f) {
            Paint.FontMetricsInt fontMetricsInt = this.d;
            canvas.translate(f + this.a, ((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - (drawable.getBounds().bottom / 2));
        } else {
            canvas.translate(f, i5 - drawable.getBounds().bottom);
        }
        drawable.draw(canvas);
        canvas.restore();
        Integer num2 = this.b;
        if (num2 != null && num2.intValue() != i2 - i) {
            this.c = true;
        }
    }
}
