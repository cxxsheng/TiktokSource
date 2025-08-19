package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.Size;
import com.ss.android.ugc.aweme.tools.infini.erase.ui.AIEraseTouchView;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0loD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376260loD {
    public Bitmap LIZ;
    public Pair<? extends Matrix, ? extends Matrix> LIZIZ;
    public final float[] LIZJ;
    public final Matrix LIZLLL;
    public final /* synthetic */ AIEraseTouchView LJ;

    public final Pair<Matrix, Matrix> LIZ() {
        if (this.LIZIZ == null) {
            AIEraseTouchView aIEraseTouchView = this.LJ;
            Bitmap bitmap = this.LIZ;
            Intrinsics.checkNotNull(bitmap);
            int width = bitmap.getWidth();
            Bitmap bitmap2 = this.LIZ;
            Intrinsics.checkNotNull(bitmap2);
            Matrix matrixLJIIIZ = aIEraseTouchView.LJIIIZ(new Size(width, bitmap2.getHeight()));
            Matrix matrix = new Matrix();
            matrixLJIIIZ.invert(matrix);
            float[] fArr = this.LIZJ;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            Intrinsics.checkNotNull(this.LIZ);
            fArr[2] = r0.getWidth();
            float[] fArr2 = this.LIZJ;
            Intrinsics.checkNotNull(this.LIZ);
            fArr2[3] = r0.getHeight();
            matrixLJIIIZ.mapPoints(this.LIZJ);
            this.LIZIZ = TuplesKt.to(matrixLJIIIZ, matrix);
        }
        Pair pair = this.LIZIZ;
        Intrinsics.checkNotNull(pair);
        return pair;
    }

    public C1376260loD(AIEraseTouchView aIEraseTouchView) {
        this.LJ = aIEraseTouchView;
        new ReentrantLock();
        this.LIZJ = new float[4];
        this.LIZLLL = new Matrix();
    }

    public final void LIZIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.LIZ;
        if (bitmap != null) {
            AIEraseTouchView aIEraseTouchView = this.LJ;
            this.LIZLLL.set(LIZ().getFirst());
            this.LIZLLL.postConcat(aIEraseTouchView.V0.LIZIZ);
            canvas.drawBitmap(bitmap, this.LIZLLL, aIEraseTouchView.getBitmapPaint());
        }
    }
}
