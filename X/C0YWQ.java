package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YWQ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YWQ {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        Keva repo = Keva.getRepo("search_entrance_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static void LIZIZ() {
        LIZ().storeBoolean("search_video_guide_show", false);
    }
}
