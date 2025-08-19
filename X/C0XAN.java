package X;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.util.TypedValue;
import android.widget.TextView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XAN, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XAN extends CharacterStyle implements C1CSY {
    public final float a;
    public final Paint b;

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
    }

    public C0XAN(int i) {
        float fApplyDimension = TypedValue.applyDimension(1, 2.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float fApplyDimension2 = TypedValue.applyDimension(1, 1.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float fApplyDimension3 = TypedValue.applyDimension(1, 5.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float fApplyDimension4 = TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.a = fApplyDimension3;
        Paint paint = new Paint();
        paint.setColor(i);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(fApplyDimension4);
        paint.setAntiAlias(true);
        paint.setPathEffect(new DashPathEffect(new float[]{fApplyDimension, fApplyDimension2}, 0.0f));
        this.b = paint;
    }

    @Override // X.C1CSW
    public final void LIZ(TextView textView, Canvas canvas, float f, float f2, int i, Layout layout) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(layout, "layout");
        float lineBaseline = layout.getLineBaseline(i) + this.a;
        canvas.drawLine(f, lineBaseline, f2, lineBaseline, this.b);
    }
}
