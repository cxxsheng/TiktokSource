package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import androidx.core.view.ViewCompat;
import com.bytedance.locallife.tempo2.view.DrawDecorator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yiz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1872740yiz implements InterfaceC1872940yjJ {
    public DrawDecorator.BorderStyle LIZJ;
    public final Paint LJFF;
    public final float[] LIZ = new float[8];
    public final Path LIZIZ = new Path();
    public float LIZLLL = C1870960yg7.LIZLLL(Float.valueOf(1.0f));
    public int LJ = ViewCompat.MEASURED_STATE_MASK;

    @Override // X.InterfaceC1872940yjJ
    public final void LIZ(int i, int i2, Canvas canvas) {
        throw null;
    }

    public C1872740yiz() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        this.LJFF = paint;
    }

    @Override // X.InterfaceC1872940yjJ
    public final void LIZIZ(int i, int i2, Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        DrawDecorator.BorderStyle borderStyle = this.LIZJ;
        if (borderStyle != null && C1872690yiu.LIZ[borderStyle.ordinal()] == 1) {
            this.LIZIZ.reset();
            this.LJFF.setStrokeWidth(this.LIZLLL);
            this.LJFF.setColor(this.LJ);
            Path path = this.LIZIZ;
            float f = this.LIZLLL;
            float f2 = 2;
            path.addRoundRect((f / f2) + 0.0f, 0.0f + (f / f2), i - (f / f2), i2 - (f / f2), this.LIZ, Path.Direction.CCW);
            canvas.drawPath(this.LIZIZ, this.LJFF);
        }
    }
}
