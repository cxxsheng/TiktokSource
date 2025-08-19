package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0I7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465720I7z {
    public static Keva LIZ;
    public static volatile String LIZIZ;
    public static final ConcurrentHashMap<String, Boolean> LIZJ = new ConcurrentHashMap<>();

    public static Keva LIZIZ() {
        Keva keva = LIZ;
        if (keva == null) {
            Keva repo = Keva.getRepo("ab_repo_cold_boot");
            LIZ = repo;
            return repo;
        }
        return keva;
    }

    public static Boolean LIZLLL(String str) throws Throwable {
        boolean zLIZ;
        if (!C0I80.LIZ) {
            return null;
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap = LIZJ;
        Boolean bool = concurrentHashMap.get(str);
        if (bool != null) {
            return bool;
        }
        if (TextUtils.isEmpty(str)) {
            zLIZ = false;
        } else {
            zLIZ = LIZ(str);
        }
        concurrentHashMap.put(str, Boolean.valueOf(zLIZ));
        return Boolean.valueOf(zLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(java.lang.String r8) throws java.lang.Throwable {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "gsyspro1"
            java.lang.String r3 = "c.s.a.u.aw.op.slo.fin1"
            r7 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.lang.String r0 = "getprop "
            r1.append(r0)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            r1.append(r8)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.lang.Process r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(r2, r0)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            r0 = 1024(0x400, float:1.435E-42)
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L46
            java.lang.String r1 = r2.readLine()     // Catch: java.io.IOException -> L42 java.lang.Throwable -> L4c
            r2.close()     // Catch: java.io.IOException -> L42 java.lang.Throwable -> L4c
            r2.close()     // Catch: java.io.IOException -> L3c
            goto L41
        L3c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            return r1
        L41:
            return r1
        L42:
            r0 = move-exception
            goto L48
        L44:
            r1 = move-exception
            goto L4e
        L46:
            r0 = move-exception
            r2 = r7
        L48:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4c
            goto L59
        L4c:
            r1 = move-exception
            r7 = r2
        L4e:
            if (r7 == 0) goto L58
            r7.close()     // Catch: java.io.IOException -> L54
            throw r1
        L54:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L58:
            throw r1
        L59:
            if (r2 == 0) goto L63
            r2.close()     // Catch: java.io.IOException -> L5f
            return r7
        L5f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L63:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C465720I7z.LIZJ(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (r1.toLowerCase().contains("oppo") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0072, code lost:
    
        if (r1.toLowerCase().contains("funtouch") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008b, code lost:
    
        if (r1.contains("HUAWEI") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bc, code lost:
    
        if (r1.contains("QiKU") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0109, code lost:
    
        if (r1.toLowerCase().contains("flyme") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0133, code lost:
    
        if (r1.contains("VIBEUI_V2") != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r5) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C465720I7z.LIZ(java.lang.String):boolean");
    }
}
