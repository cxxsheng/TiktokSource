package X;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FWQ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FWQ {
    public final Function1<Matrix, Unit> LIZ;
    public final Matrix LIZIZ;
    public final RectF LIZJ;
    public final RectF LIZLLL;
    public final float[] LJ;
    public float LJFF;
    public float LJI;

    public final void LIZ() {
        Matrix matrix = this.LIZIZ;
        matrix.setValues(this.LJ);
        matrix.mapRect(this.LIZLLL, this.LIZJ);
        matrix.postTranslate(this.LJFF - this.LIZLLL.centerX(), this.LJI - this.LIZLLL.centerY());
        this.LIZ.invoke(matrix);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1FWQ(Rect rect, float[] values, Function1<? super Matrix, Unit> callback) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZIZ = new Matrix();
        this.LIZJ = new RectF(rect);
        this.LIZLLL = new RectF();
        this.LJ = (float[]) values.clone();
        LIZ();
    }
}
