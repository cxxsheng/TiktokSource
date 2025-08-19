package X;

import com.ss.android.ugc.aweme.search.mob.SearchResultHideMobEvent;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0Ylq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888030Ylq {
    public static void LIZ(int i, Map map, Set set) {
        String string;
        SearchResultHideMobEvent searchResultHideMobEvent = new SearchResultHideMobEvent();
        searchResultHideMobEvent.LJJI(PushMessageHelper.ERROR_TYPE, String.valueOf(i));
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (!(value instanceof String) || (string = (String) value) == null) {
                    string = entry.getValue().toString();
                }
                searchResultHideMobEvent.LJJI(str, string);
            }
        }
        if (set != null) {
            searchResultHideMobEvent.LJJI("deleted_position_list", C1IUN.LIZJ.h().toJson(CollectionsKt___CollectionsKt.toList(set)));
        }
        searchResultHideMobEvent.post();
    }
}
