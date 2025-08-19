package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aj6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950250aj6 {
    public static final int LIZ(String op) {
        Intrinsics.checkNotNullParameter(op, "op");
        int iHashCode = op.hashCode();
        if (iHashCode != 33) {
            if (iHashCode != 1216) {
                if (iHashCode != 3968) {
                    if (iHashCode != 40) {
                        if (iHashCode == 41 && op.equals(")")) {
                            return 0;
                        }
                        return -1;
                    }
                    if (op.equals("(")) {
                        return 0;
                    }
                    return -1;
                }
                if (op.equals("||")) {
                    return 1;
                }
                return -1;
            }
            if (op.equals("&&")) {
                return 2;
            }
            return -1;
        }
        if (op.equals("!")) {
            return 3;
        }
        return -1;
    }
}
