package X;

import android.graphics.Matrix;
import android.view.View;

/* renamed from: X.1CHO, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CHO {
    public final Matrix LIZ = new Matrix();
    public final View LIZIZ;
    public final float[] LIZJ;
    public float LIZLLL;
    public float LJ;

    public final void LIZ() throws NoSuchMethodException, SecurityException {
        float[] fArr = this.LIZJ;
        fArr[2] = this.LIZLLL;
        fArr[5] = this.LJ;
        this.LIZ.setValues(fArr);
        C2215481Bgd.LIZ(this.LIZIZ, this.LIZ);
    }

    public C1CHO(View view, float[] fArr) throws NoSuchMethodException, SecurityException {
        this.LIZIZ = view;
        float[] fArr2 = (float[]) fArr.clone();
        this.LIZJ = fArr2;
        this.LIZLLL = fArr2[2];
        this.LJ = fArr2[5];
        LIZ();
    }
}
