package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import androidx.core.graphics.drawable.DrawableCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rgf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1602220rgf extends ImageSpan implements InterfaceC1596920rY7 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public int h;
    public float i;
    public int j;
    public int k;
    public final Paint l;

    @Override // X.InterfaceC1596920rY7
    public final void LIZJ(int i) {
        this.c = i;
    }

    @Override // X.InterfaceC1596920rY7
    public final void LJFF(int i) {
        this.h = i;
    }

    @Override // X.InterfaceC1596920rY7
    public final void LJI(boolean z) {
        this.g = z;
    }

    @Override // X.InterfaceC1596920rY7
    public final void Q8(int i) {
        this.d = i;
    }

    @Override // X.InterfaceC1596920rY7
    public final void LJ(int i) {
        this.j = i;
        this.l.setColor(i);
    }

    @Override // X.InterfaceC1596920rY7
    public final void LJII(float f) {
        this.i = f;
        this.l.setStrokeWidth(f);
    }

    @Override // X.InterfaceC1596920rY7
    public final void LIZLLL(int i) {
        this.k = i;
        if (i != 0 && getDrawable() != null) {
            DrawableCompat.setTint(getDrawable(), this.k);
        }
    }

    @Override // X.InterfaceC1596920rY7
    public final void setAlpha(int i) {
        if (getDrawable() != null && i != DrawableCompat.getAlpha(getDrawable())) {
            Drawable drawable = getDrawable();
            Intrinsics.checkNotNullExpressionValue(drawable, "drawable");
            drawable.setAlpha(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1602220rgf(Drawable drawable) {
        super(drawable);
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.a = drawable.getBounds().width();
        this.b = drawable.getBounds().height();
        this.c = 1;
        Paint paint = new Paint();
        paint.setColor(this.j);
        paint.setStrokeWidth(this.i);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        this.l = paint;
    }

    public final int LJIIIZ(Paint.FontMetricsInt fm) {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(fm, "fm");
        switch (this.c) {
            case 1:
                i = (fm.bottom + fm.top) / 2;
                i2 = this.b / 2;
                i3 = i - i2;
                break;
            case 2:
                i = (fm.descent + fm.ascent) / 2;
                i2 = this.b / 2;
                i3 = i - i2;
                break;
            case 3:
                i3 = -this.b;
                break;
            case 4:
                i3 = fm.descent - this.b;
                break;
            case 5:
                i3 = fm.top;
                break;
            case 6:
                i3 = fm.ascent;
                break;
            default:
                i = (fm.bottom + fm.top) / 2;
                i2 = this.b / 2;
                i3 = i - i2;
                break;
        }
        return i3 + this.d;
    }

    public void LIZ(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // X.InterfaceC1596920rY7
    public final void LIZIZ(int i, int i2) {
        this.e = i;
        this.f = i2;
    }

    public void LJIIIIZZ(Canvas canvas, CharSequence charSequence, int i, int i2, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
        }
        Drawable drawable2 = getDrawable();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        int i3 = this.a + this.e + this.f;
        if (fontMetricsInt != null) {
            int iLJIIIZ = LJIIIZ(fontMetricsInt);
            fontMetricsInt.top = iLJIIIZ;
            fontMetricsInt.ascent = iLJIIIZ;
            int i4 = this.b;
            fontMetricsInt.bottom = i4 + iLJIIIZ;
            fontMetricsInt.descent = i4 + iLJIIIZ;
        }
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r13, java.lang.CharSequence r14, int r15, int r16, float r17, int r18, int r19, int r20, android.graphics.Paint r21) {
        /*
            r12 = this;
            r4 = r17
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "paint"
            r1 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r13.save()
            int r0 = r12.e
            float r0 = (float) r0
            float r4 = r4 + r0
            r0 = r19
            float r3 = (float) r0
            android.graphics.Paint$FontMetricsInt r2 = r1.getFontMetricsInt()
            java.lang.String r0 = "paint.fontMetricsInt"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            int r0 = r12.LJIIIZ(r2)
            float r0 = (float) r0
            float r3 = r3 + r0
            r13.translate(r4, r3)
            int r3 = r12.b
            if (r3 <= 0) goto L8c
            int r2 = r12.a
            if (r2 <= 0) goto L8c
            boolean r0 = r12.g
            if (r0 == 0) goto L87
            int r0 = java.lang.Math.min(r3, r2)
            int r0 = r0 / 2
        L3c:
            float r9 = (float) r0
        L3d:
            int r0 = r12.j
            r4 = 0
            if (r0 == 0) goto L85
            float r2 = r12.i
            float r0 = (float) r4
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L85
            r3 = 1
        L4a:
            float r0 = (float) r4
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 > 0) goto L6a
            if (r3 != 0) goto L6a
            r4 = 0
        L52:
            int r15 = r12.a
            int r0 = r12.b
            r17 = r1
            r16 = r0
            r12.LJIIIIZZ(r13, r14, r15, r16, r17)
            if (r3 == 0) goto L66
            if (r4 == 0) goto L66
            android.graphics.Paint r0 = r12.l
            r13.drawPath(r4, r0)
        L66:
            r13.restore()
            return
        L6a:
            android.graphics.Path r4 = new android.graphics.Path
            r4.<init>()
            r5 = 0
            int r0 = r12.a
            float r7 = (float) r0
            int r0 = r12.b
            float r8 = (float) r0
            android.graphics.Path$Direction r11 = android.graphics.Path.Direction.CW
            r6 = r5
            r10 = r9
            r4.addRoundRect(r5, r6, r7, r8, r9, r10, r11)
            if (r2 <= 0) goto L52
            if (r4 == 0) goto L52
            r13.clipPath(r4)
            goto L52
        L85:
            r3 = 0
            goto L4a
        L87:
            int r0 = r12.h
            if (r0 <= 0) goto L8c
            goto L3c
        L8c:
            r9 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1602220rgf.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
    }
}
