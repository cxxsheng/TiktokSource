package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690830QwY {
    public static final C690830QwY LIZ = new C690830QwY();
    public static final Keva LIZIZ;

    public static boolean LIZ() {
        return LIZIZ.getBoolean("main_switch_new", true);
    }

    static {
        Keva repo = Keva.getRepo("cx_beauty_keva_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
    }
}
