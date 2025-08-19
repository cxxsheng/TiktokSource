package X;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Arrays;
import java.util.Map;

/* renamed from: X.0wHd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778900wHd extends AbstractC1778880wHb {
    public static final int[] LIZLLL = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 168, 162, 138, 42};
    public final boolean LIZ;
    public final StringBuilder LIZIZ = new StringBuilder(20);
    public final int[] LIZJ = new int[9];

    public C1778900wHd(boolean z) {
        this.LIZ = z;
    }

    public static int LJ(int[] iArr) {
        int length = iArr.length;
        int i = 0;
        while (true) {
            int i2 = UserPublishActiveness.INVALID_VALUE;
            for (int i3 : iArr) {
                if (i3 < i2 && i3 > i) {
                    i2 = i3;
                }
            }
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                int i8 = iArr[i7];
                if (i8 > i2) {
                    i5 |= 1 << ((length - 1) - i7);
                    i4++;
                    i6 += i8;
                }
            }
            if (i4 != 3) {
                if (i4 <= 3) {
                    return -1;
                }
                i = i2;
            } else {
                for (int i9 = 0; i9 < length && i4 > 0; i9++) {
                    int i10 = iArr[i9];
                    if (i10 > i2) {
                        i4--;
                        if ((i10 << 1) >= i6) {
                            return -1;
                        }
                    }
                }
                return i5;
            }
        }
    }

    @Override // X.AbstractC1778880wHb
    public final Result LIZ(int i, C1779130wI0 c1779130wI0, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException {
        char cCharAt;
        int[] iArr = this.LIZJ;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.LIZIZ;
        sb.setLength(0);
        int i2 = c1779130wI0.b;
        int iLJII = c1779130wI0.LJII(0);
        int length = iArr.length;
        boolean z = false;
        int i3 = 0;
        int i4 = iLJII;
        while (iLJII < i2) {
            if (c1779130wI0.LJFF(iLJII) != z) {
                iArr[i3] = iArr[i3] + 1;
            } else {
                if (i3 == length - 1) {
                    int i5 = 148;
                    if (LJ(iArr) == 148 && c1779130wI0.LJIIIZ(Math.max(0, i4 - ((iLJII - i4) / 2)), i4)) {
                        int[] iArr2 = {i4, iLJII};
                        int iLJII2 = c1779130wI0.LJII(iLJII);
                        int i6 = c1779130wI0.b;
                        while (true) {
                            AbstractC1778880wHb.LIZJ(iLJII2, c1779130wI0, iArr);
                            int iLJ = LJ(iArr);
                            if (iLJ >= 0) {
                                int i7 = 0;
                                while (true) {
                                    if (i7 < 43) {
                                        if (LIZLLL[i7] == iLJ) {
                                            cCharAt = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i7);
                                            break;
                                        }
                                        i7++;
                                    } else if (iLJ == i5) {
                                        cCharAt = '*';
                                    } else {
                                        throw NotFoundException.getNotFoundInstance();
                                    }
                                }
                                sb.append(cCharAt);
                                int i8 = iLJII2;
                                for (int i9 : iArr) {
                                    i8 += i9;
                                }
                                int iLJII3 = c1779130wI0.LJII(i8);
                                if (cCharAt == '*') {
                                    sb.setLength(sb.length() - 1);
                                    int i10 = 0;
                                    for (int i11 : iArr) {
                                        i10 += i11;
                                    }
                                    int i12 = (iLJII3 - iLJII2) - i10;
                                    if (iLJII3 != i6 && (i12 << 1) < i10) {
                                        throw NotFoundException.getNotFoundInstance();
                                    }
                                    if (this.LIZ) {
                                        int length2 = sb.length() - 1;
                                        int iIndexOf = 0;
                                        for (int i13 = 0; i13 < length2; i13++) {
                                            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.LIZIZ.charAt(i13));
                                        }
                                        if (sb.charAt(length2) == "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(iIndexOf % 43)) {
                                            sb.setLength(length2);
                                        } else {
                                            throw ChecksumException.getChecksumInstance();
                                        }
                                    }
                                    if (sb.length() != 0) {
                                        float f = i;
                                        return new Result(sb.toString(), null, new ResultPoint[]{new ResultPoint((iArr2[1] + iArr2[0]) / 2.0f, f), new ResultPoint(iLJII2 + (i10 / 2.0f), f)}, BarcodeFormat.CODE_39);
                                    }
                                    throw NotFoundException.getNotFoundInstance();
                                }
                                iLJII2 = iLJII3;
                                i5 = 148;
                            } else {
                                throw NotFoundException.getNotFoundInstance();
                            }
                        }
                    } else {
                        i4 += iArr[0] + iArr[1];
                        int i14 = i3 - 1;
                        System.arraycopy(iArr, 2, iArr, 0, i14);
                        iArr[i14] = 0;
                        iArr[i3] = 0;
                        i3 = i14;
                    }
                } else {
                    i3++;
                }
                iArr[i3] = 1;
                z = !z;
            }
            iLJII++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
