package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214120hah {
    public final HashMap<String, SearchAwemeFeedList> LIZ = new HashMap<>();
    public final HashMap<String, Integer> LIZIZ = new HashMap<>();

    public final void LIZ(String key, SearchAwemeFeedList item) {
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(item, "item");
        List<Aweme> awemeList2 = item.getAwemeList();
        if (awemeList2 != null && awemeList2.size() > 0) {
            if (this.LIZ.containsKey(key)) {
                SearchAwemeFeedList searchAwemeFeedList = this.LIZ.get(key);
                if (searchAwemeFeedList != null && (awemeList = searchAwemeFeedList.getAwemeList()) != null) {
                    awemeList.addAll(awemeList2);
                }
            } else {
                this.LIZ.put(key, item);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("map data: ");
            sb.append(this.LIZ);
            StringBuilderCache.release(sb);
        }
    }
}
