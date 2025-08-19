package X;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JgP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502460JgP {
    public static Integer LIZ(Boolean bool) {
        if (bool == null) {
            return null;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return 1;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }
}
