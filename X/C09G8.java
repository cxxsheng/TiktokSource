package X;

import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemInfo;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntRecommendFeedResp;
import java.util.List;

/* renamed from: X.09G8, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09G8 {
    public static final boolean LIZ(EntRecommendFeedResp entRecommendFeedResp) {
        List<EntFeedItemInfo> list;
        if (entRecommendFeedResp == null || entRecommendFeedResp.status_code != 0 || (list = entRecommendFeedResp.getList()) == null || list.isEmpty()) {
            return false;
        }
        return true;
    }
}
