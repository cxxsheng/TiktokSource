package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08bH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2190008bH extends ImageSpan {
    public final int a;
    public final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2190008bH(Drawable drawable, int i, int i2) {
        super(drawable, 2);
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.a = i;
        this.b = i2;
    }

    public /* synthetic */ C2190008bH(Drawable drawable, int i, int i2, int i3) {
        this(drawable, (i2 & 2) != 0 ? 0 : i, 0);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        return this.a + super.getSize(paint, text, i, i2, fontMetricsInt) + this.b;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Drawable drawable = getDrawable();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i6 = ((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - (drawable.getBounds().bottom / 2);
        canvas.save();
        canvas.translate(f + this.a, i6);
        drawable.draw(canvas);
        canvas.restore();
    }
}
