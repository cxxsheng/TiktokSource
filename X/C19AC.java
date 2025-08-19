package X;

import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfo;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardComponent;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19AC, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19AC {
    @JvmStatic
    public static void LIZ(Activity activity, Bundle bundle) {
        Long creativeId;
        InspireInfo inspireInfoLJJLIIIJL;
        RewardedAdTimer rewardedAdTimer;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Iterator it = ((ArrayList) FeedAdRewardComponent.I).iterator();
        while (it.hasNext()) {
            FeedAdRewardComponent feedAdRewardComponent = (FeedAdRewardComponent) ((Reference) it.next()).get();
            if (feedAdRewardComponent != null && feedAdRewardComponent.A) {
                long j = bundle.getLong("ad_id", 0L);
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(feedAdRewardComponent.LJJLIIIJJIZ());
                if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null && j == creativeId.longValue() && ((inspireInfoLJJLIIIJL = feedAdRewardComponent.LJJLIIIJL()) == null || !inspireInfoLJJLIIIJL.isNativePendantStyle() || (rewardedAdTimer = feedAdRewardComponent.B) == null || !rewardedAdTimer.LIZIZ())) {
                    C19AG c19ag = feedAdRewardComponent.C;
                    if (c19ag != null) {
                        c19ag.LIZ(activity, new ALambdaS875S0100000_44(feedAdRewardComponent, 527), new ALambdaS875S0100000_44(feedAdRewardComponent, 528));
                        return;
                    }
                }
            }
        }
    }
}
