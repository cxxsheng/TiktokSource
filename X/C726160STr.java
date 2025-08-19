package X;

import X.C726160STr;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0STr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726160STr {
    public static final float LJIIIIZZ = C0SW2.LIZ(8.0f);
    public static final float LJIIIZ = C0SW2.LIZ(12.0f);
    public static final float LJIIJ = C0SW2.LIZ(8.0f);
    public static final float LJIIJJI = C0SW2.LIZ(3.0f);
    public final InterfaceC726240STz LIZ;
    public final Rect LIZIZ;
    public final Path LIZJ;
    public final RectF LIZLLL;
    public final Paint LJ;
    public final TextPaint LJFF;
    public int LJI;
    public float LJII;

    public C726160STr(InterfaceC726240STz view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = new Rect();
        this.LIZJ = new Path();
        this.LIZLLL = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        this.LJ = paint;
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(-1);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(LJIIJ);
        textPaint.setStrokeWidth(C0SW2.LIZ(1.0f));
        textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        textPaint.setStyle(Paint.Style.FILL);
        this.LJFF = textPaint;
    }

    public final void LIZ(int i, final Canvas canvas, String text) {
        View view;
        int measuredHeight;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Object obj = this.LIZ;
        if (obj instanceof View) {
            view = (View) obj;
        } else {
            view = null;
        }
        if (view != null) {
            measuredHeight = view.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        this.LJI = measuredHeight + C0SW2.LIZ(1.0f);
        this.LJFF.setColor(i);
        this.LJFF.getTextBounds(text, 0, text.length(), this.LIZIZ);
        float f = 2;
        float fWidth = this.LIZIZ.width() + (LJIIJJI * f);
        this.LJII = fWidth;
        RectF rectF = this.LIZLLL;
        float f2 = LJIIIIZZ;
        float f3 = this.LJI;
        float f4 = LJIIIZ;
        float f5 = (f3 - f4) / f;
        rectF.set(f2, f5, fWidth + f2, f5 + f4);
        this.LJ.setColor(-1);
        canvas.drawRect(this.LIZLLL, this.LJ);
        this.LJ.setColor(i);
        Function4<Float, Float, Float, Float, Unit> function4 = new Function4<Float, Float, Float, Float, Unit>() { // from class: com.ss.ugc.android.editor.track.fuctiontrack.TagPainter$drawCornerBackground$drawCorner$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Float f6, Float f7, Float f8, Float f9) {
                float fFloatValue = f6.floatValue();
                float fFloatValue2 = f7.floatValue();
                float fFloatValue3 = f8.floatValue();
                float fFloatValue4 = f9.floatValue();
                this.this$0.LIZJ.reset();
                this.this$0.LIZJ.moveTo(fFloatValue, fFloatValue2);
                this.this$0.LIZJ.lineTo(fFloatValue3 + fFloatValue, fFloatValue2);
                this.this$0.LIZJ.quadTo(fFloatValue, fFloatValue2, fFloatValue, fFloatValue4 + fFloatValue2);
                this.this$0.LIZJ.close();
                Canvas canvas2 = canvas;
                C726160STr c726160STr = this.this$0;
                canvas2.drawPath(c726160STr.LIZJ, c726160STr.LJ);
                return Unit.INSTANCE;
            }
        };
        Float fValueOf = Float.valueOf(f2);
        Float fValueOf2 = Float.valueOf((this.LJI - f4) / f);
        C0STW.U1.getClass();
        float f6 = C0SU6.LIZJ;
        function4.invoke(fValueOf, fValueOf2, Float.valueOf(f6), Float.valueOf(f6));
        float f7 = -f6;
        function4.invoke(Float.valueOf(f2), Float.valueOf((this.LJI + f4) / f), Float.valueOf(f6), Float.valueOf(f7));
        function4.invoke(Float.valueOf(this.LJII + f2), Float.valueOf((this.LJI - f4) / f), Float.valueOf(f7), Float.valueOf(f6));
        function4.invoke(Float.valueOf(this.LJII + f2), Float.valueOf((this.LJI + f4) / f), Float.valueOf(f7), Float.valueOf(f7));
        this.LIZJ.reset();
        canvas.drawText(text, (f2 + (this.LJII / f)) - (this.LIZIZ.width() / 2), (this.LJI / 2) + ((Math.abs(this.LJFF.ascent()) - this.LJFF.descent()) / f), this.LJFF);
    }
}
