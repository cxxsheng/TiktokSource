package X;

import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0lC2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1352590lC2 {
    public static final Keva LIZ = Keva.getRepo("self_follower_list_more_items_repo");

    public static String LIZ(String str) {
        if (StringUtilKt.isNotNullOrEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("user_not_show_");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return null;
    }
}
