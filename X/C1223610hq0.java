package X;

import android.R;
import android.app.Activity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendant;

/* renamed from: X.0hq0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223610hq0 {
    public static FeedAdRewardLynxPendant LIZ(Activity activity, int i, int i2, int i3) {
        if (activity == null) {
            return null;
        }
        FeedAdRewardLynxPendant feedAdRewardLynxPendant = (FeedAdRewardLynxPendant) activity.findViewById(i);
        if (feedAdRewardLynxPendant != null) {
            return feedAdRewardLynxPendant;
        }
        FeedAdRewardLynxPendant feedAdRewardLynxPendant2 = new FeedAdRewardLynxPendant(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i3);
        layoutParams.leftMargin = FeedAdRewardLynxPendant.l;
        layoutParams.topMargin = FeedAdRewardLynxPendant.f11974m;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(feedAdRewardLynxPendant2, layoutParams);
        feedAdRewardLynxPendant2.setVisibility(8);
        feedAdRewardLynxPendant2.setId(i);
        SceneContextHookUtil.setViewInvokePoint(feedAdRewardLynxPendant2, "com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendant$Companion.obtain()");
        ((ViewGroup) activity.findViewById(R.id.content)).addView(feedAdRewardLynxPendant2);
        return feedAdRewardLynxPendant2;
    }
}
