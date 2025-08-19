package X;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.view.View;
import java.util.Arrays;

/* renamed from: X.0WhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834180WhB {
    public Paint LIZ;
    public RectF LIZIZ;
    public Path LIZJ;
    public Path LIZLLL;
    public Xfermode LJ;
    public float[] LJFF;
    public float LJI = -1.0f;
    public View LJII;

    public final void LIZ(float f, String str) {
        this.LJI = f;
        str.getClass();
        if (!str.equals("bottom")) {
            if (!str.equals("right")) {
                Arrays.fill(this.LJFF, f);
            } else {
                float[] fArr = this.LJFF;
                fArr[1] = f;
                fArr[0] = f;
                fArr[3] = 0.0f;
                fArr[2] = 0.0f;
                fArr[5] = 0.0f;
                fArr[4] = 0.0f;
                fArr[7] = f;
                fArr[6] = f;
            }
        } else {
            float[] fArr2 = this.LJFF;
            fArr2[1] = f;
            fArr2[0] = f;
            fArr2[3] = f;
            fArr2[2] = f;
            fArr2[5] = 0.0f;
            fArr2[4] = 0.0f;
            fArr2[7] = 0.0f;
            fArr2[6] = 0.0f;
        }
        View view = this.LJII;
        if (view != null) {
            view.invalidate();
        }
    }
}
