package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.modules.relatedList.ez.RelatedVideoListLRUMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20224013xz {
    public final RelatedVideoListLRUMap<String, FeedItemList> LIZ = new RelatedVideoListLRUMap<>(8);

    public final boolean LIZ(String key) {
        FeedItemList feedItemList;
        List<Aweme> items;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.LIZ.containsKey(key) || (feedItemList = this.LIZ.get(key)) == null || (items = feedItemList.getItems()) == null || items.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(FeedItemList item, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(item, "item");
        List<Aweme> items = item.getItems();
        if (items != null && items.size() > 0) {
            this.LIZ.put(key, item);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("put, key: ");
            sb.append(key);
            sb.append(", item: ");
            sb.append(item);
            sb.append(", map data size: ");
            sb.append(this.LIZ.size());
            StringBuilderCache.release(sb);
        }
    }
}
