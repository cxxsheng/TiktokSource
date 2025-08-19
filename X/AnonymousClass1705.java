package X;

import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.android.live.revlink.impl.pk.mixer.mapping.LayoutMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1705, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1705<T> {
    public final C170K<T> LIZ;
    public boolean LIZIZ;
    public Float LIZJ;
    public LayoutMode[] LIZLLL;
    public float LJ;
    public Matrix LJFF;
    public Matrix LJI;
    public RectF LJII;

    public final AnonymousClass1707<T> LIZ() {
        float fLIZIZ;
        float fLIZIZ2;
        float fLIZJ;
        float fLIZIZ3;
        float f;
        float f2;
        Float f3 = this.LIZJ;
        if (f3 != null) {
            float fFloatValue = f3.floatValue();
            if (fFloatValue >= this.LIZ.LIZJ() / this.LIZ.LIZIZ()) {
                fLIZIZ = this.LIZ.LIZIZ();
                f2 = fFloatValue * fLIZIZ;
                fLIZJ = this.LIZ.LIZJ();
                fLIZIZ3 = this.LIZ.LIZIZ();
                if (!ArraysKt___ArraysKt.contains(this.LIZLLL, LayoutMode.CenterHorizontal) && !ArraysKt___ArraysKt.contains(this.LIZLLL, LayoutMode.Center)) {
                    f = 0.0f;
                } else {
                    f = (f2 - fLIZJ) / 2.0f;
                }
                fLIZIZ2 = 0.0f;
            } else {
                float fLIZJ2 = this.LIZ.LIZJ();
                fLIZIZ = fLIZJ2 / fFloatValue;
                if (!ArraysKt___ArraysKt.contains(this.LIZLLL, LayoutMode.Center) && !ArraysKt___ArraysKt.contains(this.LIZLLL, LayoutMode.CenterVertical)) {
                    fLIZIZ2 = this.LJ * fLIZIZ;
                } else {
                    fLIZIZ2 = (fLIZIZ - this.LIZ.LIZIZ()) / 2.0f;
                }
                fLIZJ = this.LIZ.LIZJ();
                fLIZIZ3 = this.LIZ.LIZIZ();
                f = 0.0f;
                f2 = fLIZJ2;
            }
            RectF rectF = new RectF(f / f2, fLIZIZ2 / fLIZIZ, (f + fLIZJ) / f2, (fLIZIZ2 + fLIZIZ3) / fLIZIZ);
            Matrix matrixLIZIZ = LIZIZ(new RectF(0.0f, 0.0f, fLIZJ, fLIZIZ3), new RectF(0.0f, 0.0f, 1.0f, 1.0f));
            matrixLIZIZ.postScale(rectF.width(), rectF.height());
            matrixLIZIZ.postTranslate(rectF.left, rectF.top);
            Matrix matrixLIZIZ2 = LIZIZ(new RectF(0.0f, 0.0f, fLIZJ, fLIZIZ3), new RectF(0.0f, 0.0f, 1.0f, 1.0f));
            if (this.LIZIZ) {
                this.LJFF = matrixLIZIZ;
                this.LJI = matrixLIZIZ2;
                this.LJII = rectF;
            } else {
                this.LJFF = matrixLIZIZ;
                this.LJI = matrixLIZIZ;
                this.LJII = null;
            }
        }
        return new AnonymousClass1707<>(this.LIZ, this.LJII, this.LJFF, this.LJI);
    }

    public AnonymousClass1705(AnonymousClass1706 descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.LIZ = descriptor;
        this.LIZLLL = new LayoutMode[0];
        this.LJFF = new Matrix();
        this.LJI = new Matrix();
    }

    public static Matrix LIZIZ(RectF rectF, RectF rectF2) {
        Matrix matrix = new Matrix();
        matrix.postTranslate(rectF2.left - rectF.left, rectF2.top - rectF.top);
        matrix.postScale(rectF2.width() / rectF.width(), rectF2.height() / rectF.height(), rectF2.left, rectF2.top);
        return matrix;
    }
}
