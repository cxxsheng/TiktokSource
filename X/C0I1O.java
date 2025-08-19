package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I1O, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I1O {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        Keva repo = Keva.getRepo("push_dislike_bar_data_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static void LIZIZ(String str) {
        if (str == null) {
            return;
        }
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_show_time_");
        sb.append(str);
        kevaLIZ.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
    }
}
