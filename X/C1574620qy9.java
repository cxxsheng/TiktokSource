package X;

/* renamed from: X.0qy9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574620qy9 extends AbstractC1574610qy8 {
    @Override // X.AbstractC1574610qy8
    public final boolean LIZ() {
        boolean z;
        String str;
        C1574520qxz c1574520qxz = this.LIZ;
        if (c1574520qxz != null && (str = c1574520qxz.LIZJ) != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0059: MOVE (r10 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:327769), block:B:29:0x0059 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f A[Catch: IOException -> 0x0063, TRY_LEAVE, TryCatch #0 {IOException -> 0x0063, blocks: (B:30:0x005a, B:32:0x005f), top: B:37:0x005a }] */
    @Override // X.AbstractC1574610qy8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] LIZIZ() throws java.lang.Throwable {
        /*
            r11 = this;
            X.0qxz r0 = r11.LIZ
            r10 = 0
            if (r0 == 0) goto L1f
            java.lang.String r0 = r0.LIZJ
        L7:
            r9 = 0
            byte[] r0 = android.util.Base64.decode(r0, r9)
            java.lang.String r8 = "java/io/IOException"
            java.lang.String r7 = "1"
            java.lang.String r6 = "dec3"
            java.lang.String r5 = "c.b.ie.a.loki_lynx.co.dy.ha.GZipEncodeUtils"
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream
            r4.<init>()
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream
            r3.<init>(r0)
            goto L21
        L1f:
            r0 = r10
            goto L7
        L21:
            java.util.zip.GZIPInputStream r2 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L38
            r0 = 2048(0x800, float:2.87E-42)
            byte[] r1 = new byte[r0]     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L58
        L2a:
            int r0 = r2.read(r1)     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L58
            if (r0 < 0) goto L45
            r4.write(r1, r9, r0)     // Catch: java.lang.Exception -> L34 java.lang.Throwable -> L58
            goto L2a
        L34:
            r1 = move-exception
            goto L3a
        L36:
            r1 = move-exception
            goto L5a
        L38:
            r1 = move-exception
            r2 = r10
        L3a:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)     // Catch: java.lang.Throwable -> L58
            r3.close()     // Catch: java.io.IOException -> L4c
            if (r2 == 0) goto L53
            goto L48
        L45:
            r3.close()     // Catch: java.io.IOException -> L4c
        L48:
            r2.close()     // Catch: java.io.IOException -> L4c
            goto L53
        L4c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r8, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L53:
            byte[] r0 = r4.toByteArray()
            return r0
        L58:
            r1 = move-exception
            r10 = r2
        L5a:
            r3.close()     // Catch: java.io.IOException -> L63
            if (r10 == 0) goto L6a
            r10.close()     // Catch: java.io.IOException -> L63
            throw r1
        L63:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r8, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L6a:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1574620qy9.LIZIZ():byte[]");
    }

    @Override // X.AbstractC1574610qy8
    public final void LIZJ(byte[] bArr) {
        String str;
        C1574520qxz c1574520qxz = this.LIZ;
        if (c1574520qxz != null && (str = c1574520qxz.LIZIZ) != null) {
            C1574590qy6.LIZ(str, bArr);
        }
    }
}
