package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1707, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1707<T> {
    public final C170K<T> LIZ;
    public final RectF LIZIZ;
    public final Matrix LIZJ;
    public final Matrix LIZLLL;

    public final RectF LIZ(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        Matrix matrix = this.LIZLLL;
        RectF rectF2 = new RectF(rectF);
        matrix.mapRect(rectF2);
        return rectF2;
    }

    public final void LIZIZ(IRegion region, T t2) {
        Intrinsics.checkNotNullParameter(region, "region");
        Matrix matrix = this.LIZJ;
        RectF rectFLIZ = this.LIZ.LIZ(t2);
        if (rectFLIZ == null) {
            region.LJLIIL(0.1d, 0.1d);
            region.LLLI(1.0d, 1.0d);
        } else {
            matrix.mapRect(new RectF(rectFLIZ));
            region.LJLIIL(r4.width(), r4.height());
            region.LLLI(r4.left, r4.top);
        }
    }

    public AnonymousClass1707(C170K<T> descriptor, RectF rectF, Matrix matrix2Canvas, Matrix matrix2Sei) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(matrix2Canvas, "matrix2Canvas");
        Intrinsics.checkNotNullParameter(matrix2Sei, "matrix2Sei");
        this.LIZ = descriptor;
        this.LIZIZ = rectF;
        this.LIZJ = matrix2Canvas;
        this.LIZLLL = matrix2Sei;
    }
}
