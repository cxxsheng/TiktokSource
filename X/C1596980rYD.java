package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import com.bytedance.android.live.core.widget.text.ILiveSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rYD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1596980rYD extends ImageSpan implements ILiveSpan {
    public final Drawable a;
    public final int b;
    public final int c;
    public final float d;
    public final int e;

    public int LIZ() {
        return 3;
    }

    @Override // com.bytedance.android.live.core.widget.text.ILiveSpan
    public boolean canIgnoreEmojiSpanReplace() {
        return this instanceof C1582080rAB;
    }

    public String getDesc() {
        return " ";
    }

    @Override // android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1596980rYD(int i, int i2, Drawable spanDrawable) {
        super(spanDrawable);
        Intrinsics.checkNotNullParameter(spanDrawable, "spanDrawable");
        this.a = spanDrawable;
        this.b = i;
        this.c = i2;
        this.d = 1.0f;
        this.e = 1;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Drawable drawable = this.a;
        float f = this.d;
        if (f > 0.0f) {
            drawable.setBounds(0, 0, (int) (this.b * f), (int) (this.c * f));
        } else {
            drawable.setBounds(0, 0, this.b, this.c);
        }
        Rect bounds = drawable.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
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
        return bounds.right;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        float f2 = f + 0;
        Drawable drawable = this.a;
        float f3 = this.d;
        if (f3 > 0.0f) {
            drawable.setBounds(0, 0, (int) (this.b * f3), (int) (this.c * f3));
        } else {
            drawable.setBounds(0, 0, this.b, this.c);
        }
        canvas.save();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        canvas.translate(f2, (int) (((((fontMetricsInt.descent + i4) + (i4 + fontMetricsInt.ascent)) / 2) - (drawable.getBounds().bottom / 2)) + 0.5f));
        drawable.draw(canvas);
        canvas.restore();
    }
}
