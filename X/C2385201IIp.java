package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1IIp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385201IIp {
    public static final String[] LIZ = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    public static final String[] LIZIZ = new String[64];
    public static final String[] LIZJ = new String[256];

    static {
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = LIZJ;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = String.format("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = LIZIZ;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strArr2[1]);
        sb.append("|PADDED");
        strArr2[9] = StringBuilderCache.release(sb);
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        int i3 = 0;
        do {
            int i4 = iArr2[i3];
            int i5 = iArr[0];
            String[] strArr3 = LIZIZ;
            int i6 = i5 | i4;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strArr3[i5]);
            sb2.append('|');
            sb2.append(strArr3[i4]);
            strArr3[i6] = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strArr3[i5]);
            sb3.append('|');
            sb3.append(strArr3[i4]);
            sb3.append("|PADDED");
            strArr3[i6 | 8] = StringBuilderCache.release(sb3);
            i3++;
        } while (i3 < 3);
        while (true) {
            String[] strArr4 = LIZIZ;
            if (i < strArr4.length) {
                if (strArr4[i] == null) {
                    strArr4[i] = LIZJ[i];
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(boolean r10, int r11, int r12, byte r13, byte r14) {
        /*
            java.lang.String[] r1 = X.C2385201IIp.LIZ
            int r0 = r1.length
            r9 = 0
            r4 = 1
            if (r13 >= r0) goto L79
            r8 = r1[r13]
        L9:
            r7 = 5
            r6 = 3
            r5 = 2
            r3 = 4
            if (r14 != 0) goto L33
            java.lang.String r2 = ""
        L11:
            java.lang.Object[] r1 = new java.lang.Object[r7]
            if (r10 == 0) goto L30
            java.lang.String r0 = "<<"
        L17:
            r1[r9] = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r1[r4] = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            r1[r5] = r0
            r1[r6] = r8
            r1[r3] = r2
            java.lang.String r0 = "%s 0x%08x %5d %-13s %s"
            java.lang.String r0 = java.lang.String.format(r0, r1)
            return r0
        L30:
            java.lang.String r0 = ">>"
            goto L17
        L33:
            java.lang.String[] r1 = X.C2385201IIp.LIZJ
            if (r13 == r5) goto L76
            if (r13 == r6) goto L76
            if (r13 == r3) goto L6e
            r0 = 6
            if (r13 == r0) goto L6e
            r0 = 7
            if (r13 == r0) goto L76
            r0 = 8
            if (r13 == r0) goto L76
            r0 = 64
            if (r14 >= r0) goto L5c
            java.lang.String[] r0 = X.C2385201IIp.LIZIZ
            r2 = r0[r14]
        L4d:
            if (r13 != r7) goto L5f
            r0 = r14 & 4
            if (r0 == 0) goto L11
            java.lang.String r1 = "HEADERS"
            java.lang.String r0 = "PUSH_PROMISE"
            java.lang.String r2 = r2.replace(r1, r0)
            goto L11
        L5c:
            r2 = r1[r14]
            goto L4d
        L5f:
            if (r13 != 0) goto L11
            r0 = r14 & 32
            if (r0 == 0) goto L11
            java.lang.String r1 = "PRIORITY"
            java.lang.String r0 = "COMPRESSED"
            java.lang.String r2 = r2.replace(r1, r0)
            goto L11
        L6e:
            if (r14 != r4) goto L73
            java.lang.String r2 = "ACK"
            goto L11
        L73:
            r2 = r1[r14]
            goto L11
        L76:
            r2 = r1[r14]
            goto L11
        L79:
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.Byte r0 = java.lang.Byte.valueOf(r13)
            r1[r9] = r0
            java.lang.String r0 = "0x%02x"
            java.lang.String r8 = java.lang.String.format(r0, r1)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2385201IIp.LIZ(boolean, int, int, byte, byte):java.lang.String");
    }
}
