package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.panel.FeedFragmentPanelServiceImpl;
import com.ss.android.ugc.aweme.feed.service.RecommendFeedComponentServiceImpl;
import com.ss.android.ugc.aweme.specact.pendant.IRecommendFeedComponentService;
import com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;

/* renamed from: X.0fgw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141110fgw {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(int i, int i2, int i3, View view) {
        boolean z;
        FeedFragmentPanelServiceImpl feedFragmentPanelServiceImplLIZ;
        C1FQA lastFissionFeedPendantManager;
        FeedFragmentPanelServiceImpl feedFragmentPanelServiceImplLIZ2;
        C1FQA lastFissionFeedPendantManager2;
        C1FPK c1fpkLIZLLL;
        Rect coinPendantPosition;
        if (view == null) {
            return i2;
        }
        Rect rect = new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2);
        ICoinGlobalManager iCoinGlobalManagerLIZ = CoinGlobalManager.LIZ();
        if (iCoinGlobalManagerLIZ != null && iCoinGlobalManagerLIZ.isCoinVisible()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ICoinGlobalManager iCoinGlobalManagerLIZ2 = CoinGlobalManager.LIZ();
            if (iCoinGlobalManagerLIZ2 != null && (coinPendantPosition = iCoinGlobalManagerLIZ2.getCoinPendantPosition()) != null) {
                if (Rect.intersects(rect, coinPendantPosition) && (i2 = coinPendantPosition.bottom + 1) >= i3 && (i2 = (coinPendantPosition.top - 2) - view.getHeight()) >= i3) {
                    i2 = i3;
                }
                return i2;
            }
            return i2;
        }
        IRecommendFeedComponentService iRecommendFeedComponentServiceLIZIZ = RecommendFeedComponentServiceImpl.LIZIZ();
        if (iRecommendFeedComponentServiceLIZIZ != null && (feedFragmentPanelServiceImplLIZ = iRecommendFeedComponentServiceLIZIZ.LIZ()) != null && (lastFissionFeedPendantManager = feedFragmentPanelServiceImplLIZ.getLastFissionFeedPendantManager()) != null && lastFissionFeedPendantManager.LIZJ()) {
            IRecommendFeedComponentService iRecommendFeedComponentServiceLIZIZ2 = RecommendFeedComponentServiceImpl.LIZIZ();
            if (iRecommendFeedComponentServiceLIZIZ2 != null && (feedFragmentPanelServiceImplLIZ2 = iRecommendFeedComponentServiceLIZIZ2.LIZ()) != null && (lastFissionFeedPendantManager2 = feedFragmentPanelServiceImplLIZ2.getLastFissionFeedPendantManager()) != null && (c1fpkLIZLLL = lastFissionFeedPendantManager2.LIZLLL()) != null) {
                Rect rect2 = new Rect();
                c1fpkLIZLLL.getGlobalVisibleRect(rect2);
                if (Rect.intersects(rect, rect2)) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1fpkLIZLLL, iArr);
                    i2 = iArr[1] + c1fpkLIZLLL.getHeight() + 1;
                    if (i2 >= i3 && (i2 = (rect2.top - 2) - view.getHeight()) >= i3) {
                        i2 = i3;
                    }
                }
                return i2;
            }
            return i2;
        }
        return i2;
    }
}
