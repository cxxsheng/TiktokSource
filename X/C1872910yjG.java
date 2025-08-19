package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1872910yjG implements InterfaceC1872940yjJ {
    public final float[] LIZ = new float[8];
    public final Path LIZIZ = new Path();
    public final Path LIZJ = new Path();
    public float LIZLLL = C1870960yg7.LIZLLL(Float.valueOf(0.0f));
    public final Paint LJ;
    public final PorterDuffXfermode LJFF;

    public C1872910yjG() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.LJ = paint;
        this.LJFF = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    }

    public final boolean LIZLLL() {
        float[] fArr = this.LIZ;
        if (fArr[0] == 0.0f && fArr[2] == 0.0f && fArr[4] == 0.0f && fArr[6] == 0.0f) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1872940yjJ
    public final void LIZ(int i, int i2, Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (LIZLLL()) {
            canvas.saveLayer(0.0f, 0.0f, i, i2, null);
        }
    }

    @Override // X.InterfaceC1872940yjJ
    public final void LIZIZ(int i, int i2, Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!LIZLLL()) {
            return;
        }
        this.LIZIZ.reset();
        this.LIZJ.reset();
        Path path = this.LIZIZ;
        float f = this.LIZLLL / 2;
        float f2 = i;
        float f3 = i2;
        path.addRoundRect(f, f, f2 - f, f3 - f, this.LIZ, Path.Direction.CCW);
        this.LIZJ.addRect(-0.5f, -0.5f, f2 + 0.5f, f3 + 0.5f, Path.Direction.CCW);
        this.LIZJ.op(this.LIZIZ, Path.Op.DIFFERENCE);
        this.LJ.setXfermode(this.LJFF);
        canvas.drawPath(this.LIZJ, this.LJ);
        this.LJ.setXfermode(null);
        canvas.restore();
    }
}
