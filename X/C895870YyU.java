package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.SearchLiveList;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895870YyU {
    @JvmStatic
    public static String LIZ(SearchLiveList searchLiveList) {
        int size;
        if (searchLiveList == null) {
            return "null";
        }
        List<SearchLiveStruct> listLJJLL = searchLiveList.LJJLL();
        if (listLJJLL != null) {
            size = listLJJLL.size();
        } else {
            size = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("size");
        sb.append(size);
        sb.append("hasMore:");
        sb.append(searchLiveList.hasMore());
        return StringBuilderCache.release(sb);
    }
}
