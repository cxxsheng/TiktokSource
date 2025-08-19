package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.text.TextSpanOpt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08o6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2269508o6 extends ReplacementSpan {
    public final int a;
    public int b;
    public final int c = Constants.LIZLLL;
    public TextPaint d;

    public C2269508o6(int i) {
        this.a = i;
    }

    public final TextPaint LIZ(Paint paint) {
        int iLIZ;
        TextPaint textPaint;
        if (!TextSpanOpt.LIZ() || (textPaint = this.d) == null) {
            this.d = new TextPaint(paint);
        } else {
            textPaint.set(paint);
        }
        TextPaint textPaint2 = this.d;
        if (textPaint2 != null) {
            textPaint2.setTextSize(UnitUtils.sp2px(10.0d));
        }
        if (this.a == 1) {
            iLIZ = C1043930dAC.LIZ(R.color.__res_0x7f060095);
        } else if (TiktokSkinHelper.isNightMode()) {
            iLIZ = C1043930dAC.LIZ(R.color.__res_0x7f060097);
        } else {
            iLIZ = C1043930dAC.LIZ(R.color.TextReverse3);
        }
        TextPaint textPaint3 = this.d;
        if (textPaint3 != null) {
            textPaint3.setColor(iLIZ);
        }
        TextPaint textPaint4 = this.d;
        if (textPaint4 == null) {
            return new TextPaint(paint);
        }
        return textPaint4;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        String strSubstring = text.toString().substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int iMeasureText = (int) LIZ(paint).measureText(strSubstring);
        this.b = iMeasureText;
        return iMeasureText + UnitUtils.dp2px(16.0d);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int iLIZ;
        boolean z;
        float fDp2px;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.FILL);
        int i6 = 1;
        if (this.a == 1) {
            iLIZ = C1043930dAC.LIZ(R.color.__res_0x7f060156);
        } else if (TiktokSkinHelper.isNightMode()) {
            iLIZ = C1043930dAC.LIZ(R.color.__res_0x7f060091);
        } else {
            iLIZ = C1043930dAC.LIZ(R.color.BGInputReverse);
        }
        paint2.setColor(iLIZ);
        paint2.setAntiAlias(true);
        String strSubstring = text.toString().substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        TextPaint textPaintLIZ = LIZ(paint);
        Paint.FontMetricsInt fontMetricsInt2 = textPaintLIZ.getFontMetricsInt();
        if (AppContextManager.INSTANCE.getApplicationContext().getResources().getDisplayMetrics().density < 4.0f) {
            z = true;
        } else {
            z = false;
        }
        int i7 = i5 - i3;
        if (z) {
            fDp2px = ((i7 - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2) + UnitUtils.dp2px(1.0d);
        } else {
            fDp2px = (i7 - (fontMetricsInt.descent - fontMetricsInt.ascent)) + 3.0f;
        }
        RectF rectF = new RectF(f + UnitUtils.dp2px(4.0d), i3 + fDp2px, (int) (f + this.b + UnitUtils.dp2px(12.0d)), i5 - fDp2px);
        float f2 = this.c;
        canvas.drawRoundRect(rectF, f2, f2, paint2);
        float fDp2px2 = f + UnitUtils.dp2px(8.0d);
        int i8 = fontMetricsInt.descent;
        int i9 = ((i8 - fontMetricsInt.ascent) / 2) - i8;
        int i10 = fontMetricsInt2.descent;
        int i11 = i4 - (i9 - (((i10 - fontMetricsInt2.ascent) / 2) - i10));
        if (!z) {
            i6 = 3;
        }
        canvas.drawText(strSubstring, fDp2px2, i11 - i6, textPaintLIZ);
    }
}
