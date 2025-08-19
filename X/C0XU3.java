package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XU3, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XU3 {
    public static String LIZ(String businessId, String badgeType) {
        String str;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("left_sidebar_");
        sb.append(businessId);
        if (Intrinsics.areEqual(badgeType, "RedDot")) {
            str = "_dot";
        } else if (Intrinsics.areEqual(badgeType, "NumberDot")) {
            str = "_number_dot";
        } else {
            str = "_text_dot";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
