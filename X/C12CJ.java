package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12CJ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12CJ {
    public static boolean LIZ(double d, double d2, String opt) {
        Intrinsics.checkNotNullParameter(opt, "opt");
        int iHashCode = opt.hashCode();
        if (iHashCode != 60) {
            if (iHashCode != 62) {
                if (iHashCode != 1921) {
                    if (iHashCode == 1983 && opt.equals(">=") && d >= d2) {
                        return true;
                    }
                    return false;
                }
                if (opt.equals("<=") && d <= d2) {
                    return true;
                }
                return false;
            }
            if (opt.equals(">") && d > d2) {
                return true;
            }
            return false;
        }
        if (opt.equals("<") && d < d2) {
            return true;
        }
        return false;
    }
}
