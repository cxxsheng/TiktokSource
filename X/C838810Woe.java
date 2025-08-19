package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Woe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838810Woe {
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

    public static boolean LIZIZ(long j, String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("outer_dot_has_shown_");
        sb.append(businessId);
        if (j <= keva.getLong(StringBuilderCache.release(sb), 0L)) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(long j, String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sub_title_has_shown_");
        sb.append(businessId);
        if (j <= keva.getLong(StringBuilderCache.release(sb), 0L)) {
            return true;
        }
        return false;
    }
}
