package X;

import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0wI4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779170wI4 {
    public static final int[] LIZ = {0, 4, 1, 5};
    public static final int[] LIZIZ = {6, 2, 7, 3};
    public static final int[] LIZJ = {8, 1, 1, 1, 1, 1, 1, 3};
    public static final int[] LIZLLL = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    public static List LIZ(BitMatrix bitMatrix) {
        ArrayList arrayList = new ArrayList();
        int x = 0;
        int y = 0;
        if (bitMatrix.getHeight() > 0) {
            int height = bitMatrix.getHeight();
            int width = bitMatrix.getWidth();
            ResultPoint[] resultPointArr = new ResultPoint[8];
            int i = 0;
            ResultPoint[] resultPointArrLIZJ = LIZJ(bitMatrix, height, width, 0, 0, LIZJ);
            int[] iArr = LIZ;
            do {
                resultPointArr[iArr[i]] = resultPointArrLIZJ[i];
                i++;
            } while (i < 4);
            ResultPoint resultPoint = resultPointArr[4];
            if (resultPoint != null) {
                x = (int) resultPoint.getX();
                y = (int) resultPointArr[4].getY();
            }
            ResultPoint[] resultPointArrLIZJ2 = LIZJ(bitMatrix, height, width, y, x, LIZLLL);
            int[] iArr2 = LIZIZ;
            int i2 = 0;
            do {
                resultPointArr[iArr2[i2]] = resultPointArrLIZJ2[i2];
                i2++;
            } while (i2 < 4);
            if (resultPointArr[0] != null || resultPointArr[3] != null) {
                arrayList.add(resultPointArr);
                return arrayList;
            }
        }
        return arrayList;
    }

    public static float LIZLLL(int[] iArr, int[] iArr2) {
        float f;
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
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = 0.8f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f6 = iArr2[i4] * f3;
            float f7 = iArr[i4];
            if (f7 > f6) {
                f = f7 - f6;
            } else {
                f = f6 - f7;
            }
            if (f > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f;
        }
        return f5 / f2;
    }

    public static int[] LIZIZ(BitMatrix bitMatrix, int i, int i2, int i3, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (bitMatrix.get(i, i2) && i > 0) {
            int i5 = i4 + 1;
            if (i4 >= 3) {
                break;
            }
            i--;
            i4 = i5;
        }
        int length = iArr.length;
        int i6 = i;
        int i7 = 0;
        boolean z = false;
        while (i < i3) {
            if (bitMatrix.get(i, i2) != z) {
                iArr2[i7] = iArr2[i7] + 1;
            } else {
                if (i7 == length - 1) {
                    if (LIZLLL(iArr2, iArr) < 0.42f) {
                        return new int[]{i6, i};
                    }
                    i6 += iArr2[0] + iArr2[1];
                    int i8 = i7 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i8);
                    iArr2[i8] = 0;
                    iArr2[i7] = 0;
                    i7 = i8;
                } else {
                    i7++;
                }
                iArr2[i7] = 1;
                z = !z;
            }
            i++;
        }
        if (i7 == length - 1 && LIZLLL(iArr2, iArr) < 0.42f) {
            return new int[]{i6, i - 1};
        }
        return null;
    }

    public static ResultPoint[] LIZJ(BitMatrix bitMatrix, int i, int i2, int i3, int i4, int[] iArr) {
        boolean z;
        int i5 = i3;
        ResultPoint[] resultPointArr = new ResultPoint[4];
        int[] iArr2 = new int[iArr.length];
        while (true) {
            if (i5 < i) {
                int[] iArrLIZIZ = LIZIZ(bitMatrix, i4, i5, i2, iArr, iArr2);
                if (iArrLIZIZ == null) {
                    i5 += 5;
                } else {
                    while (true) {
                        if (i5 > 0) {
                            i5--;
                            int[] iArrLIZIZ2 = LIZIZ(bitMatrix, i4, i5, i2, iArr, iArr2);
                            if (iArrLIZIZ2 != null) {
                                iArrLIZIZ = iArrLIZIZ2;
                            } else {
                                i5++;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    float f = i5;
                    resultPointArr[0] = new ResultPoint(iArrLIZIZ[0], f);
                    resultPointArr[1] = new ResultPoint(iArrLIZIZ[1], f);
                    z = true;
                }
            } else {
                z = false;
                break;
            }
        }
        int i6 = i5 + 1;
        if (z) {
            int[] iArr3 = {(int) resultPointArr[0].getX(), (int) resultPointArr[1].getX()};
            int i7 = 0;
            while (i6 < i) {
                int[] iArrLIZIZ3 = LIZIZ(bitMatrix, iArr3[0], i6, i2, iArr, iArr2);
                if (iArrLIZIZ3 != null && Math.abs(iArr3[0] - iArrLIZIZ3[0]) < 5 && Math.abs(iArr3[1] - iArrLIZIZ3[1]) < 5) {
                    iArr3 = iArrLIZIZ3;
                    i7 = 0;
                } else {
                    if (i7 > 25) {
                        break;
                    }
                    i7++;
                }
                i6++;
            }
            i6 -= i7 + 1;
            float f2 = i6;
            resultPointArr[2] = new ResultPoint(iArr3[0], f2);
            resultPointArr[3] = new ResultPoint(iArr3[1], f2);
        }
        if (i6 - i5 < 10) {
            Arrays.fill(resultPointArr, (Object) null);
        }
        return resultPointArr;
    }
}
