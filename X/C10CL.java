package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10CL, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10CL {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(C10CJ c10cj, C10CJ c10cj2) {
        String str;
        List<C10CJ> list = C10CH.LIZ;
        if (Intrinsics.areEqual(c10cj, C10CJ.LIZIZ)) {
            return "homepage_pad_cinema";
        }
        if ((C10CH.LIZJ(c10cj2) || Intrinsics.areEqual(c10cj, C10CJ.LJIILJJIL)) && C10CH.LIZLLL(c10cj)) {
            return "homepage_pad_cinema_tab";
        }
        if (Intrinsics.areEqual(c10cj, C10CJ.LJIIJ)) {
            return "homepage_pad_kids";
        }
        if (c10cj2 != null) {
            str = c10cj2.LIZ;
        } else {
            str = null;
        }
        if (C10CH.LIZ(str) && C10CH.LIZLLL(c10cj)) {
            return "homepage_pad_kids_tab";
        }
        return "pad_mob_not_defined";
    }
}
