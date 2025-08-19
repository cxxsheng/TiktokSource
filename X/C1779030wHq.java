package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import java.util.Collection;
import java.util.Collections;

/* renamed from: X.0wHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779030wHq extends AbstractC1779090wHw {
    @Override // X.AbstractC1779100wHx
    public final Collection<BarcodeFormat> LJ() {
        return Collections.singleton(BarcodeFormat.EAN_13);
    }

    @Override // X.AbstractC1779100wHx
    public final boolean[] LIZJ(String str) {
        int length = str.length();
        if (length != 12) {
            if (length == 13) {
                try {
                    if (!AbstractC1778980wHl.LJFF(str)) {
                        throw new IllegalArgumentException("Contents do not pass checksum");
                    }
                } catch (FormatException unused) {
                    throw new IllegalArgumentException("Illegal contents");
                }
            } else {
                throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
            }
        } else {
            try {
                int iLJIILIIL = AbstractC1778980wHl.LJIILIIL(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(iLJIILIIL);
                str = StringBuilderCache.release(sb);
            } catch (FormatException e) {
                throw new IllegalArgumentException(e);
            }
        }
        AbstractC1779100wHx.LIZIZ(str);
        int i = C1779060wHt.LJIIIZ[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iLIZ = AbstractC1779100wHx.LIZ(zArr, 0, AbstractC1778980wHl.LIZLLL, true);
        for (int i2 = 1; i2 <= 6; i2++) {
            int iDigit = Character.digit(str.charAt(i2), 10);
            if (((i >> (6 - i2)) & 1) == 1) {
                iDigit += 10;
            }
            iLIZ += AbstractC1779100wHx.LIZ(zArr, iLIZ, AbstractC1778980wHl.LJII[iDigit], false);
        }
        int iLIZ2 = iLIZ + AbstractC1779100wHx.LIZ(zArr, iLIZ, AbstractC1778980wHl.LJ, false);
        for (int i3 = 7; i3 <= 12; i3++) {
            iLIZ2 += AbstractC1779100wHx.LIZ(zArr, iLIZ2, AbstractC1778980wHl.LJI[Character.digit(str.charAt(i3), 10)], true);
        }
        AbstractC1779100wHx.LIZ(zArr, iLIZ2, AbstractC1778980wHl.LIZLLL, true);
        return zArr;
    }
}
