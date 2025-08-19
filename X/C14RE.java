package X;

import java.util.Arrays;
import java.util.Objects;

/* renamed from: X.14RE, reason: invalid class name */
/* loaded from: classes37.dex */
public class C14RE {
    public final int[] LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C14RE.class != obj.getClass()) {
            return false;
        }
        C14RE c14re = (C14RE) obj;
        if (this.LIZIZ == c14re.LIZIZ && this.LIZJ == c14re.LIZJ) {
            int[] iArr = c14re.LIZ;
            int[] iArr2 = this.LIZ;
            if (iArr2 != iArr) {
                if (iArr2.length == iArr.length) {
                    if (iArr2.length != 0) {
                        if (iArr2[0] == iArr[0]) {
                            if (iArr2.length > 1 && (iArr2[iArr2.length - 1] != iArr[iArr.length - 1] || !Arrays.equals(iArr2, iArr))) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public C14RE(int[] iArr, int i, int i2) {
        this.LIZ = iArr;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
