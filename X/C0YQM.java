package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YQM, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YQM {
    @JvmStatic
    public static boolean LIZ(SearchMixFeed searchMixFeed) {
        Aweme aweme;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ;
        if (searchMixFeed == null || (aweme = searchMixFeed.getAweme()) == null || !aweme.isAd() || (((aweme2 = searchMixFeed.getAweme()) != null && aweme2.isLive()) || searchMixFeed.getFeedType() == 65514)) {
            return false;
        }
        Aweme aweme3 = searchMixFeed.getAweme();
        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && awemeRawAdLIZIZ.getAdStyleType() == 23) {
            return false;
        }
        return true;
    }
}
