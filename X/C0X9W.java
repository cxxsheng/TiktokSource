package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0X9W, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X9W implements LeadingMarginSpan {
    public static final int d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final int a;
    public final Paint b;
    public final Paint c;

    public C0X9W() {
        Paint paint = new Paint();
        this.b = paint;
        Paint paint2 = new Paint();
        this.c = paint2;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(C0X9X.LIZIZ);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setTextSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        paint2.setColor(C0X9X.LIZ);
        this.a = ((int) paint2.measureText("作者")) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        if (z) {
            return this.a + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return 0;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!z) {
            return;
        }
        int i8 = d;
        int i9 = i3 - i8;
        int i10 = i5 + i8;
        float f = (i10 - i9) / 2;
        canvas.drawRoundRect(i, i9, this.a + i, i10, f, f, this.b);
        canvas.drawText("作者", i + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), (((i9 + i10) / 2) + ((this.c.getFontMetrics().descent - this.c.getFontMetrics().ascent) / 2)) - this.c.getFontMetrics().descent, this.c);
    }
}
