package X;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import java.util.EnumMap;

/* renamed from: X.0wHm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778990wHm {
    public static final int[] LIZJ = {1, 1, 2};
    public final C1779080wHv LIZ = new C1779080wHv();
    public final C1779000wHn LIZIZ = new C1779000wHn();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.0wHm] */
    public final Result LIZ(int i, int i2, C1779130wI0 c1779130wI0) throws NotFoundException {
        EnumMap enumMap;
        int i3 = LIZJ;
        C1778990wHm c1778990wHm = i2;
        int[] iArrLJIIJ = AbstractC1778980wHl.LJIIJ(c1779130wI0, c1778990wHm, false, i3, new int[3]);
        try {
            i3 = i;
            c1778990wHm = this;
            return c1778990wHm.LIZIZ.LIZ(i3, c1779130wI0, iArrLJIIJ);
        } catch (ReaderException unused) {
            C1779080wHv c1779080wHv = c1778990wHm.LIZ;
            StringBuilder sb = c1779080wHv.LIZIZ;
            sb.setLength(0);
            int[] iArr = c1779080wHv.LIZ;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            iArr[3] = 0;
            int i4 = c1779130wI0.b;
            int iLJIIIIZZ = iArrLJIIJ[1];
            int i5 = 0;
            int i6 = 0;
            while (iLJIIIIZZ < i4) {
                int iLJI = AbstractC1778980wHl.LJI(c1779130wI0, iArr, iLJIIIIZZ, AbstractC1778980wHl.LJII);
                sb.append((char) ((iLJI % 10) + 48));
                for (int i7 : iArr) {
                    iLJIIIIZZ += i7;
                }
                if (iLJI >= 10) {
                    i6 |= 1 << (1 - i5);
                }
                if (i5 == 1) {
                    break;
                }
                iLJIIIIZZ = c1779130wI0.LJIIIIZZ(c1779130wI0.LJII(iLJIIIIZZ));
                i5++;
                if (i5 >= 2) {
                    break;
                }
            }
            if (sb.length() == 2) {
                if (Integer.parseInt(sb.toString()) % 4 == i6) {
                    String string = sb.toString();
                    if (string.length() != 2) {
                        enumMap = null;
                    } else {
                        enumMap = new EnumMap(ResultMetadataType.class);
                        enumMap.put((EnumMap) ResultMetadataType.ISSUE_NUMBER, (ResultMetadataType) Integer.valueOf(string));
                    }
                    float f = i3;
                    Result result = new Result(string, null, new ResultPoint[]{new ResultPoint((iArrLJIIJ[0] + iArrLJIIJ[1]) / 2.0f, f), new ResultPoint(iLJIIIIZZ, f)}, BarcodeFormat.UPC_EAN_EXTENSION);
                    if (enumMap != null) {
                        result.LIZ(enumMap);
                    }
                    return result;
                }
                throw NotFoundException.getNotFoundInstance();
            }
            throw NotFoundException.getNotFoundInstance();
        }
    }
}
