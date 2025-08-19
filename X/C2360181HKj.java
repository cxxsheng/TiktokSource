package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HKj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2360181HKj {
    public static final Keva LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;

    public static boolean LIZ() {
        return LIZ.getBoolean(LIZLLL, false);
    }

    static {
        Keva repo = Keva.getRepo("qr_code_scan_data");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
        LIZIZ = "qr_code_has_scanned";
        LIZJ = "pattern_has_scanned";
        LIZLLL = "scan_from_album";
        LJ = "previous_page";
    }

    public static void LIZJ(boolean z) {
        LIZ.storeBoolean(LIZIZ, z);
    }

    public static void LIZLLL(boolean z) {
        LIZ.storeBoolean(LIZLLL, z);
    }

    public static void LIZIZ(String previousPage) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        LIZ.storeString(LJ, previousPage);
    }
}
