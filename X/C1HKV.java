package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HKV, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HKV {
    public static final Keva LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;

    @JvmStatic
    public static final String LIZ() {
        String string = LIZ.getString(LIZLLL, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmStatic
    public static final long LIZIZ() {
        return LIZ.getLong(LJ, System.currentTimeMillis());
    }

    @JvmStatic
    public static final void LJ() {
        LIZ.storeLong(LJ, System.currentTimeMillis());
    }

    @JvmStatic
    public static final int LIZJ() {
        return (int) (System.currentTimeMillis() - LIZ.getLong(LIZJ, System.currentTimeMillis()));
    }

    static {
        Keva repo = Keva.getRepo("qr_code_scan_mob_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
        LIZIZ = "scan_first_frame_start_time";
        LIZJ = "scan_start_time";
        LIZLLL = "scan_enter_from";
        LJ = "scan_enter_time";
        LJFF = "qr_code_has_identified";
    }

    @JvmStatic
    public static final void LIZLLL(boolean z) {
        LIZ.storeBoolean(LJFF, z);
    }
}
