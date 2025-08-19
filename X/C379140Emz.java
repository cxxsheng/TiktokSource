package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Emz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379140Emz {
    public static Pair LIZ(String str) {
        if (str == null || !(!StringsKt__StringsKt.isBlank(str))) {
            str = "not_login";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("relation_user_center_v2_");
        sb.append(str);
        return TuplesKt.to(str, StringBuilderCache.release(sb));
    }
}
