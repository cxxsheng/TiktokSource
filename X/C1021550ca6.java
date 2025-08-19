package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ca6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021550ca6 {
    public static final boolean LIZ(C1021060cZJ c1021060cZJ) {
        Integer numLJIIZILJ;
        Intrinsics.checkNotNullParameter(c1021060cZJ, "<this>");
        C1021350cZm c1021350cZm = c1021060cZJ.LJFF;
        if (c1021350cZm != null) {
            numLJIIZILJ = c1021350cZm.LJIIZILJ();
        } else {
            numLJIIZILJ = null;
        }
        return C1021620caD.LIZ(numLJIIZILJ);
    }

    public static final boolean LIZIZ(C1021060cZJ c1021060cZJ) {
        Integer numLJIIZILJ;
        Intrinsics.checkNotNullParameter(c1021060cZJ, "<this>");
        C1021350cZm c1021350cZm = c1021060cZJ.LJFF;
        if (c1021350cZm != null && (numLJIIZILJ = c1021350cZm.LJIIZILJ()) != null) {
            numLJIIZILJ.intValue();
            return C1021630caE.LIZ.contains(numLJIIZILJ.intValue());
        }
        return false;
    }
}
