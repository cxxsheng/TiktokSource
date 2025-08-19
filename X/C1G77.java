package X;

/* renamed from: X.1G77, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G77 {
    public final C1G7Q LIZ;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1G7L LIZ() throws java.lang.Throwable {
        /*
            r13 = this;
            java.lang.String r6 = "c.b.reparo.co.par3.LocalRecordParser"
            java.lang.String r5 = "1"
            java.lang.String r4 = "LocalRecordParser"
            java.lang.String r9 = "close lock helper failed.(read)"
            java.lang.String r8 = "java/io/IOException"
            java.lang.String r7 = "readFileContent"
            X.1G7Q r0 = r13.LIZ
            java.io.File r10 = r0.LIZ()
            X.1G7Q r3 = r13.LIZ
            java.io.File r0 = r3.LIZLLL
            if (r0 != 0) goto L25
            java.io.File r2 = new java.io.File
            java.io.File r1 = r3.LIZIZ()
            java.lang.String r0 = "public.lock"
            r2.<init>(r1, r0)
            r3.LIZLLL = r2
        L25:
            java.io.File r0 = r3.LIZLLL
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r12 = 0
            X.C0HT2.LIZLLL(r10)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            r3.<init>(r10)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5d
            X.0IHA r10 = new X.0IHA     // Catch: java.io.IOException -> L56 java.lang.Throwable -> Lbf
            r10.<init>(r0)     // Catch: java.io.IOException -> L56 java.lang.Throwable -> Lbf
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L51 java.io.IOException -> L53
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L51 java.io.IOException -> L53
            r0 = 1024(0x400, float:1.435E-42)
            char[] r12 = new char[r0]     // Catch: java.io.IOException -> L4f java.lang.Throwable -> Laf
        L43:
            int r1 = r2.read(r12)     // Catch: java.io.IOException -> L4f java.lang.Throwable -> Laf
            r0 = -1
            if (r1 == r0) goto L6b
            r0 = 0
            r11.append(r12, r0, r1)     // Catch: java.io.IOException -> L4f java.lang.Throwable -> Laf
            goto L43
        L4f:
            r1 = move-exception
            goto L61
        L51:
            r1 = move-exception
            goto Lb1
        L53:
            r1 = move-exception
            r2 = r12
            goto L61
        L56:
            r1 = move-exception
            r10 = r12
            r2 = r12
            goto L61
        L5a:
            r1 = move-exception
            r3 = r12
            goto Lc0
        L5d:
            r1 = move-exception
            r10 = r12
            r2 = r12
            r3 = r12
        L61:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r8, r5)     // Catch: java.lang.Throwable -> Laf
            java.lang.String r0 = "read local record failed."
            X.C2331381G7p.LIZIZ(r4, r0, r1)     // Catch: java.lang.Throwable -> Laf
            if (r10 == 0) goto L76
        L6b:
            r10.close()     // Catch: java.io.IOException -> L6f
            goto L76
        L6f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r5)
            X.C2331381G7p.LIZIZ(r4, r9, r0)
        L76:
            X.C439690H5w.LIZ(r3)
            X.C439690H5w.LIZ(r2)
            java.lang.String r3 = r11.toString()
            X.1G7L r0 = X.C1G71.LIZ(r3)     // Catch: java.lang.Exception -> L87
            if (r0 != 0) goto Lae
            goto La9
        L87:
            r2 = move-exception
            java.lang.String r1 = "rea"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r6, r1, r0, r5)
            X.1G7Q r0 = r13.LIZ
            java.io.File r0 = r0.LIZ()
            X.C0HT2.LIZJ(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "parse local-record.info failed. "
            r1.<init>(r0)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            X.C2331381G7p.LIZ(r4, r0)
        La9:
            X.1G7L r0 = new X.1G7L
            r0.<init>()
        Lae:
            return r0
        Laf:
            r1 = move-exception
            r12 = r2
        Lb1:
            if (r10 == 0) goto Lc0
            r10.close()     // Catch: java.io.IOException -> Lb7
            goto Lc0
        Lb7:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r5)
            X.C2331381G7p.LIZIZ(r4, r9, r0)
            goto Lc0
        Lbf:
            r1 = move-exception
        Lc0:
            X.C439690H5w.LIZ(r3)
            X.C439690H5w.LIZ(r12)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1G77.LIZ():X.1G7L");
    }

    public C1G77(C1G7Q c1g7q) {
        this.LIZ = c1g7q;
    }
}
