package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19383410lh {
    public static C19383310lg LIZ(boolean z, int i, boolean z2, int i2) {
        String previousPage;
        boolean z3 = z2;
        int i3 = i;
        if ((i2 & 2) != 0) {
            i3 = 0;
        }
        if ((i2 & 4) != 0) {
            previousPage = "";
        } else {
            previousPage = null;
        }
        if ((i2 & 8) != 0) {
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        return new C19383310lg(z, i3, previousPage, z3, false);
    }
}
