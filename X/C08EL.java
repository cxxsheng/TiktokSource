package X;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.08EL, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08EL {
    public static final HashMap<String, HashMap<String, Boolean>> LIZ = new HashMap<>();

    public static void LIZ(FeedItemList feedItemList, String str) {
        if (feedItemList == null || str == null) {
            return;
        }
        HashMap<String, HashMap<String, Boolean>> map = LIZ;
        if (map.get(str) == null) {
            HashMap<String, Boolean> map2 = new HashMap<>();
            List<Aweme> items = feedItemList.getItems();
            if (items != null) {
                for (Aweme aweme : items) {
                    aweme.extraInfo = feedItemList.extraInfo;
                    AwemeService.LJIJI().LLIIIZ(aweme);
                    String aid = aweme.getAid();
                    if (aid != null) {
                        map2.put(aid, Boolean.FALSE);
                    }
                }
            }
            map.put(str, map2);
        }
    }
}
