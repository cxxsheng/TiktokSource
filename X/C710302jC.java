package X;

import android.text.TextUtils;
import com.im.platform.PlatformAbility;
import kotlin.jvm.JvmStatic;

/* renamed from: X.02jC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C710302jC {
    public static String LIZ;
    public static int LIZIZ = -1;

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZIZ == -1) {
            LIZIZ = TextUtils.equals(PlatformAbility.LIZIZ.getApplication().getApplicationContext().getPackageName(), LIZ()) ? 1 : 0;
        }
        if (LIZIZ == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0127 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0118 A[EXC_TOP_SPLITTER, PHI: r7
      0x0118: PHI (r7v4 java.io.BufferedReader) = (r7v3 java.io.BufferedReader), (r7v5 java.io.BufferedReader) binds: [B:60:0x0116, B:48:0x00f9] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ() {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C710302jC.LIZ():java.lang.String");
    }
}
