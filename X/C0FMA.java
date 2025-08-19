package X;

import android.graphics.Matrix;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FMA, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FMA<T> {
    public final Function2<T, Matrix, Unit> LIZ;
    public Matrix LIZIZ;
    public Matrix LIZJ;
    public float[] LIZLLL;
    public float[] LJ;
    public boolean LJFF = true;
    public boolean LJI = true;
    public boolean LJII = true;

    public final void LIZJ() {
        this.LJFF = true;
        this.LJI = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0FMA(Function2<? super T, ? super Matrix, Unit> function2) {
        this.LIZ = function2;
    }

    public final float[] LIZ(T t2) {
        float[] fArrLIZ = this.LJ;
        if (fArrLIZ == null) {
            fArrLIZ = C0EUY.LIZ();
            this.LJ = fArrLIZ;
        }
        if (this.LJI) {
            this.LJII = C0FNF.LIZ(LIZIZ(t2), fArrLIZ);
            this.LJI = false;
        }
        if (!this.LJII) {
            return null;
        }
        return fArrLIZ;
    }

    public final float[] LIZIZ(T t2) {
        float[] fArrLIZ = this.LIZLLL;
        if (fArrLIZ == null) {
            fArrLIZ = C0EUY.LIZ();
            this.LIZLLL = fArrLIZ;
        }
        if (!this.LJFF) {
            return fArrLIZ;
        }
        Matrix matrix = this.LIZIZ;
        if (matrix == null) {
            matrix = new Matrix();
            this.LIZIZ = matrix;
        }
        this.LIZ.invoke(t2, matrix);
        Matrix matrix2 = this.LIZJ;
        if (matrix2 == null || !Intrinsics.areEqual(matrix, matrix2)) {
            C392810FLo.LIZIZ(matrix, fArrLIZ);
            this.LIZIZ = matrix2;
            this.LIZJ = matrix;
        }
        this.LJFF = false;
        return fArrLIZ;
    }
}
