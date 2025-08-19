package X;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735560v9j {
    @JvmStatic
    public static int LIZ(AbstractC1735650v9s abstractC1735650v9s) {
        if (abstractC1735650v9s != null && !Intrinsics.areEqual(abstractC1735650v9s, C1735700v9x.LIZ)) {
            if (Intrinsics.areEqual(abstractC1735650v9s, new AbstractC1735650v9s() { // from class: X.0v9w
            })) {
                return 1;
            }
            if (Intrinsics.areEqual(abstractC1735650v9s, C1735710v9y.LIZ)) {
                return 2;
            }
            if (abstractC1735650v9s instanceof C1735580v9l) {
                String str = ((C1735580v9l) abstractC1735650v9s).LIZ;
                if (Intrinsics.areEqual(str, "last_use")) {
                    return 3;
                }
                if (Intrinsics.areEqual(str, "warm_up")) {
                    return 4;
                }
                return -1;
            }
            if (abstractC1735650v9s instanceof C1735570v9k) {
                String str2 = ((C1735570v9k) abstractC1735650v9s).LIZ;
                if (Intrinsics.areEqual(str2, "memory")) {
                    return 5;
                }
                if (Intrinsics.areEqual(str2, "db")) {
                    return 6;
                }
                return -1;
            }
            if (!(abstractC1735650v9s instanceof C1735680v9v)) {
                throw new NoWhenBranchMatchedException();
            }
            return -1;
        }
        return 0;
    }
}
