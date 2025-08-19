package X;

import O.O;
import android.graphics.Color;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import java.util.Arrays;

/* renamed from: X.1G9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331961G9v {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public boolean LJFF;
    public int LJI;
    public int LJII;
    public float[] LJIIIIZZ;

    public final int hashCode() {
        return (this.LIZLLL * 31) + this.LJ;
    }

    public final float[] LIZIZ() {
        if (this.LJIIIIZZ == null) {
            this.LJIIIIZZ = new float[3];
        }
        ColorUtils.RGBToHSL(this.LIZ, this.LIZIZ, this.LIZJ, this.LJIIIIZZ);
        return this.LJIIIIZZ;
    }

    public final void LIZ() {
        int alphaComponent;
        int alphaComponent2;
        if (!this.LJFF) {
            int iCalculateMinimumAlpha = ColorUtils.calculateMinimumAlpha(-1, this.LIZLLL, 4.5f);
            int iCalculateMinimumAlpha2 = ColorUtils.calculateMinimumAlpha(-1, this.LIZLLL, 3.0f);
            if (iCalculateMinimumAlpha != -1 && iCalculateMinimumAlpha2 != -1) {
                this.LJII = ColorUtils.setAlphaComponent(-1, iCalculateMinimumAlpha);
                this.LJI = ColorUtils.setAlphaComponent(-1, iCalculateMinimumAlpha2);
                this.LJFF = true;
                return;
            }
            int iCalculateMinimumAlpha3 = ColorUtils.calculateMinimumAlpha(ViewCompat.MEASURED_STATE_MASK, this.LIZLLL, 4.5f);
            int iCalculateMinimumAlpha4 = ColorUtils.calculateMinimumAlpha(ViewCompat.MEASURED_STATE_MASK, this.LIZLLL, 3.0f);
            if (iCalculateMinimumAlpha3 != -1 && iCalculateMinimumAlpha4 != -1) {
                this.LJII = ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, iCalculateMinimumAlpha3);
                this.LJI = ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, iCalculateMinimumAlpha4);
                this.LJFF = true;
                return;
            }
            if (iCalculateMinimumAlpha != -1) {
                alphaComponent = ColorUtils.setAlphaComponent(-1, iCalculateMinimumAlpha);
            } else {
                alphaComponent = ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, iCalculateMinimumAlpha3);
            }
            this.LJII = alphaComponent;
            if (iCalculateMinimumAlpha2 != -1) {
                alphaComponent2 = ColorUtils.setAlphaComponent(-1, iCalculateMinimumAlpha2);
            } else {
                alphaComponent2 = ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, iCalculateMinimumAlpha4);
            }
            this.LJI = alphaComponent2;
            this.LJFF = true;
        }
    }

    public final String toString() {
        String simpleName = C2331961G9v.class.getSimpleName();
        String hexString = Integer.toHexString(this.LIZLLL);
        String string = Arrays.toString(LIZIZ());
        Integer numValueOf = Integer.valueOf(this.LJ);
        LIZ();
        String hexString2 = Integer.toHexString(this.LJI);
        LIZ();
        return O.C(simpleName, " [RGB: #", hexString, "] [HSL: ", string, "] [Population: ", numValueOf, "] [Title Text: #", hexString2, "] [Body Text: #", Integer.toHexString(this.LJII), ']');
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2331961G9v.class != obj.getClass()) {
            return false;
        }
        C2331961G9v c2331961G9v = (C2331961G9v) obj;
        if (this.LJ == c2331961G9v.LJ && this.LIZLLL == c2331961G9v.LIZLLL) {
            return true;
        }
        return false;
    }

    public C2331961G9v(int i, int i2) {
        this.LIZ = Color.red(i);
        this.LIZIZ = Color.green(i);
        this.LIZJ = Color.blue(i);
        this.LIZLLL = i;
        this.LJ = i2;
    }
}
