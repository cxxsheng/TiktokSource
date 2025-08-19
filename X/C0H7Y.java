package X;

import android.content.Context;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0H7Y, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7Y {
    public static String LIZ;
    public static Boolean LIZIZ;

    public static boolean LIZIZ(Context context) {
        Boolean bool = LIZIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        String strLIZ = LIZ(context);
        boolean z = false;
        if (strLIZ != null) {
            if (strLIZ.contains(Constants.COLON_SEPARATOR)) {
                return false;
            }
            if (strLIZ.equals(context.getPackageName())) {
                z = true;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        LIZIZ = boolValueOf;
        return boolValueOf.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H7Y.LIZ(android.content.Context):java.lang.String");
    }
}
