package X;

import android.content.Context;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0H7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439990H7a {
    public static String LIZ;

    public static boolean LIZIZ(Context context) {
        String strLIZ = LIZ(context);
        if (strLIZ == null || strLIZ.contains(Constants.COLON_SEPARATOR) || !strLIZ.equals(context.getPackageName())) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Context context) {
        String strLIZ = LIZ(context);
        if (strLIZ != null && strLIZ.toLowerCase().contains("miniapp")) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(Context context) {
        String strLIZ = LIZ(context);
        if (strLIZ != null && strLIZ.contains("sandboxed_process")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C439990H7a.LIZ(android.content.Context):java.lang.String");
    }
}
