package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0lxF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381860lxF {
    public static final C1381850lxE LIZ(C1381850lxE c1381850lxE, C1381850lxE other) {
        Intrinsics.checkNotNullParameter(c1381850lxE, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        String strLJII = c1381850lxE.LJII();
        String strLIZIZ = "";
        if (strLJII == null) {
            strLJII = "";
        }
        if (StringsKt__StringsKt.isBlank(strLJII)) {
            strLJII = other.LJII();
        }
        String strLJI = c1381850lxE.LJI();
        if (strLJI == null) {
            strLJI = "";
        }
        if (StringsKt__StringsKt.isBlank(strLJI)) {
            strLJI = other.LJI();
        }
        String strLJFF = c1381850lxE.LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        if (StringsKt__StringsKt.isBlank(strLJFF)) {
            strLJFF = other.LJFF();
        }
        String strLIZJ = c1381850lxE.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        if (StringsKt__StringsKt.isBlank(strLIZJ)) {
            strLIZJ = other.LIZJ();
        }
        String strLJ = c1381850lxE.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        if (StringsKt__StringsKt.isBlank(strLJ)) {
            strLJ = other.LJ();
        }
        String strLIZLLL = c1381850lxE.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        if (StringsKt__StringsKt.isBlank(strLIZLLL)) {
            strLIZLLL = other.LIZLLL();
        }
        String strLIZ = c1381850lxE.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        if (StringsKt__StringsKt.isBlank(strLIZ)) {
            strLIZ = other.LIZ();
        }
        String strLIZIZ2 = c1381850lxE.LIZIZ();
        if (strLIZIZ2 != null) {
            strLIZIZ = strLIZIZ2;
        }
        if (StringsKt__StringsKt.isBlank(strLIZIZ)) {
            strLIZIZ = other.LIZIZ();
        }
        return new C1381850lxE(strLJII, strLJI, strLJFF, strLIZJ, strLJ, strLIZLLL, strLIZ, strLIZIZ);
    }
}
