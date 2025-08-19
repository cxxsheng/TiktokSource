package X;

import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView;
import com.ss.android.ugc.aweme.bigcard.FeedSwipeGuideView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.10ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class RunnableC19364710ig implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbsFeedCardPagerView a;
    public final /* synthetic */ FeedSwipeGuideView b;

    public RunnableC19364710ig(AbsFeedCardPagerView absFeedCardPagerView, FeedSwipeGuideView feedSwipeGuideView) {
        this.a = absFeedCardPagerView;
        this.b = feedSwipeGuideView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int bottomTabHeight = this.a.getBottomTabHeight();
        int bottomSpaceHeight = this.a.getBottomSpaceHeight();
        double customSwipeGuideLayoutBottomMargin = this.a.getCustomSwipeGuideLayoutBottomMargin();
        if (customSwipeGuideLayoutBottomMargin <= 0.0d) {
            if (this.a.g.LIZIZ) {
                customSwipeGuideLayoutBottomMargin = 6.0d;
            } else {
                customSwipeGuideLayoutBottomMargin = 20.0d;
            }
        }
        int iDp2px = UnitUtils.dp2px(customSwipeGuideLayoutBottomMargin);
        if (bottomSpaceHeight == 0) {
            iDp2px += bottomTabHeight;
        }
        AbsFeedCardPagerView absFeedCardPagerView = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result=");
        sb.append(iDp2px);
        sb.append(", bottomTabHeight=");
        sb.append(bottomTabHeight);
        sb.append(", bottomSpaceHeight=");
        sb.append(bottomSpaceHeight);
        absFeedCardPagerView.LJFF(StringBuilderCache.release(sb));
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = iDp2px;
        }
        this.b.requestLayout();
    }
}
