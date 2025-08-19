package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Bc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1098104Bc extends DynamicDrawableSpan {
    public final Context a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public WeakReference<Drawable> g;

    @Override // android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        Drawable drawable = ContextCompat.getDrawable(this.a, this.b);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            return drawable;
        }
        return null;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(paint, "paint");
        WeakReference<Drawable> weakReference = this.g;
        if (weakReference == null || (drawable = weakReference.get()) == null) {
            drawable = getDrawable();
            this.g = new WeakReference<>(drawable);
        }
        if (drawable == null) {
            return 0;
        }
        Rect bounds = drawable.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "d.getBounds()");
        if (fontMetricsInt != null) {
            int i3 = -bounds.bottom;
            fontMetricsInt.ascent = i3;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i3;
            fontMetricsInt.bottom = 0;
        }
        return bounds.right + this.d + this.e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1098104Bc(Context context, int i, int i2, int i3, int i4, boolean z) {
        super(1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = z;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable;
        int i6;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        WeakReference<Drawable> weakReference = this.g;
        if (weakReference == null || (drawable = weakReference.get()) == null) {
            drawable = getDrawable();
            this.g = new WeakReference<>(drawable);
            if (drawable == null) {
                return;
            }
        }
        canvas.save();
        int iHeight = i5 - drawable.getBounds().bottom;
        int i7 = ((DynamicDrawableSpan) this).mVerticalAlignment;
        if (i7 == 1) {
            iHeight -= paint.getFontMetricsInt().descent;
        } else if (i7 == 2) {
            iHeight = (i3 + ((i5 - i3) / 2)) - (drawable.getBounds().height() / 2);
        }
        canvas.translate(f + this.e, iHeight - this.c);
        if (this.f) {
            i6 = 255;
        } else {
            i6 = NitaOptAB.OPEN_ALL;
        }
        drawable.setAlpha(i6);
        drawable.draw(canvas);
        canvas.restore();
    }
}
