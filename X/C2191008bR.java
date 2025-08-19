package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;

/* renamed from: X.08bR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2191008bR extends ImageSpan {
    public int a;
    public WeakReference<Drawable> b;

    public C2191008bR(FragmentActivity fragmentActivity) {
        super(fragmentActivity, R.drawable.__res_0x7f085175, 0);
    }

    public C2191008bR(Drawable drawable, int i) {
        super(drawable, i);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Drawable drawable;
        WeakReference<Drawable> weakReference = this.b;
        if (weakReference == null || (drawable = weakReference.get()) == null) {
            drawable = getDrawable();
            this.b = new WeakReference<>(drawable);
        }
        return drawable.getBounds().right + this.a;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable = getDrawable();
        canvas.save();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = i4;
        canvas.translate(f + this.a, ((((fontMetrics.ascent + f2) + f2) + fontMetrics.descent) / 2.0f) - ((drawable.getBounds().top + drawable.getBounds().bottom) / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }
}
