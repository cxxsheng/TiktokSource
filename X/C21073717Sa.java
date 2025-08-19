package X;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Sa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21073717Sa implements Comparator<C17SY> {
    public static final /* synthetic */ int a = 0;

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(C17SY c17sy, C17SY c17sy2) {
        return LIZ(c17sy, c17sy2);
    }

    public static int LIZ(C17SY a2, C17SY b) {
        Intrinsics.checkNotNullParameter(a2, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (C17ST.LIZ() != 0) {
            if (!Intrinsics.areEqual(a2.LIZLLL, b.LIZLLL)) {
                return a2.LIZLLL.compareTo(b.LIZLLL);
            }
            int i = a2.LJIJ;
            int i2 = b.LJIJ;
            if (i != i2) {
                return Intrinsics.compare(i, i2);
            }
            if (!Intrinsics.areEqual(a2.LJ, b.LJ)) {
                return a2.LJ.compareTo(b.LJ);
            }
            return Intrinsics.compare(a2.LJIIIZ, b.LJIIIZ);
        }
        if (!Intrinsics.areEqual(a2.LJ, b.LJ)) {
            return a2.LJ.compareTo(b.LJ);
        }
        return Intrinsics.compare(a2.LJIIIZ, b.LJIIIZ);
    }
}
