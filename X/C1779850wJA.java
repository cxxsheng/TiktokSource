package X;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.qrcode.decoder.DataMask;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.Version;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.0wJA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779850wJA {
    public final C1780080wJX LIZ = new C1780080wJX(C1780050wJU.LJIIJJI);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wJ0, com.google.zxing.qrcode.decoder.Version] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.zxing.FormatException] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.google.zxing.ChecksumException] */
    public final C1779220wI9 LIZ(BitMatrix bitMatrix, Map<DecodeHintType, ?> map) {
        ?? e;
        ?? r0;
        C1779870wJC c1779870wJC = new C1779870wJC(bitMatrix);
        C1779220wI9 c1779220wI9LIZIZ = null;
        c1779220wI9LIZIZ = null;
        try {
            c1779220wI9LIZIZ = LIZIZ(c1779870wJC, map);
            return c1779220wI9LIZIZ;
        } catch (ChecksumException e2) {
            e = e2;
            e = c1779220wI9LIZIZ;
            r0 = c1779220wI9LIZIZ;
            try {
                c1779870wJC.LJ();
                c1779870wJC.LIZIZ = r0;
                c1779870wJC.LIZJ = r0;
                c1779870wJC.LIZLLL = true;
                c1779870wJC.LIZLLL();
                c1779870wJC.LIZJ();
                c1779870wJC.LIZIZ();
                C1779220wI9 c1779220wI9LIZIZ2 = LIZIZ(c1779870wJC, map);
                c1779220wI9LIZIZ2.LJ = new C1779410wIS();
                return c1779220wI9LIZIZ2;
            } catch (ChecksumException | FormatException unused) {
                if (e != null) {
                    throw e;
                }
                throw e;
            }
        } catch (FormatException e3) {
            e = e3;
            e = c1779220wI9LIZIZ;
            r0 = c1779220wI9LIZIZ;
            c1779870wJC.LJ();
            c1779870wJC.LIZIZ = r0;
            c1779870wJC.LIZJ = r0;
            c1779870wJC.LIZLLL = true;
            c1779870wJC.LIZLLL();
            c1779870wJC.LIZJ();
            c1779870wJC.LIZIZ();
            C1779220wI9 c1779220wI9LIZIZ22 = LIZIZ(c1779870wJC, map);
            c1779220wI9LIZIZ22.LJ = new C1779410wIS();
            return c1779220wI9LIZIZ22;
        }
    }

    public final C1779220wI9 LIZIZ(C1779870wJC c1779870wJC, Map<DecodeHintType, ?> map) throws ChecksumException, FormatException {
        Mode modeForBits;
        int iLIZIZ;
        int i;
        int i2;
        int i3;
        int i4;
        Version versionLIZLLL = c1779870wJC.LIZLLL();
        ErrorCorrectionLevel errorCorrectionLevel = c1779870wJC.LIZJ().LIZ;
        C1779750wJ0 c1779750wJ0LIZJ = c1779870wJC.LIZJ();
        Version versionLIZLLL2 = c1779870wJC.LIZLLL();
        DataMask dataMask = DataMask.values()[c1779750wJ0LIZJ.LIZIZ];
        int height = c1779870wJC.LIZ.getHeight();
        dataMask.unmaskBitMatrix(c1779870wJC.LIZ, height);
        BitMatrix bitMatrixLIZ = versionLIZLLL2.LIZ();
        int i5 = versionLIZLLL2.LIZJ;
        byte[] bArr = new byte[i5];
        int i6 = height - 1;
        int i7 = i6;
        int i8 = 0;
        boolean z = true;
        int i9 = 0;
        int i10 = 0;
        while (i7 > 0) {
            if (i7 == 6) {
                i7 = 5;
            }
            for (int i11 = 0; i11 < height; i11++) {
                if (z) {
                    i4 = i6 - i11;
                } else {
                    i4 = i11;
                }
                int i12 = 0;
                do {
                    int i13 = i7 - i12;
                    if (!bitMatrixLIZ.get(i13, i4)) {
                        i9++;
                        i10 <<= 1;
                        if (c1779870wJC.LIZ.get(i13, i4)) {
                            i10 |= 1;
                        }
                        if (i9 == 8) {
                            bArr[i8] = (byte) i10;
                            i8++;
                            i9 = 0;
                            i10 = 0;
                        }
                    }
                    i12++;
                } while (i12 < 2);
            }
            z = !z;
            i7 -= 2;
        }
        if (i8 == versionLIZLLL2.LIZJ) {
            if (i5 == versionLIZLLL.LIZJ) {
                C1779910wJG c1779910wJG = versionLIZLLL.LIZIZ[errorCorrectionLevel.ordinal()];
                C1779930wJI[] c1779930wJIArr = c1779910wJG.LIZIZ;
                int i14 = 0;
                for (C1779930wJI c1779930wJI : c1779930wJIArr) {
                    i14 += c1779930wJI.LIZ;
                }
                C1779940wJJ[] c1779940wJJArr = new C1779940wJJ[i14];
                int i15 = 0;
                for (C1779930wJI c1779930wJI2 : c1779930wJIArr) {
                    int i16 = 0;
                    while (i16 < c1779930wJI2.LIZ) {
                        int i17 = c1779930wJI2.LIZIZ;
                        c1779940wJJArr[i15] = new C1779940wJJ(i17, new byte[c1779910wJG.LIZ + i17]);
                        i16++;
                        i15++;
                    }
                }
                int length = c1779940wJJArr[0].LIZIZ.length;
                int i18 = i14 - 1;
                while (i18 >= 0 && c1779940wJJArr[i18].LIZIZ.length != length) {
                    i18--;
                }
                int i19 = i18 + 1;
                int i20 = length - c1779910wJG.LIZ;
                int i21 = 0;
                for (int i22 = 0; i22 < i20; i22++) {
                    int i23 = 0;
                    while (i23 < i15) {
                        c1779940wJJArr[i23].LIZIZ[i22] = bArr[i21];
                        i23++;
                        i21++;
                    }
                }
                int i24 = i19;
                while (i24 < i15) {
                    c1779940wJJArr[i24].LIZIZ[i20] = bArr[i21];
                    i24++;
                    i21++;
                }
                int length2 = c1779940wJJArr[0].LIZIZ.length;
                while (i20 < length2) {
                    int i25 = 0;
                    while (i25 < i15) {
                        if (i25 < i19) {
                            i3 = i20;
                        } else {
                            i3 = i20 + 1;
                        }
                        c1779940wJJArr[i25].LIZIZ[i3] = bArr[i21];
                        i25++;
                        i21++;
                    }
                    i20++;
                }
                int i26 = 0;
                for (int i27 = 0; i27 < i14; i27++) {
                    i26 += c1779940wJJArr[i27].LIZ;
                }
                byte[] bArr2 = new byte[i26];
                int i28 = 0;
                for (int i29 = 0; i29 < i14; i29++) {
                    C1779940wJJ c1779940wJJ = c1779940wJJArr[i29];
                    byte[] bArr3 = c1779940wJJ.LIZIZ;
                    int i30 = c1779940wJJ.LIZ;
                    int length3 = bArr3.length;
                    int[] iArr = new int[length3];
                    for (int i31 = 0; i31 < length3; i31++) {
                        iArr[i31] = bArr3[i31] & 255;
                    }
                    try {
                        this.LIZ.LIZ(iArr, bArr3.length - i30);
                        for (int i32 = 0; i32 < i30; i32++) {
                            bArr3[i32] = (byte) iArr[i32];
                        }
                        int i33 = 0;
                        while (i33 < i30) {
                            bArr2[i28] = bArr3[i33];
                            i33++;
                            i28++;
                        }
                    } catch (ReedSolomonException unused) {
                        throw ChecksumException.getChecksumInstance();
                    }
                }
                C1779900wJF c1779900wJF = new C1779900wJF(bArr2);
                StringBuilder sb = new StringBuilder(50);
                ArrayList arrayList = new ArrayList(1);
                int iLIZIZ2 = -1;
                int iLIZIZ3 = -1;
                boolean z2 = false;
                CharacterSetECI characterSetECIByValue = null;
                do {
                    try {
                        if (c1779900wJF.LIZ() < 4) {
                            modeForBits = Mode.TERMINATOR;
                        } else {
                            modeForBits = Mode.forBits(c1779900wJF.LIZIZ(4));
                        }
                        int[] iArr2 = C1779880wJD.LIZ;
                        switch (iArr2[modeForBits.ordinal()]) {
                            case 5:
                                break;
                            case 6:
                            case 7:
                                z2 = true;
                                break;
                            case 8:
                                if (c1779900wJF.LIZ() >= 16) {
                                    iLIZIZ2 = c1779900wJF.LIZIZ(8);
                                    iLIZIZ3 = c1779900wJF.LIZIZ(8);
                                    break;
                                } else {
                                    throw FormatException.getFormatInstance();
                                }
                            case 9:
                                int iLIZIZ4 = c1779900wJF.LIZIZ(8);
                                if ((iLIZIZ4 & 128) == 0) {
                                    i2 = iLIZIZ4 & NitaOptAB.OPEN_ALL;
                                } else {
                                    if ((iLIZIZ4 & 192) == 128) {
                                        iLIZIZ = c1779900wJF.LIZIZ(8);
                                        i = (iLIZIZ4 & 63) << 8;
                                    } else if ((iLIZIZ4 & 224) == 192) {
                                        iLIZIZ = c1779900wJF.LIZIZ(16);
                                        i = (iLIZIZ4 & 31) << 16;
                                    } else {
                                        throw FormatException.getFormatInstance();
                                    }
                                    i2 = iLIZIZ | i;
                                }
                                characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(i2);
                                if (characterSetECIByValue == null) {
                                    throw FormatException.getFormatInstance();
                                }
                                break;
                            case 10:
                                int iLIZIZ5 = c1779900wJF.LIZIZ(4);
                                int iLIZIZ6 = c1779900wJF.LIZIZ(modeForBits.getCharacterCountBits(versionLIZLLL));
                                if (iLIZIZ5 == 1) {
                                    C1779860wJB.LIZJ(c1779900wJF, sb, iLIZIZ6);
                                    break;
                                }
                                break;
                            default:
                                int iLIZIZ7 = c1779900wJF.LIZIZ(modeForBits.getCharacterCountBits(versionLIZLLL));
                                int i34 = iArr2[modeForBits.ordinal()];
                                if (i34 != 1) {
                                    if (i34 != 2) {
                                        if (i34 != 3) {
                                            if (i34 == 4) {
                                                C1779860wJB.LIZLLL(c1779900wJF, sb, iLIZIZ7);
                                                break;
                                            } else {
                                                throw FormatException.getFormatInstance();
                                            }
                                        } else {
                                            C1779860wJB.LIZIZ(c1779900wJF, sb, iLIZIZ7, characterSetECIByValue, arrayList, map);
                                            break;
                                        }
                                    } else {
                                        C1779860wJB.LIZ(c1779900wJF, sb, iLIZIZ7, z2);
                                        break;
                                    }
                                } else {
                                    C1779860wJB.LJ(c1779900wJF, sb, iLIZIZ7);
                                    break;
                                }
                        }
                    } catch (IllegalArgumentException unused2) {
                        throw FormatException.getFormatInstance();
                    }
                } while (modeForBits != Mode.TERMINATOR);
                String string = sb.toString();
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return new C1779220wI9(bArr2, string, arrayList, errorCorrectionLevel.toString(), iLIZIZ2, iLIZIZ3);
            }
            throw new IllegalArgumentException();
        }
        throw FormatException.getFormatInstance();
    }
}
