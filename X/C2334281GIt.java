package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;

/* renamed from: X.1GIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334281GIt {
    public byte[] LIZ;
    public int LIZIZ;

    public static int LIZIZ(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public final void LIZJ(int i) {
        while ((i & (-128)) != 0) {
            byte[] bArr = this.LIZ;
            int i2 = this.LIZIZ;
            this.LIZIZ = i2 + 1;
            bArr[i2] = (byte) ((i & NitaOptAB.OPEN_ALL) | 128);
            i >>>= 7;
        }
        byte[] bArr2 = this.LIZ;
        int i3 = this.LIZIZ;
        this.LIZIZ = i3 + 1;
        bArr2[i3] = (byte) i;
    }

    public final void LIZLLL(long j) {
        while (((-128) & j) != 0) {
            byte[] bArr = this.LIZ;
            int i = this.LIZIZ;
            this.LIZIZ = i + 1;
            bArr[i] = (byte) ((((int) j) & NitaOptAB.OPEN_ALL) | 128);
            j >>>= 7;
        }
        byte[] bArr2 = this.LIZ;
        int i2 = this.LIZIZ;
        this.LIZIZ = i2 + 1;
        bArr2[i2] = (byte) j;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(java.lang.String r7) {
        /*
            int r6 = r7.length()
            r5 = 0
            r4 = 0
        L6:
            if (r5 >= r6) goto L45
            char r1 = r7.charAt(r5)
            r0 = 128(0x80, float:1.794E-43)
            if (r1 < r0) goto L42
            r0 = 2048(0x800, float:2.87E-42)
            if (r1 >= r0) goto L19
            int r4 = r4 + 2
        L16:
            int r5 = r5 + 1
            goto L6
        L19:
            r0 = 55296(0xd800, float:7.7486E-41)
            if (r1 < r0) goto L3f
            r3 = 57343(0xdfff, float:8.0355E-41)
            if (r1 > r3) goto L3f
            r0 = 56319(0xdbff, float:7.892E-41)
            if (r1 > r0) goto L42
            int r2 = r5 + 1
            if (r2 >= r6) goto L42
            char r1 = r7.charAt(r2)
            r0 = 56320(0xdc00, float:7.8921E-41)
            if (r1 < r0) goto L42
            char r0 = r7.charAt(r2)
            if (r0 > r3) goto L42
            int r4 = r4 + 4
            r5 = r2
            goto L16
        L3f:
            int r4 = r4 + 3
            goto L16
        L42:
            int r4 = r4 + 1
            goto L16
        L45:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2334281GIt.LIZ(java.lang.String):int");
    }
}
