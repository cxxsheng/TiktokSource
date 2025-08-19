package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233330i5g {
    public static final C1233330i5g LIZ = new C1233330i5g();
    public static final Keva LIZIZ;

    static {
        Keva repo = Keva.getRepo("download_notice");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
    }

    public final synchronized void LIZ() {
        LIZIZ.storeLong("download_completed", System.currentTimeMillis());
    }
}
