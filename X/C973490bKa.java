package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973490bKa {
    public static String LIZ(String schema, String str) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Keva repo = Keva.getRepo("keva_repo_life_feeds_preload_record");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("card_data_cache_");
        sb.append(str);
        sb.append('_');
        int length = schema.length();
        int i = 0;
        if (length > 0) {
            int iCharAt = 0;
            do {
                iCharAt = (iCharAt * 31) + schema.charAt(i);
                i++;
            } while (i < length);
            i = iCharAt;
        }
        sb.append(i);
        String string = repo.getString(StringBuilderCache.release(sb), "{}");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
