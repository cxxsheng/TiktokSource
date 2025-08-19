package X;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0wJ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779750wJ0 {
    public static final int[][] LIZJ = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};
    public final ErrorCorrectionLevel LIZ;
    public final byte LIZIZ;

    public final int hashCode() {
        return (this.LIZ.ordinal() << 3) | this.LIZIZ;
    }

    public C1779750wJ0(int i) {
        this.LIZ = ErrorCorrectionLevel.forBits((i >> 3) & 3);
        this.LIZIZ = (byte) (i & 7);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1779750wJ0)) {
            return false;
        }
        C1779750wJ0 c1779750wJ0 = (C1779750wJ0) obj;
        if (this.LIZ != c1779750wJ0.LIZ || this.LIZIZ != c1779750wJ0.LIZIZ) {
            return false;
        }
        return true;
    }

    public static C1779750wJ0 LIZ(int i, int i2) {
        int iBitCount;
        int[][] iArr = LIZJ;
        int i3 = UserPublishActiveness.INVALID_VALUE;
        int i4 = 0;
        int i5 = 0;
        do {
            int[] iArr2 = iArr[i4];
            int i6 = iArr2[0];
            if (i6 != i && i6 != i2) {
                int iBitCount2 = Integer.bitCount(i ^ i6);
                if (iBitCount2 < i3) {
                    i5 = iArr2[1];
                    i3 = iBitCount2;
                }
                if (i != i2 && (iBitCount = Integer.bitCount(i6 ^ i2)) < i3) {
                    i5 = iArr2[1];
                    i3 = iBitCount;
                }
                i4++;
            } else {
                return new C1779750wJ0(iArr2[1]);
            }
        } while (i4 < 32);
        if (i3 <= 3) {
            return new C1779750wJ0(i5);
        }
        return null;
    }
}
