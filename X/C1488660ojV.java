package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ojV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1488660ojV {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ() {
        Keva repo = Keva.getRepo("poi_repo");
        if (repo == null) {
            return false;
        }
        return repo.getBoolean("has_show_digg_tip", false);
    }

    public static boolean LIZ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (Keva.getRepo("poi_repo") == null) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("poi_comment_card_show_personal");
        sb.append(aid);
        return !r2.contains(StringBuilderCache.release(sb));
    }
}
