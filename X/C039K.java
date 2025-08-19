package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039K, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C039K {
    public static final C039K LIZ = new C039K();
    public static final Keva LIZIZ;

    static {
        Keva repo = Keva.getRepo("privacy_monitor");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
    }
}
