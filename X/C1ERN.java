package X;

import X.InterfaceC2285471ERa;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1ERN, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1ERN<T extends InterfaceC2285471ERa, M> {
    public final SparseArray<T> LIZ;
    public final List<Interpolator> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public abstract void LIZIZ(T t2, T t3, float f, M m2);

    public C1ERN() {
    }

    public C1ERN(List<T> list, float[][][] fArr) {
        List<Interpolator> listUnmodifiableList;
        int size = list.size();
        this.LIZ = new SparseArray<>(size);
        for (int i = 0; i < size; i++) {
            T t2 = list.get(i);
            this.LIZ.put(t2.LIZ(), t2);
        }
        this.LIZJ = this.LIZ.keyAt(0);
        this.LIZLLL = this.LIZ.keyAt(size - 1);
        if (fArr == null) {
            listUnmodifiableList = Collections.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (float[][] fArr2 : fArr) {
                float[] fArr3 = fArr2[0];
                final float f = fArr3[0];
                final float f2 = fArr3[1];
                float[] fArr4 = fArr2[1];
                final float f3 = fArr4[0];
                final float f4 = fArr4[1];
                arrayList.add(new Interpolator(f, f2, f3, f4) { // from class: X.0Q5X
                    public final float[] LIZ;
                    public final float[] LIZIZ;

                    @Override // android.animation.TimeInterpolator
                    public final float getInterpolation(float f5) {
                        if (f5 <= 0.0f) {
                            return 0.0f;
                        }
                        if (f5 >= 1.0f) {
                            return 1.0f;
                        }
                        int length = this.LIZ.length - 1;
                        int i2 = 0;
                        while (length - i2 > 1) {
                            int i3 = (i2 + length) / 2;
                            if (f5 < this.LIZ[i3]) {
                                length = i3;
                            } else {
                                i2 = i3;
                            }
                        }
                        float[] fArr5 = this.LIZ;
                        float f6 = fArr5[length];
                        float f7 = fArr5[i2];
                        float f8 = f6 - f7;
                        if (f8 == 0.0f) {
                            return this.LIZIZ[i2];
                        }
                        float f9 = (f5 - f7) / f8;
                        float[] fArr6 = this.LIZIZ;
                        float f10 = fArr6[i2];
                        return f10 + (f9 * (fArr6[length] - f10));
                    }

                    {
                        Path path = new Path();
                        path.moveTo(0.0f, 0.0f);
                        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
                        PathMeasure pathMeasure = new PathMeasure(path, false);
                        float length = pathMeasure.getLength();
                        int i2 = ((int) (length / 0.03f)) + 1;
                        this.LIZ = new float[i2];
                        this.LIZIZ = new float[i2];
                        float[] fArr5 = new float[2];
                        for (int i3 = 0; i3 < i2; i3++) {
                            pathMeasure.getPosTan((i3 * length) / (i2 - 1), fArr5, null);
                            this.LIZ[i3] = fArr5[0];
                            this.LIZIZ[i3] = fArr5[1];
                        }
                    }
                });
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.LIZIZ = listUnmodifiableList;
    }

    public void LIZ(float f, M m2) {
        T tValueAt;
        T tValueAt2 = null;
        if (!this.LIZIZ.isEmpty() && f > this.LIZJ) {
            int i = this.LIZLLL;
            if (f >= i) {
                LIZIZ(this.LIZ.get(i), null, 0.0f, m2);
                return;
            }
            int size = this.LIZIZ.size();
            int i2 = 0;
            while (i2 < size) {
                if (this.LIZ.keyAt(i2) == f || (this.LIZ.keyAt(i2) < f && this.LIZ.keyAt(i2 + 1) > f)) {
                    tValueAt2 = this.LIZ.valueAt(i2);
                    tValueAt = this.LIZ.valueAt(i2 + 1);
                    break;
                }
                i2++;
            }
            tValueAt = null;
            LIZIZ(tValueAt2, tValueAt, this.LIZIZ.get(i2).getInterpolation((f - tValueAt2.LIZ()) / (tValueAt.LIZ() - tValueAt2.LIZ())), m2);
            return;
        }
        LIZIZ(this.LIZ.get(this.LIZJ), null, 0.0f, m2);
    }
}
