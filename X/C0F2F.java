package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F2F, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F2F {
    public static final int LIZ(C0F2J c0f2j, int i, Object obj) {
        int iLIZIZ;
        if (obj != null && c0f2j.getItemCount() != 0 && ((i >= c0f2j.getItemCount() || !Intrinsics.areEqual(obj, c0f2j.getKey(i))) && (iLIZIZ = c0f2j.LIZIZ(obj)) != -1)) {
            return iLIZIZ;
        }
        return i;
    }
}
