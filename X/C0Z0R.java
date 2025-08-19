package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0Z0R, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z0R {
    public static int LIZ(Map map) {
        Object obj;
        String string;
        Integer intOrNull;
        Map map2 = null;
        if (map != null && (obj = map.get("_client_request_rank")) != null && (string = obj.toString()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) != null) {
            return intOrNull.intValue();
        }
        Lazy lazy = SearchTool.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("token is null: ");
        if (map != null) {
            map2 = MapsKt__MapsKt.toMap(map);
        }
        sb.append(map2);
        SearchTool.LIZJ(StringBuilderCache.release(sb));
        return -1;
    }
}
