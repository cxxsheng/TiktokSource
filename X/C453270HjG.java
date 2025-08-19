package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* renamed from: X.0HjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453270HjG {
    public static byte[] LIZJ(String str) {
        FileInputStream fileInputStream;
        byte[] bArr = new byte[0];
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(new File(str));
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.a.rif.xb.ut.RifleAppUtils", "readFileByPath", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[4096];
            while (true) {
                int i = fileInputStream.read(bArr2);
                if (-1 != i) {
                    byteArrayOutputStream.write(bArr2, 0, i);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    fileInputStream.close();
                    return byteArray;
                }
            }
        } catch (IOException e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.xb.ut.RifleAppUtils", "readFileByPath", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileInputStream2 != null) {
                fileInputStream2.close();
                return bArr;
            }
            return bArr;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                    throw th;
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.ie.a.rif.xb.ut.RifleAppUtils", "readFileByPath", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    throw th;
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:67|(2:155|68)|(2:157|69)|(6:159|70|(1:72)|73|149|74)|102|148|(10:153|104|(1:108)|109|161|110|(1:112)|113|114|115)|134) */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x021a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x021b, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.ie.a.rif.xb.ut.RifleAppUtils", "con1uritpat", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r16, android.net.Uri r17) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C453270HjG.LIZ(android.content.Context, android.net.Uri):java.lang.String");
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0044: MOVE (r7 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:67436612), block:B:23:0x0044 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f A[PHI: r5
      0x003f: PHI (r5v3 android.database.Cursor) = (r5v2 android.database.Cursor), (r5v5 android.database.Cursor) binds: [B:19:0x003d, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(android.content.Context r8, android.net.Uri r9, java.lang.String r10, java.lang.String[] r11) throws java.lang.Throwable {
        /*
            java.lang.String r1 = "_data"
            java.lang.String[] r4 = new java.lang.String[]{r1}
            r7 = 0
            android.content.ContentResolver r2 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L2b java.lang.IllegalArgumentException -> L2d
            r6 = r11
            r5 = r10
            r3 = r9
            android.database.Cursor r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L2b java.lang.IllegalArgumentException -> L2d
            if (r5 == 0) goto L28
            boolean r0 = r5.moveToFirst()     // Catch: java.lang.IllegalArgumentException -> L26 java.lang.Throwable -> L43
            if (r0 == 0) goto L28
            int r0 = r5.getColumnIndexOrThrow(r1)     // Catch: java.lang.IllegalArgumentException -> L26 java.lang.Throwable -> L43
            java.lang.String r0 = r5.getString(r0)     // Catch: java.lang.IllegalArgumentException -> L26 java.lang.Throwable -> L43
            r5.close()
            return r0
        L26:
            r4 = move-exception
            goto L2f
        L28:
            if (r5 == 0) goto L42
            goto L3f
        L2b:
            r0 = move-exception
            goto L45
        L2d:
            r4 = move-exception
            r5 = r7
        L2f:
            java.lang.String r3 = "c.b.ie.a.rif.xb.ut.RifleAppUtils"
            java.lang.String r2 = "gdcol4"
            java.lang.String r1 = "java/lang/IllegalArgumentException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L43
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L43
            if (r5 == 0) goto L42
        L3f:
            r5.close()
        L42:
            return r7
        L43:
            r0 = move-exception
            r7 = r5
        L45:
            if (r7 == 0) goto L4a
            r7.close()
        L4a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C453270HjG.LIZIZ(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }
}
