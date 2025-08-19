package X;

import com.google.zxing.NotFoundException;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0wIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1779570wIi extends AbstractC1778880wHb {
    public final int[] LIZIZ;
    public final int[] LJ;
    public final int[] LJFF;
    public final int[] LIZ = new int[4];
    public final float[] LIZJ = new float[4];
    public final float[] LIZLLL = new float[4];

    public AbstractC1779570wIi() {
        int[] iArr = new int[8];
        this.LIZIZ = iArr;
        this.LJ = new int[iArr.length / 2];
        this.LJFF = new int[iArr.length / 2];
    }

    public static boolean LJI(int[] iArr) {
        float f = (iArr[0] + iArr[1]) / ((iArr[2] + r1) + iArr[3]);
        if (f >= 0.7916667f && f <= 0.89285713f) {
            int i = UserPublishActiveness.INVALID_VALUE;
            int i2 = Integer.MIN_VALUE;
            for (int i3 : iArr) {
                if (i3 > i2) {
                    i2 = i3;
                }
                if (i3 < i) {
                    i = i3;
                }
            }
            if (i2 < i * 10) {
                return true;
            }
        }
        return false;
    }

    public static void LJ(int[] iArr, float[] fArr) {
        int i = 0;
        float f = fArr[0];
        for (int i2 = 1; i2 < iArr.length; i2++) {
            float f2 = fArr[i2];
            if (f2 < f) {
                i = i2;
                f = f2;
            }
        }
        iArr[i] = iArr[i] - 1;
    }

    public static void LJFF(int[] iArr, float[] fArr) {
        int i = 0;
        float f = fArr[0];
        for (int i2 = 1; i2 < iArr.length; i2++) {
            float f2 = fArr[i2];
            if (f2 > f) {
                i = i2;
                f = f2;
            }
        }
        iArr[i] = iArr[i] + 1;
    }

    public static int LJII(int[] iArr, int[][] iArr2) throws NotFoundException {
        for (int i = 0; i < iArr2.length; i++) {
            if (AbstractC1778880wHb.LIZIZ(0.45f, iArr, iArr2[i]) < 0.2f) {
                return i;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
