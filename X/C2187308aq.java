package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;

/* renamed from: X.08aq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2187308aq extends ImageSpan {
    public static int b;
    public WeakReference<Drawable> a;

    public C2187308aq(Context context) {
        super(context, R.drawable.__res_0x7f080f5c);
        b = (int) UIUtils.dip2Px(context, 2.0f);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Drawable drawable;
        WeakReference<Drawable> weakReference = this.a;
        if (weakReference == null || (drawable = weakReference.get()) == null) {
            drawable = getDrawable();
            this.a = new WeakReference<>(drawable);
        }
        Rect bounds = drawable.getBounds();
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt();
            int i3 = (-bounds.bottom) - ((paint.getFontMetricsInt().ascent - paint.getFontMetricsInt().top) + b);
            fontMetricsInt.ascent = i3;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i3;
            fontMetricsInt.bottom = 0;
        }
        return bounds.right;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable;
        WeakReference<Drawable> weakReference = this.a;
        if (weakReference == null || (drawable = weakReference.get()) == null) {
            drawable = getDrawable();
            this.a = new WeakReference<>(drawable);
        }
        canvas.save();
        canvas.translate(f, ((i3 + paint.getFontMetricsInt().ascent) - paint.getFontMetricsInt().top) + b);
        drawable.draw(canvas);
        canvas.restore();
    }
}
