package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GCp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332681GCp {
    public static final boolean LIZ(C1GDO c1gdo) {
        Intrinsics.checkNotNullParameter(c1gdo, "<this>");
        Number numberLIZ = c1gdo.LIZJ.LIZ();
        String strLJ = c1gdo.LIZJ.LJ();
        String str = c1gdo.LIZIZ;
        if (numberLIZ == null || TextUtils.isEmpty(strLJ) || TextUtils.isEmpty(str) || numberLIZ.longValue() <= System.currentTimeMillis()) {
            return false;
        }
        return true;
    }
}
