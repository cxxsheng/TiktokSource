package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0jfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293830jfG {
    public static List LIZ(List list) {
        Aweme aweme;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseFlowFeed baseFlowFeed = (BaseFlowFeed) it.next();
            if (baseFlowFeed != null && baseFlowFeed.getFeedType() == 65280 && (aweme = baseFlowFeed.getAweme()) != null && (!aweme.isForwardAweme() || aweme.getForwardItem() != null)) {
                arrayList.add(aweme);
            }
        }
        return arrayList;
    }
}
