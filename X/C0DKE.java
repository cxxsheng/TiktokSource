package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DKE, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DKE {
    public static final boolean LIZ(C341470DKc c341470DKc) {
        Intrinsics.checkNotNullParameter(c341470DKc, "<this>");
        Long lLIZ = c341470DKc.LIZ();
        if (lLIZ == null) {
            return false;
        }
        long jLongValue = lLIZ.longValue() - (System.currentTimeMillis() / 1000);
        if (jLongValue > 86400 || jLongValue <= 0) {
            return false;
        }
        return true;
    }
}
