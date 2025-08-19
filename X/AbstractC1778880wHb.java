package X;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import java.util.Arrays;
import java.util.Map;

/* renamed from: X.0wHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1778880wHb implements Reader {
    public abstract Result LIZ(int i, C1779130wI0 c1779130wI0, Map<DecodeHintType, ?> map);

    @Override // com.google.zxing.Reader
    public void reset() {
    }

    @Override // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap) {
        return decode(binaryBitmap, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00bf, code lost:
    
        return r12;
     */
    @Override // com.google.zxing.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.zxing.Result decode(com.google.zxing.BinaryBitmap r21, java.util.Map<com.google.zxing.DecodeHintType, ?> r22) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1778880wHb.decode(com.google.zxing.BinaryBitmap, java.util.Map):com.google.zxing.Result");
    }

    public static float LIZIZ(float f, int[] iArr, int[] iArr2) {
        float f2;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f3 = i;
        float f4 = f3 / i2;
        float f5 = f * f4;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f7 = iArr2[i4] * f4;
            float f8 = iArr[i4];
            if (f8 > f7) {
                f2 = f8 - f7;
            } else {
                f2 = f7 - f8;
            }
            if (f2 > f5) {
                return Float.POSITIVE_INFINITY;
            }
            f6 += f2;
        }
        return f6 / f3;
    }

    public static void LIZJ(int i, C1779130wI0 c1779130wI0, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int i3 = c1779130wI0.b;
        if (i < i3) {
            boolean z = !c1779130wI0.LJFF(i);
            while (i < i3) {
                if (c1779130wI0.LJFF(i) != z) {
                    iArr[i2] = iArr[i2] + 1;
                } else {
                    i2++;
                    if (i2 == length) {
                        break;
                    }
                    iArr[i2] = 1;
                    z = !z;
                }
                i++;
            }
            if (i2 != length) {
                if (i2 == length - 1 && i == i3) {
                    return;
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static void LIZLLL(int i, C1779130wI0 c1779130wI0, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        boolean zLJFF = c1779130wI0.LJFF(i);
        while (true) {
            if (i > 0) {
                if (length < 0) {
                    break;
                }
                i--;
                if (c1779130wI0.LJFF(i) != zLJFF) {
                    length--;
                    zLJFF = !zLJFF;
                }
            } else if (length >= 0) {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        LIZJ(i + 1, c1779130wI0, iArr);
    }
}
