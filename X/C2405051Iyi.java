package X;

import androidx.core.view.ViewCompat;
import java.io.InputStream;

/* renamed from: X.1Iyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2405051Iyi {
    public int LIZ;
    public int LIZIZ;
    public InputStream LIZJ;

    public static void LIZIZ(short[] sArr) {
        for (int i = 0; i < sArr.length; i++) {
            sArr[i] = 1024;
        }
    }

    public final int LIZ(short[] sArr, int i) {
        short s = sArr[i];
        int i2 = this.LIZ;
        int i3 = (i2 >>> 11) * s;
        int i4 = this.LIZIZ;
        if ((i4 ^ Integer.MIN_VALUE) < (Integer.MIN_VALUE ^ i3)) {
            this.LIZ = i3;
            sArr[i] = (short) (s + ((2048 - s) >>> 5));
            if ((i3 & ViewCompat.MEASURED_STATE_MASK) == 0) {
                this.LIZIZ = (i4 << 8) | this.LIZJ.read();
                this.LIZ <<= 8;
                return 0;
            }
            return 0;
        }
        int i5 = i2 - i3;
        this.LIZ = i5;
        int i6 = i4 - i3;
        this.LIZIZ = i6;
        sArr[i] = (short) (s - (s >>> 5));
        if ((i5 & ViewCompat.MEASURED_STATE_MASK) == 0) {
            this.LIZIZ = (i6 << 8) | this.LIZJ.read();
            this.LIZ <<= 8;
            return 1;
        }
        return 1;
    }
}
