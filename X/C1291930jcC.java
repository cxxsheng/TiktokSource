package X;

import com.bytedance.keva.Keva;
import com.bytedance.zoin.zstd.ZstdInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0jcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291930jcC {
    public static final C1291930jcC LIZ = new C1291930jcC();
    public static final Keva LIZIZ = Keva.getRepo("zstd_dict_file_repo");
    public static final Keva LIZJ = Keva.getRepo("zstd_path_version_repo");
    public static final Map<String, byte[]> LIZLLL = new LinkedHashMap();
    public static Map<String, String> LJ;

    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] LIZIZ(java.io.InputStream r11) throws java.lang.Throwable {
        /*
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "1"
            java.lang.String r4 = "reaalbyt1"
            java.lang.String r3 = "c.b.ie.u.aw.n.zs.zst"
            java.lang.String r0 = "inputStream"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r10 = 4096(0x1000, float:5.74E-42)
            byte[] r9 = new byte[r10]
            r2 = 0
            java.io.ByteArrayOutputStream r8 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L42 java.lang.Throwable -> L47
            r8.<init>()     // Catch: java.io.IOException -> L42 java.lang.Throwable -> L47
        L17:
            r7 = 0
            int r1 = r11.read(r9, r7, r10)     // Catch: java.lang.Throwable -> L33
            r0 = -1
            if (r1 == r0) goto L23
            r8.write(r9, r7, r1)     // Catch: java.lang.Throwable -> L33
            goto L17
        L23:
            byte[] r1 = r8.toByteArray()     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = "toByteArray(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L33
            kotlin.io.CloseableKt.closeFinally(r8, r2)     // Catch: java.io.IOException -> L42 java.lang.Throwable -> L47
            r11.close()
            return r1
        L33:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)     // Catch: java.lang.Throwable -> L3c
            throw r1     // Catch: java.lang.Throwable -> L3a
        L3a:
            r0 = move-exception
            goto L3e
        L3c:
            r0 = move-exception
            r1 = r2
        L3e:
            kotlin.io.CloseableKt.closeFinally(r8, r1)     // Catch: java.io.IOException -> L42 java.lang.Throwable -> L47
            throw r0     // Catch: java.io.IOException -> L42 java.lang.Throwable -> L47
        L42:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)     // Catch: java.lang.Throwable -> L47
            throw r0     // Catch: java.lang.Throwable -> L49
        L47:
            r1 = move-exception
            goto L4b
        L49:
            r1 = move-exception
            r2 = r0
        L4b:
            if (r2 != 0) goto L51
            r11.close()
            throw r1
        L51:
            r11.close()     // Catch: java.io.IOException -> L55
            throw r1
        L55:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            kotlin.ExceptionsKt__ExceptionsKt.addSuppressed(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1291930jcC.LIZIZ(java.io.InputStream):byte[]");
    }

    public static ZstdInputStream LIZ(InputStream inputStream, String str) {
        byte[] bArrLIZIZ;
        ZstdInputStream zstdInputStream = new ZstdInputStream(inputStream);
        if (str != null) {
            synchronized (LIZ) {
                Map<String, byte[]> map = LIZLLL;
                bArrLIZIZ = (byte[]) ((LinkedHashMap) map).get(str);
                if (bArrLIZIZ == null) {
                    File file = new File(LIZIZ.getString(str, ""));
                    if (file.exists()) {
                        bArrLIZIZ = LIZIZ(new FileInputStream(file));
                        map.put(str, bArrLIZIZ);
                    }
                }
            }
            zstdInputStream.setDict(bArrLIZIZ);
        }
        return zstdInputStream;
    }
}
