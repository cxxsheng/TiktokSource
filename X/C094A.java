package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* renamed from: X.094A, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C094A {
    public static final void LIZ(FeedItemList feedItemList) {
        LogPbBean logPb = feedItemList.getLogPb();
        if (logPb != null) {
            C1972707hK.LIZ.LJII(logPb, logPb.getImprId());
            List<Aweme> items = feedItemList.getItems();
            if (items != null) {
                for (Aweme aweme : items) {
                    String imprId = logPb.getImprId();
                    if (imprId == null) {
                        imprId = "";
                    }
                    aweme.setRequestId(imprId);
                }
            }
        }
    }
}
