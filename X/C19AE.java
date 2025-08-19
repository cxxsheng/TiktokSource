package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfo;
import com.ss.android.ugc.aweme.rewarded_ad.feed.nonad.FeedRewardVideoPendantManager;
import com.ss.android.ugc.aweme.rewarded_ad.model.FeedAdRewardState;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.19AE, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19AE {
    public static final Map<String, FeedAdRewardState> LIZ = new LinkedHashMap();

    public static boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        InspireInfo inspireInfo;
        FragmentActivity fragmentActivity;
        C19AO c19aoLIZ;
        FeedRewardVideoPendantManager feedRewardVideoPendantManager;
        if (!AccountProxyService.userService().isLogin() || aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (inspireInfo = awemeRawAdLIZIZ.getInspireInfo()) == null || !inspireInfo.isValid()) {
            return false;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) currentActivity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity != null && (c19aoLIZ = C1234550i7e.LIZ(fragmentActivity)) != null && (feedRewardVideoPendantManager = c19aoLIZ.e) != null && feedRewardVideoPendantManager.LJII) {
            return false;
        }
        Map<String, FeedAdRewardState> map = LIZ;
        if (map.containsKey(inspireInfo.getLogId())) {
            if (((LinkedHashMap) map).get(inspireInfo.getLogId()) != FeedAdRewardState.UNSENT) {
                return false;
            }
        }
        return true;
    }
}
