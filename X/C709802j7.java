package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* renamed from: X.02j7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C709802j7 {
    public static String LIZ = null;
    public static int LIZIZ = -1;

    public static boolean LIZIZ() {
        if (LIZIZ == -1) {
            LIZIZ = TextUtils.equals(AppContextManager.INSTANCE.getApplicationContext().getPackageName(), LIZ()) ? 1 : 0;
        }
        if (LIZIZ == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0075 A[PHI: r2
      0x0075: PHI (r2v4 java.io.BufferedReader) = (r2v21 java.io.BufferedReader), (r2v22 java.io.BufferedReader), (r2v23 java.io.BufferedReader) binds: [B:23:0x006d, B:18:0x0063, B:20:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d8 A[EXC_TOP_SPLITTER, PHI: r2
      0x00d8: PHI (r2v9 java.io.BufferedReader) = (r2v19 java.io.BufferedReader), (r2v20 java.io.BufferedReader) binds: [B:44:0x00d6, B:32:0x00b9] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C709802j7.LIZ():java.lang.String");
    }

    public static boolean LIZJ(Context context) {
        if (!LIZIZ()) {
            return false;
        }
        return C709902j8.LIZ(LIZ, context.getPackageName());
    }
}
