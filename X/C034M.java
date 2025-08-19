package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.034M, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C034M {
    @JvmStatic
    public static List LIZ(List list) {
        Aweme aweme;
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseFlowFeed baseFlowFeed = (BaseFlowFeed) it.next();
            if (baseFlowFeed != null && (aweme = baseFlowFeed.getAweme()) != null) {
                arrayList.add(aweme);
            }
        }
        return arrayList;
    }
}
