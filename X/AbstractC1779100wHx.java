package X;

import com.GlobalProxyLancet;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: X.0wHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1779100wHx implements InterfaceC1779070wHu {
    public static final Pattern LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[0-9]+");

    public abstract boolean[] LIZJ(String str);

    public int LIZLLL() {
        return 10;
    }

    public abstract Collection<BarcodeFormat> LJ();

    public static void LIZIZ(String str) {
        if (LIZ.matcher(str).matches()) {
        } else {
            throw new IllegalArgumentException("Input should only contain digits 0-9");
        }
    }

    public static int LIZ(boolean[] zArr, int i, int[] iArr, boolean z) {
        int i2 = 0;
        for (int i3 : iArr) {
            int i4 = 0;
            while (i4 < i3) {
                zArr[i] = z;
                i4++;
                i++;
            }
            i2 += i3;
            z = !z;
        }
        return i2;
    }

    @Override // X.InterfaceC1779070wHu
    public final BitMatrix encode(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws NumberFormatException {
        if (!str.isEmpty()) {
            if (i >= 0 && i2 >= 0) {
                Collection<BarcodeFormat> collectionLJ = LJ();
                if (collectionLJ != null && !collectionLJ.contains(barcodeFormat)) {
                    throw new IllegalArgumentException("Can only encode " + collectionLJ + ", but got " + barcodeFormat);
                }
                int iLIZLLL = LIZLLL();
                if (map != null) {
                    EncodeHintType encodeHintType = EncodeHintType.MARGIN;
                    if (map.containsKey(encodeHintType)) {
                        iLIZLLL = Integer.parseInt(map.get(encodeHintType).toString());
                    }
                }
                boolean[] zArrLIZJ = LIZJ(str);
                int length = zArrLIZJ.length;
                int i3 = iLIZLLL + length;
                int iMax = Math.max(i, i3);
                int iMax2 = Math.max(1, i2);
                int i4 = iMax / i3;
                int i5 = (iMax - (length * i4)) / 2;
                BitMatrix bitMatrix = new BitMatrix(iMax, iMax2);
                int i6 = 0;
                while (i6 < length) {
                    if (zArrLIZJ[i6]) {
                        bitMatrix.LJIIIIZZ(i5, 0, i4, iMax2);
                    }
                    i6++;
                    i5 += i4;
                }
                return bitMatrix;
            }
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i + 'x' + i2);
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
