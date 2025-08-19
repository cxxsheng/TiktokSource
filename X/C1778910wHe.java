package X;

import com.google.zxing.ChecksumException;

/* renamed from: X.0wHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778910wHe extends AbstractC1778880wHb {
    public static final char[] LIZJ = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();
    public static final int[] LIZLLL;
    public static final int LJ;
    public final StringBuilder LIZ = new StringBuilder(20);
    public final int[] LIZIZ = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, 300, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
        LIZLLL = iArr;
        LJ = iArr[47];
    }

    public static int LJFF(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            int iRound = Math.round((iArr[i4] * 9.0f) / i);
            if (iRound > 0 && iRound <= 4) {
                if ((i4 & 1) == 0) {
                    for (int i5 = 0; i5 < iRound; i5++) {
                        i3 = (i3 << 1) | 1;
                    }
                } else {
                    i3 <<= iRound;
                }
            } else {
                return -1;
            }
        }
        return i3;
    }

    public static void LJ(int i, int i2, CharSequence charSequence) throws ChecksumException {
        int iIndexOf = 0;
        int i3 = 1;
        for (int i4 = i - 1; i4 >= 0; i4--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(((StringBuilder) charSequence).charAt(i4)) * i3;
            i3++;
            if (i3 > i2) {
                i3 = 1;
            }
        }
        if (((StringBuilder) charSequence).charAt(i) != LIZJ[iIndexOf % 47]) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01a1, code lost:
    
        throw com.google.zxing.NotFoundException.getNotFoundInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01a6, code lost:
    
        throw com.google.zxing.NotFoundException.getNotFoundInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        r8 = X.C1778910wHe.LIZJ[r3];
        r11.append(r8);
        r6 = r10.length;
        r3 = 0;
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r3 >= r6) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        r1 = r1 + r10[r3];
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
    
        r6 = r17.LJII(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0074, code lost:
    
        if (r8 != '*') goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
    
        r11.deleteCharAt(r11.length() - 1);
        r3 = r10.length;
        r1 = 0;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        if (r1 >= r3) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0083, code lost:
    
        r8 = r8 + r10[r1];
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        if (r6 == r12) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ad, code lost:
    
        if (r17.LJFF(r6) == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b3, code lost:
    
        if (r11.length() < 2) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b5, code lost:
    
        r3 = r11.length();
        LJ(r3 - 2, 20, r11);
        LJ(r3 - 1, 15, r11);
        r11.setLength(r11.length() - 2);
        r10 = r11.length();
        r6 = new java.lang.StringBuilder(r10);
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d9, code lost:
    
        if (r5 >= r10) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00db, code lost:
    
        r13 = r11.charAt(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e1, code lost:
    
        if (r13 < 'a') goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e5, code lost:
    
        if (r13 > 'd') goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e9, code lost:
    
        if (r5 >= (r10 - 1)) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00eb, code lost:
    
        r5 = r5 + 1;
        r3 = r11.charAt(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f7, code lost:
    
        switch(r13) {
            case 97: goto L84;
            case 98: goto L59;
            case 99: goto L54;
            default: goto L48;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00fa, code lost:
    
        if (r3 < 'A') goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00fc, code lost:
    
        if (r3 > 'Z') goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00fe, code lost:
    
        r0 = r3 + ' ';
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0100, code lost:
    
        r0 = (char) r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0101, code lost:
    
        r6.append(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0104, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0107, code lost:
    
        if (r3 < 'A') goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0109, code lost:
    
        if (r3 > 'O') goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010b, code lost:
    
        r0 = r3 - ' ';
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x010e, code lost:
    
        if (r3 != 'Z') goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0110, code lost:
    
        r0 = ':';
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0113, code lost:
    
        if (r3 < 'A') goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0117, code lost:
    
        if (r3 > 'E') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0119, code lost:
    
        r0 = r3 - '&';
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x011e, code lost:
    
        if (r3 > 'J') goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0120, code lost:
    
        r0 = r3 - 11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0123, code lost:
    
        if (r3 > 'O') goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0125, code lost:
    
        r0 = r3 + 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x012a, code lost:
    
        if (r3 > 'T') goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x012c, code lost:
    
        r0 = r3 + '+';
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0131, code lost:
    
        if (r3 != 'U') goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0133, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0137, code lost:
    
        if (r3 != 'V') goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0139, code lost:
    
        r0 = '@';
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x013e, code lost:
    
        if (r3 != 'W') goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0140, code lost:
    
        r0 = '`';
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0145, code lost:
    
        if (r3 < 'X') goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0147, code lost:
    
        if (r3 > 'Z') goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0149, code lost:
    
        r0 = 127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x014c, code lost:
    
        if (r3 < 'A') goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x014e, code lost:
    
        if (r3 > 'Z') goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0150, code lost:
    
        r0 = r3 - '@';
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0153, code lost:
    
        r6.append(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x015b, code lost:
    
        throw com.google.zxing.FormatException.getFormatInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0160, code lost:
    
        throw com.google.zxing.FormatException.getFormatInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0165, code lost:
    
        throw com.google.zxing.FormatException.getFormatInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x016a, code lost:
    
        throw com.google.zxing.FormatException.getFormatInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x016f, code lost:
    
        throw com.google.zxing.FormatException.getFormatInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0170, code lost:
    
        r1 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x019c, code lost:
    
        return new com.google.zxing.Result(r6.toString(), null, new com.google.zxing.ResultPoint[]{new com.google.zxing.ResultPoint((r9[1] + r9[0]) / 2.0f, r1), new com.google.zxing.ResultPoint(r4 + (r8 / 2.0f), r1)}, com.google.zxing.BarcodeFormat.CODE_93);
     */
    @Override // X.AbstractC1778880wHb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.zxing.Result LIZ(int r16, X.C1779130wI0 r17, java.util.Map<com.google.zxing.DecodeHintType, ?> r18) throws com.google.zxing.NotFoundException, com.google.zxing.ChecksumException, com.google.zxing.FormatException {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1778910wHe.LIZ(int, X.0wI0, java.util.Map):com.google.zxing.Result");
    }
}
