package X;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* renamed from: X.0wHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1778980wHl extends AbstractC1778880wHb {
    public static final int[] LIZLLL = {1, 1, 1};
    public static final int[] LJ = {1, 1, 1, 1, 1};
    public static final int[] LJFF = {1, 1, 1, 1, 1, 1};
    public static final int[][] LJI;
    public static final int[][] LJII;
    public final StringBuilder LIZ = new StringBuilder(20);
    public final C1778990wHm LIZIZ = new C1778990wHm();
    public final C2385241IIt LIZJ = new C2385241IIt();

    public abstract int LJIIIIZZ(C1779130wI0 c1779130wI0, int[] iArr, StringBuilder sb);

    public abstract BarcodeFormat LJIIL();

    static {
        int i = 10;
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        LJI = iArr;
        int[][] iArr2 = new int[20][];
        LJII = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        do {
            int[] iArr3 = LJI[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            LJII[i] = iArr4;
            i++;
        } while (i < 20);
    }

    public boolean LJ(String str) {
        return LJFF(str);
    }

    public static boolean LJFF(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        if (LJIILIIL(charSequence.subSequence(0, i)) != Character.digit(charSequence.charAt(i), 10)) {
            return false;
        }
        return true;
    }

    public static int[] LJIIJJI(C1779130wI0 c1779130wI0) {
        int[] iArrLJIIJ;
        int[] iArr = new int[3];
        boolean zLJIIIZ = false;
        int i = 0;
        do {
            Arrays.fill(iArr, 0, 3, 0);
            iArrLJIIJ = LJIIJ(c1779130wI0, i, false, LIZLLL, iArr);
            int i2 = iArrLJIIJ[0];
            i = iArrLJIIJ[1];
            int i3 = i2 - (i - i2);
            if (i3 >= 0) {
                zLJIIIZ = c1779130wI0.LJIIIZ(i3, i2);
            }
        } while (!zLJIIIZ);
        return iArrLJIIJ;
    }

    public static int LJIILIIL(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            int iCharAt = charSequence.charAt(i2) - '0';
            if (iCharAt >= 0 && iCharAt <= 9) {
                i += iCharAt;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        int i3 = i * 3;
        for (int i4 = length - 2; i4 >= 0; i4 -= 2) {
            int iCharAt2 = charSequence.charAt(i4) - '0';
            if (iCharAt2 >= 0 && iCharAt2 <= 9) {
                i3 += iCharAt2;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        return (1000 - i3) % 10;
    }

    public int[] LJII(int i, C1779130wI0 c1779130wI0) {
        return LJIIJ(c1779130wI0, i, false, LIZLLL, new int[3]);
    }

    @Override // X.AbstractC1778880wHb
    public Result LIZ(int i, C1779130wI0 c1779130wI0, Map<DecodeHintType, ?> map) {
        return LJIIIZ(i, c1779130wI0, LJIIJJI(c1779130wI0), map);
    }

    public static int LJI(C1779130wI0 c1779130wI0, int[] iArr, int i, int[][] iArr2) {
        AbstractC1778880wHb.LIZJ(i, c1779130wI0, iArr);
        int length = iArr2.length;
        float f = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float fLIZIZ = AbstractC1778880wHb.LIZIZ(0.7f, iArr, iArr2[i3]);
            if (fLIZIZ < f) {
                i2 = i3;
                f = fLIZIZ;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public Result LJIIIZ(int i, C1779130wI0 c1779130wI0, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, NumberFormatException, FormatException {
        InterfaceC1779110wHy interfaceC1779110wHy;
        int length;
        int[] iArr2;
        if (map == null) {
            interfaceC1779110wHy = null;
        } else {
            interfaceC1779110wHy = (InterfaceC1779110wHy) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        }
        if (interfaceC1779110wHy != null) {
            interfaceC1779110wHy.LIZ(new ResultPoint((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.LIZ;
        sb.setLength(0);
        int iLJIIIIZZ = LJIIIIZZ(c1779130wI0, iArr, sb);
        if (interfaceC1779110wHy != null) {
            interfaceC1779110wHy.LIZ(new ResultPoint(iLJIIIIZZ, i));
        }
        int[] iArrLJII = LJII(iLJIIIIZZ, c1779130wI0);
        if (interfaceC1779110wHy != null) {
            interfaceC1779110wHy.LIZ(new ResultPoint((iArrLJII[0] + iArrLJII[1]) / 2.0f, i));
        }
        int i2 = iArrLJII[1];
        int i3 = (i2 - iArrLJII[0]) + i2;
        if (i3 < c1779130wI0.b && c1779130wI0.LJIIIZ(i2, i3)) {
            String string = sb.toString();
            if (string.length() >= 8) {
                if (LJ(string)) {
                    BarcodeFormat barcodeFormatLJIIL = LJIIL();
                    float f = i;
                    Result result = new Result(string, null, new ResultPoint[]{new ResultPoint((iArr[1] + iArr[0]) / 2.0f, f), new ResultPoint((iArrLJII[1] + iArrLJII[0]) / 2.0f, f)}, barcodeFormatLJIIL);
                    try {
                        Result resultLIZ = this.LIZIZ.LIZ(i, iArrLJII[1], c1779130wI0);
                        result.LIZIZ(ResultMetadataType.UPC_EAN_EXTENSION, resultLIZ.getText());
                        result.LIZ(resultLIZ.getResultMetadata());
                        ResultPoint[] resultPoints = resultLIZ.getResultPoints();
                        ResultPoint[] resultPointArr = result.LIZJ;
                        if (resultPointArr == null) {
                            result.LIZJ = resultPoints;
                        } else if (resultPoints != null && resultPoints.length > 0) {
                            ResultPoint[] resultPointArr2 = new ResultPoint[resultPointArr.length + resultPoints.length];
                            System.arraycopy(resultPointArr, 0, resultPointArr2, 0, resultPointArr.length);
                            System.arraycopy(resultPoints, 0, resultPointArr2, resultPointArr.length, resultPoints.length);
                            result.LIZJ = resultPointArr2;
                        }
                        length = resultLIZ.getText().length();
                    } catch (ReaderException unused) {
                        length = 0;
                    }
                    if (map != null && (iArr2 = (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS)) != null) {
                        for (int i4 : iArr2) {
                            if (length != i4) {
                            }
                        }
                        throw NotFoundException.getNotFoundInstance();
                    }
                    if (barcodeFormatLJIIL == BarcodeFormat.EAN_13 || barcodeFormatLJIIL == BarcodeFormat.UPC_A) {
                        C2385241IIt c2385241IIt = this.LIZJ;
                        c2385241IIt.LIZIZ();
                        int i5 = Integer.parseInt(string.substring(0, 3));
                        int size = ((ArrayList) c2385241IIt.LIZ).size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size) {
                                break;
                            }
                            int[] iArr3 = (int[]) ((ArrayList) c2385241IIt.LIZ).get(i6);
                            int i7 = iArr3[0];
                            if (i5 < i7) {
                                break;
                            }
                            if (iArr3.length != 1) {
                                i7 = iArr3[1];
                            }
                            if (i5 <= i7) {
                                Object obj = ((ArrayList) c2385241IIt.LIZIZ).get(i6);
                                if (obj != null) {
                                    result.LIZIZ(ResultMetadataType.POSSIBLE_COUNTRY, obj);
                                }
                            } else {
                                i6++;
                            }
                        }
                    }
                    return result;
                }
                throw ChecksumException.getChecksumInstance();
            }
            throw FormatException.getFormatInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] LJIIJ(C1779130wI0 c1779130wI0, int i, boolean z, int[] iArr, int[] iArr2) {
        int iLJII;
        int i2 = c1779130wI0.b;
        if (z) {
            iLJII = c1779130wI0.LJIIIIZZ(i);
        } else {
            iLJII = c1779130wI0.LJII(i);
        }
        int length = iArr.length;
        int i3 = 0;
        int i4 = iLJII;
        while (iLJII < i2) {
            if (c1779130wI0.LJFF(iLJII) != z) {
                iArr2[i3] = iArr2[i3] + 1;
            } else {
                if (i3 == length - 1) {
                    if (AbstractC1778880wHb.LIZIZ(0.7f, iArr2, iArr) < 0.48f) {
                        return new int[]{i4, iLJII};
                    }
                    i4 += iArr2[0] + iArr2[1];
                    int i5 = i3 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i5);
                    iArr2[i5] = 0;
                    iArr2[i3] = 0;
                    i3 = i5;
                } else {
                    i3++;
                }
                iArr2[i3] = 1;
                z = !z;
            }
            iLJII++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
