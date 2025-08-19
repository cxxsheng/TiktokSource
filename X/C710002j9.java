package X;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: X.02j9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C710002j9 {
    public static String LIZ = null;
    public static int LIZIZ = -1;

    /* JADX WARN: Can't wrap try/catch for region: R(7:33|(4:64|34|69|35)|(3:71|37|50)|62|46|49|50) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e8, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.pla3.ut.pro28", "gcuprnabpro16", "java/io/IOException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0083 A[PHI: r2
      0x0083: PHI (r2v4 java.io.BufferedReader) = (r2v16 java.io.BufferedReader), (r2v17 java.io.BufferedReader), (r2v18 java.io.BufferedReader) binds: [B:28:0x007b, B:23:0x0071, B:25:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C710002j9.LIZ():boolean");
    }

    public static boolean LIZIZ(Context context) {
        if (!LIZ()) {
            return false;
        }
        return TextUtils.equals(LIZ, context.getPackageName());
    }
}
