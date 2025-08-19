package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import com.bytedance.android.live.core.widget.text.ILiveSpan;

/* renamed from: X.08gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2225308gy extends ImageSpan implements ILiveSpan {
    public int a;
    public int b;
    public String c;

    @Override // com.bytedance.android.live.core.widget.text.ILiveSpan
    public final int LIZ() {
        return 1;
    }

    @Override // com.bytedance.android.live.core.widget.text.ILiveSpan
    public final /* synthetic */ boolean canIgnoreEmojiSpanReplace() {
        return ILiveSpan.CC.$default$canIgnoreEmojiSpanReplace(this);
    }

    @Override // com.bytedance.android.live.core.widget.text.ILiveSpan
    public final String getDesc() {
        return this.c;
    }

    public C2225308gy(Drawable drawable) {
        super(drawable);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Rect bounds = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i3 = fontMetricsInt2.bottom - fontMetricsInt2.top;
            int i4 = (bounds.bottom - bounds.top) / 2;
            int i5 = i3 / 4;
            int i6 = i4 - i5;
            int i7 = -(i4 + i5);
            fontMetricsInt.ascent = i7;
            fontMetricsInt.top = i7;
            fontMetricsInt.bottom = i6;
            fontMetricsInt.descent = i6;
        }
        return bounds.right + this.a + this.b;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable = getDrawable();
        canvas.save();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        canvas.translate(f + this.a, (int) (((((fontMetricsInt.descent + i4) + (i4 + fontMetricsInt.ascent)) / 2) - (drawable.getBounds().bottom / 2)) + 0.5f));
        drawable.draw(canvas);
        canvas.restore();
    }
}
