package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392700FLd implements InterfaceC372460EcD {
    public Canvas LIZ = C0FB8.LIZ;
    public Rect LIZIZ;
    public Rect LIZJ;

    @Override // X.InterfaceC372460EcD
    public final void LJIIIIZZ() {
        C393480FOd.LIZ(this.LIZ, false);
    }

    @Override // X.InterfaceC372460EcD
    public final void LJIILJJIL() {
        C393480FOd.LIZ(this.LIZ, true);
    }

    @Override // X.InterfaceC372460EcD
    public final void restore() {
        this.LIZ.restore();
    }

    @Override // X.InterfaceC372460EcD
    public final void save() {
        this.LIZ.save();
    }

    @Override // X.InterfaceC372460EcD
    public final void LJIIIZ(float[] fArr) {
        if (!C369530EUa.LIZIZ(fArr)) {
            Matrix matrix = new Matrix();
            C392810FLo.LIZ(matrix, fArr);
            this.LIZ.concat(matrix);
        }
    }

    @Override // X.InterfaceC372460EcD
    public final void LIZ(float f, float f2) {
        this.LIZ.scale(f, f2);
    }

    @Override // X.InterfaceC372460EcD
    public final void LJII(float f, float f2) {
        this.LIZ.translate(f, f2);
    }

    @Override // X.InterfaceC372460EcD
    public final void LJIIL(C370530EXw c370530EXw, int i) {
        LJIIJ(c370530EXw.LIZ, c370530EXw.LIZIZ, c370530EXw.LIZJ, c370530EXw.LIZLLL, i);
    }

    @Override // X.InterfaceC372460EcD
    public final void LJIILL(C370530EXw c370530EXw, C0FJN c0fjn) {
        LIZLLL(c370530EXw.LIZ, c370530EXw.LIZIZ, c370530EXw.LIZJ, c370530EXw.LIZLLL, c0fjn);
    }

    @Override // X.InterfaceC372460EcD
    public final void LIZJ(C0F8Q c0f8q, int i) {
        Region.Op op;
        Canvas canvas = this.LIZ;
        if (c0f8q instanceof C0FJY) {
            Path path = ((C0FJY) c0f8q).LIZIZ;
            if (i == 0) {
                op = Region.Op.DIFFERENCE;
            } else {
                op = Region.Op.INTERSECT;
            }
            canvas.clipPath(path, op);
            return;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // X.InterfaceC372460EcD
    public final void LJIILIIL(C370530EXw c370530EXw, InterfaceC369350ETi interfaceC369350ETi) {
        this.LIZ.saveLayer(c370530EXw.LIZ, c370530EXw.LIZIZ, c370530EXw.LIZJ, c370530EXw.LIZLLL, interfaceC369350ETi.LJIIIIZZ(), 31);
    }

    @Override // X.InterfaceC372460EcD
    public final void LJIILLIIL(C0F8Q c0f8q, InterfaceC369350ETi interfaceC369350ETi) {
        Canvas canvas = this.LIZ;
        if (c0f8q instanceof C0FJY) {
            canvas.drawPath(((C0FJY) c0f8q).LIZIZ, interfaceC369350ETi.LJIIIIZZ());
            return;
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // X.InterfaceC372460EcD
    public final void LJIIJJI(float f, long j, C0FJN c0fjn) {
        this.LIZ.drawCircle(C0EYM.LIZLLL(j), C0EYM.LJ(j), f, c0fjn.LIZ);
    }

    @Override // X.InterfaceC372460EcD
    public final void LIZIZ(C0EV3 c0ev3, long j, C0FJN c0fjn) {
        this.LIZ.drawBitmap(C0FB2.LIZ(c0ev3), C0EYM.LIZLLL(j), C0EYM.LJ(j), c0fjn.LIZ);
    }

    @Override // X.InterfaceC372460EcD
    public final void LIZLLL(float f, float f2, float f3, float f4, InterfaceC369350ETi interfaceC369350ETi) {
        this.LIZ.drawRect(f, f2, f3, f4, interfaceC369350ETi.LJIIIIZZ());
    }

    @Override // X.InterfaceC372460EcD
    public final void LJIIJ(float f, float f2, float f3, float f4, int i) {
        Region.Op op;
        Canvas canvas = this.LIZ;
        if (i == 0) {
            op = Region.Op.DIFFERENCE;
        } else {
            op = Region.Op.INTERSECT;
        }
        canvas.clipRect(f, f2, f3, f4, op);
    }

    @Override // X.InterfaceC372460EcD
    public final void LJI(C0EV3 c0ev3, long j, long j2, long j3, long j4, C0FJN c0fjn) {
        if (this.LIZIZ == null) {
            this.LIZIZ = new Rect();
            this.LIZJ = new Rect();
        }
        Canvas canvas = this.LIZ;
        Bitmap bitmapLIZ = C0FB2.LIZ(c0ev3);
        Rect rect = this.LIZIZ;
        Intrinsics.checkNotNull(rect);
        int i = (int) (j >> 32);
        rect.left = i;
        rect.top = C387380F0r.LIZJ(j);
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = C387380F0r.LIZJ(j) + C0F47.LIZIZ(j2);
        Rect rect2 = this.LIZJ;
        Intrinsics.checkNotNull(rect2);
        int i2 = (int) (j3 >> 32);
        rect2.left = i2;
        rect2.top = C387380F0r.LIZJ(j3);
        rect2.right = i2 + ((int) (j4 >> 32));
        rect2.bottom = C387380F0r.LIZJ(j3) + C0F47.LIZIZ(j4);
        canvas.drawBitmap(bitmapLIZ, rect, rect2, c0fjn.LIZ);
    }

    @Override // X.InterfaceC372460EcD
    public final void LJFF(float f, float f2, float f3, float f4, float f5, float f6, C0FJN c0fjn) {
        this.LIZ.drawRoundRect(f, f2, f3, f4, f5, f6, c0fjn.LIZ);
    }

    @Override // X.InterfaceC372460EcD
    public final void LJ(float f, float f2, float f3, float f4, float f5, float f6, C0FJN c0fjn) {
        this.LIZ.drawArc(f, f2, f3, f4, f5, f6, false, c0fjn.LIZ);
    }
}
