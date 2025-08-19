package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Hxg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462210Hxg {
    public static final Map<String, Object> LIZ = new ConcurrentHashMap();

    public static void LIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.uti.dev1", "closeSafety", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static int LIZIZ(byte[] bArr, int i) {
        byte b;
        while (i < bArr.length && (b = bArr[i]) != 10) {
            if (Character.isDigit(b)) {
                int i2 = i + 1;
                while (i2 < bArr.length && Character.isDigit(bArr[i2])) {
                    i2++;
                }
                return Integer.parseInt(new String(bArr, 0, i, i2 - i));
            }
            i++;
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x003c, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[Catch: NumberFormatException -> 0x003f, IOException -> 0x0046, TryCatch #2 {IOException -> 0x0046, NumberFormatException -> 0x003f, blocks: (B:3:0x000c, B:5:0x0013, B:12:0x0022, B:14:0x002c, B:16:0x0034, B:18:0x0039, B:19:0x003c, B:9:0x001d), top: B:26:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001d A[Catch: NumberFormatException -> 0x003f, IOException -> 0x0046, TryCatch #2 {IOException -> 0x0046, NumberFormatException -> 0x003f, blocks: (B:3:0x000c, B:5:0x0013, B:12:0x0022, B:14:0x002c, B:16:0x0034, B:18:0x0039, B:19:0x003c, B:9:0x001d), top: B:26:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZJ(java.lang.String r11, java.io.FileInputStream r12) throws java.io.IOException {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "pafifova"
            java.lang.String r4 = "c.s.u.eff1.uti.dev1"
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r9 = new byte[r0]
            r10 = -1
            int r8 = r12.read(r9)     // Catch: java.lang.NumberFormatException -> L3f java.io.IOException -> L46
            r7 = 0
        L11:
            if (r7 >= r8) goto L45
            r1 = r9[r7]     // Catch: java.lang.NumberFormatException -> L3f java.io.IOException -> L46
            r0 = 10
            if (r1 == r0) goto L1d
            if (r7 != 0) goto L3c
            if (r1 != r0) goto L1f
        L1d:
            int r7 = r7 + 1
        L1f:
            r3 = r7
        L20:
            if (r3 >= r8) goto L3c
            int r2 = r3 - r7
            r1 = r9[r3]     // Catch: java.lang.NumberFormatException -> L3f java.io.IOException -> L46
            char r0 = r11.charAt(r2)     // Catch: java.lang.NumberFormatException -> L3f java.io.IOException -> L46
            if (r1 != r0) goto L3c
            int r0 = r11.length()     // Catch: java.lang.NumberFormatException -> L3f java.io.IOException -> L46
            int r0 = r0 + (-1)
            if (r2 != r0) goto L39
            int r0 = LIZIZ(r9, r3)     // Catch: java.lang.NumberFormatException -> L3f java.io.IOException -> L46
            return r0
        L39:
            int r3 = r3 + 1
            goto L20
        L3c:
            int r7 = r7 + 1
            goto L11
        L3f:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NumberFormatException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
        L45:
            return r10
        L46:
            r1 = move-exception
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C462210Hxg.LIZJ(java.lang.String, java.io.FileInputStream):int");
    }
}
