package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829260WYf {
    public static final Keva LIZ = Keva.getRepo("sidebar_tips");

    public static boolean LIZ(long j, String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dot_tip_has_shown_");
        sb.append(businessId);
        if (j <= keva.getLong(StringBuilderCache.release(sb), 0L)) {
            return true;
        }
        return false;
    }
}
