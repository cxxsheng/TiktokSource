package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.style.ReplacementSpan;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h7J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195900h7J extends ReplacementSpan {
    public final Context a;
    public final C1164670gIw b;

    public C1195900h7J(Context context, C1164670gIw params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = context;
        this.b = params;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        int iMeasureText = (int) paint.measureText(text.subSequence(i, i2).toString());
        C1164670gIw c1164670gIw = this.b;
        return iMeasureText + c1164670gIw.LJ + c1164670gIw.LJII;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        int iMeasureText = (int) paint.measureText(text.subSequence(i, i2).toString());
        C1164670gIw c1164670gIw = this.b;
        int i6 = iMeasureText + c1164670gIw.LJ + c1164670gIw.LJII;
        canvas.save();
        int i7 = (int) f;
        C1164670gIw c1164670gIw2 = this.b;
        int i8 = c1164670gIw2.LIZIZ;
        int i9 = c1164670gIw2.LIZJ;
        int i10 = i3 - ((i8 - i9) / 2);
        int i11 = i5 + ((i8 - i9) / 2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(this.b.LJI);
        gradientDrawable.setColor(this.b.LJIIIIZZ);
        gradientDrawable.setBounds(new Rect(i7, i10, i6 + i7, i11));
        gradientDrawable.draw(canvas);
        float fDp2px = i7 + UnitUtils.dp2px(8.0d);
        float f2 = i4;
        canvas.drawText(text.toString(), i, i2, fDp2px, f2, paint);
        canvas.restore();
        canvas.save();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        canvas.translate(fDp2px + paint.measureText(text, i, i2) + UnitUtils.dp2px(2.0d), ((((fontMetrics.descent + f2) + f2) + fontMetrics.ascent) / 2) - (this.b.LJFF / 2));
        Drawable drawable = ContextCompat.getDrawable(this.a, this.b.LIZLLL);
        if (drawable != null) {
            C1164670gIw c1164670gIw3 = this.b;
            drawable.setBounds(new Rect(0, 0, c1164670gIw3.LJ, c1164670gIw3.LJFF));
            drawable.draw(canvas);
        }
        canvas.restore();
    }
}
