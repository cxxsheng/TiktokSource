package X;

import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem;
import com.ss.android.ugc.aweme.search.abtest.experiment.DoubleColumnRSOptExperiment;
import java.util.List;

/* renamed from: X.0Ygn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884900Ygn {
    public static boolean LIZ(SearchMixFeed searchMixFeed) {
        List<RelatedSearchWordItem> relatedWordList;
        if (searchMixFeed != null && (relatedWordList = searchMixFeed.getRelatedWordList()) != null && relatedWordList.size() >= DoubleColumnRSOptExperiment.LIZ()) {
            return true;
        }
        EnsureManager.ensureNotReachHere("rs small card data invalid");
        return false;
    }
}
