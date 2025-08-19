package X;

import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ArC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279830ArC {
    @JvmStatic
    public static boolean LIZ(String inputSource, List list) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(inputSource, "inputSource");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C279820ArB c279820ArB = (C279820ArB) it.next();
            c279820ArB.getClass();
            int i = C279840ArD.LIZ[c279820ArB.LIZIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    zAreEqual = Pattern.matches(c279820ArB.LIZ, inputSource);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                zAreEqual = Intrinsics.areEqual(c279820ArB.LIZ, inputSource);
            }
            if (zAreEqual) {
                return true;
            }
        }
        return false;
    }
}
