package X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.04Fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1110004Fr extends ReplacementSpan implements InterfaceC819010Vxo {
    public final int a;
    public final Drawable b;
    public boolean c;

    public C1110004Fr(Drawable drawable, int i) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.a = i;
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        this.b = drawableMutate;
    }

    @Override // X.InterfaceC819010Vxo
    public void onTouchEvent(View widget, MotionEvent event, TextExtraStruct textExtraStruct) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return;
            }
            this.c = false;
            return;
        }
        this.c = true;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int iMeasureText;
        Intrinsics.checkNotNullParameter(paint, "paint");
        Rect bounds = this.b.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        if (TextUtils.isEmpty(charSequence)) {
            iMeasureText = 0;
        } else {
            iMeasureText = (int) paint.measureText(charSequence, i, i2);
        }
        return (iMeasureText + bounds.right) - bounds.left;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (charSequence != null && charSequence.length() != 0) {
            canvas.save();
            int iArgb = this.a;
            if (this.c) {
                iArgb = Color.argb(MathKt__MathJVMKt.roundToInt(Color.alpha(iArgb) * 0.75f), Color.red(iArgb), Color.green(iArgb), Color.blue(iArgb));
            }
            TextPaint textPaint = new TextPaint(paint);
            textPaint.setAntiAlias(true);
            textPaint.setFakeBoldText(true);
            textPaint.setColor(iArgb);
            textPaint.setTypeface(Typeface.defaultFromStyle(1));
            canvas.drawText(charSequence, i, i2, f + this.b.getBounds().right, i4, textPaint);
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            canvas.translate(f, (((fontMetricsInt.bottom - fontMetricsInt.top) - this.b.getBounds().bottom) / 2) + fontMetricsInt.top + i4);
            Drawable drawable = this.b;
            if (this.c) {
                i6 = 191;
            } else {
                i6 = 255;
            }
            drawable.setAlpha(i6);
            this.b.draw(canvas);
            canvas.restore();
        }
    }
}
