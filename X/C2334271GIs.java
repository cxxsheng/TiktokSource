package X;

import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;

/* renamed from: X.1GIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334271GIs {
    public static int LIZIZ(int i, String str) {
        int iLIZ = C2334281GIt.LIZ(str);
        return iLIZ + C2334281GIt.LIZIZ(iLIZ) + C2334281GIt.LIZIZ(i << 3);
    }

    public static void LIZ(C2334281GIt c2334281GIt, int i, String str) {
        char cCharAt;
        c2334281GIt.LIZJ((i << 3) | 2);
        c2334281GIt.LIZJ(C2334281GIt.LIZ(str));
        int i2 = 0;
        while (i2 < str.length()) {
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < 128) {
                byte[] bArr = c2334281GIt.LIZ;
                int i3 = c2334281GIt.LIZIZ;
                c2334281GIt.LIZIZ = i3 + 1;
                bArr[i3] = (byte) cCharAt2;
            } else if (cCharAt2 < 2048) {
                byte[] bArr2 = c2334281GIt.LIZ;
                int i4 = c2334281GIt.LIZIZ;
                int i5 = i4 + 1;
                bArr2[i4] = (byte) ((cCharAt2 >> 6) | 192);
                c2334281GIt.LIZIZ = i5 + 1;
                bArr2[i5] = (byte) ((cCharAt2 & '?') | 128);
            } else if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                int i6 = i2 + 1;
                if (i6 < str.length()) {
                    cCharAt = str.charAt(i6);
                } else {
                    cCharAt = 0;
                }
                if (cCharAt2 <= 56319 && cCharAt >= 56320 && cCharAt <= 57343) {
                    int i7 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt)) + LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
                    byte[] bArr3 = c2334281GIt.LIZ;
                    int i8 = c2334281GIt.LIZIZ;
                    int i9 = i8 + 1;
                    bArr3[i8] = (byte) ((i7 >> 18) | ReportExperiment.MASK_REPORT);
                    int i10 = i9 + 1;
                    bArr3[i9] = (byte) (((i7 >> 12) & 63) | 128);
                    int i11 = i10 + 1;
                    bArr3[i10] = (byte) (((i7 >> 6) & 63) | 128);
                    c2334281GIt.LIZIZ = i11 + 1;
                    bArr3[i11] = (byte) ((i7 & 63) | 128);
                    i2 += 2;
                } else {
                    byte[] bArr4 = c2334281GIt.LIZ;
                    int i12 = c2334281GIt.LIZIZ;
                    c2334281GIt.LIZIZ = i12 + 1;
                    bArr4[i12] = 63;
                    i2 = i6;
                }
            } else {
                byte[] bArr5 = c2334281GIt.LIZ;
                int i13 = c2334281GIt.LIZIZ;
                int i14 = i13 + 1;
                bArr5[i13] = (byte) ((cCharAt2 >> '\f') | 224);
                int i15 = i14 + 1;
                bArr5[i14] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                c2334281GIt.LIZIZ = i15 + 1;
                bArr5[i15] = (byte) ((cCharAt2 & '?') | 128);
            }
            i2++;
        }
    }
}
