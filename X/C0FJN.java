package X;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;

/* renamed from: X.0FJN, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FJN implements InterfaceC369350ETi {
    public final Paint LIZ;
    public int LIZIZ = 3;
    public Shader LIZJ;
    public C0FD9 LIZLLL;
    public InterfaceC369410ETo LJ;

    @Override // X.InterfaceC369350ETi
    public final InterfaceC369410ETo LJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC369350ETi
    public final int LJI() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC369350ETi
    public final Paint LJIIIIZZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC369350ETi
    public final C0FD9 getColorFilter() {
        return this.LIZLLL;
    }

    public final void LJIIJ() {
        this.LIZ.setAntiAlias(true);
    }

    @Override // X.InterfaceC369350ETi
    public final float getStrokeWidth() {
        return this.LIZ.getStrokeWidth();
    }

    @Override // X.InterfaceC369350ETi
    public final long LIZ() {
        return C0FB9.LIZIZ(this.LIZ.getColor());
    }

    @Override // X.InterfaceC369350ETi
    public final float getAlpha() {
        return this.LIZ.getAlpha() / 255.0f;
    }

    @Override // X.InterfaceC369350ETi
    public final void LJIIIZ(Shader shader) {
        this.LIZJ = shader;
        this.LIZ.setShader(shader);
    }

    @Override // X.InterfaceC369350ETi
    public final void setStrokeWidth(float f) {
        this.LIZ.setStrokeWidth(f);
    }

    public C0FJN(Paint paint) {
        this.LIZ = paint;
    }

    @Override // X.InterfaceC369350ETi
    public final void LIZIZ(int i) {
        Paint.Style style;
        Paint paint = this.LIZ;
        if (i == 1) {
            style = Paint.Style.STROKE;
        } else {
            style = Paint.Style.FILL;
        }
        paint.setStyle(style);
    }

    @Override // X.InterfaceC369350ETi
    public final void LJFF(C0FD9 c0fd9) {
        ColorFilter colorFilter;
        this.LIZLLL = c0fd9;
        Paint paint = this.LIZ;
        if (c0fd9 != null) {
            colorFilter = c0fd9.LIZ;
        } else {
            colorFilter = null;
        }
        paint.setColorFilter(colorFilter);
    }

    @Override // X.InterfaceC369350ETi
    public final void LJII(long j) {
        this.LIZ.setColor(C0FB9.LJII(j));
    }

    @Override // X.InterfaceC369350ETi
    public final void setAlpha(float f) {
        this.LIZ.setAlpha((int) Math.rint(f * 255.0f));
    }

    @Override // X.InterfaceC369350ETi
    public final void LIZLLL(InterfaceC369410ETo interfaceC369410ETo) {
        PathEffect pathEffect;
        Paint paint = this.LIZ;
        C369400ETn c369400ETn = (C369400ETn) interfaceC369410ETo;
        if (c369400ETn != null) {
            pathEffect = c369400ETn.LIZIZ;
        } else {
            pathEffect = null;
        }
        paint.setPathEffect(pathEffect);
        this.LJ = interfaceC369410ETo;
    }

    public final void LJIIJJI(int i) {
        Paint.Cap cap;
        Paint paint = this.LIZ;
        if (i == 2) {
            cap = Paint.Cap.SQUARE;
        } else if (i == 1) {
            cap = Paint.Cap.ROUND;
        } else if (i == 0) {
            cap = Paint.Cap.BUTT;
        } else {
            cap = Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    public final void LJIIL(int i) {
        Paint.Join join;
        Paint paint = this.LIZ;
        if (i == 0) {
            join = Paint.Join.MITER;
        } else if (i == 2) {
            join = Paint.Join.BEVEL;
        } else if (i == 1) {
            join = Paint.Join.ROUND;
        } else {
            join = Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    @Override // X.InterfaceC369350ETi
    public final void LIZJ(int i) {
        if (this.LIZIZ != i) {
            this.LIZIZ = i;
            Paint paint = this.LIZ;
            if (Build.VERSION.SDK_INT >= 29) {
                C0FJQ.LIZ.LIZ(paint, i);
            } else {
                paint.setXfermode(new PorterDuffXfermode(C2405171Iyu.LIZIZ(i)));
            }
        }
    }
}
