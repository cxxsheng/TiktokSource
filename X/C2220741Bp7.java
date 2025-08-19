package X;

import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.RectF;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bp7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220741Bp7 {
    public final Path LIZ = new Path();
    public RectF LIZIZ = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    public final float[] LIZJ = new float[8];
    public boolean LIZLLL = true;
    public float LJ;

    public final void LIZ() {
        this.LIZ.reset();
        if (this.LIZLLL) {
            Path path = this.LIZ;
            RectF rectF = this.LIZIZ;
            float f = this.LJ;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        } else {
            this.LIZ.addRoundRect(this.LIZIZ, this.LIZJ, Path.Direction.CW);
        }
        this.LIZ.close();
    }

    public final void LIZJ(float f) {
        this.LIZLLL = true;
        this.LJ = f;
        LIZ();
    }

    public C2220741Bp7(float f) {
        this.LJ = f;
    }

    public final void LIZLLL(int i, int i2) {
        this.LIZIZ = new RectF(0.0f, 0.0f, i, i2);
        LIZ();
    }

    public final void LIZIZ(Canvas canvas, Function1<? super Canvas, Unit> drawFunction) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(drawFunction, "drawFunction");
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        int iSave = canvas.save();
        canvas.clipPath(this.LIZ);
        drawFunction.invoke(canvas);
        canvas.restoreToCount(iSave);
    }
}
