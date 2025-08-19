package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15jD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20642015jD {
    public static final Keva LIZ;
    public static int LIZIZ;
    public static int LIZJ;

    static {
        Keva repo = Keva.getRepo("csr_color_effect_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
        LIZIZ = repo.getInt("csr_eye_protection_mode", -1);
        LIZJ = repo.getInt("csr_color_correction_mode", -1);
    }
}
