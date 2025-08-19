package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x44, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808930x44 {
    public static C1808920x43 LIZ(C1809010x4C response, String relationType) {
        int iLIZJ;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(relationType, "relationType");
        C1808920x43 c1808920x43 = new C1808920x43();
        C1809020x4D c1809020x4DLIZIZ = response.LIZIZ();
        if (c1809020x4DLIZIZ != null) {
            iLIZJ = c1809020x4DLIZIZ.LIZJ();
        } else {
            iLIZJ = 0;
        }
        c1808920x43.LIZIZ = iLIZJ;
        c1808920x43.LIZJ = response.LIZ();
        c1808920x43.LIZLLL = response.LIZIZ();
        c1808920x43.LIZ = relationType;
        c1808920x43.LJ = response.LIZLLL();
        return c1808920x43;
    }
}
