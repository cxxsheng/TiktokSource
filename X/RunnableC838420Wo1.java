package X;

import android.view.ViewGroup;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bigcard.FeedSwipeGuideView;
import com.ss.android.ugc.aweme.bigcard.mate.multiuser.MateMultiUserPagerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Wo1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC838420Wo1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MateMultiUserPagerView a;
    public final /* synthetic */ FeedSwipeGuideView b;

    public RunnableC838420Wo1(MateMultiUserPagerView mateMultiUserPagerView, FeedSwipeGuideView feedSwipeGuideView) {
        this.a = mateMultiUserPagerView;
        this.b = feedSwipeGuideView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        double d;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int bottomTabHeight = this.a.getBottomTabHeight();
        int bottomSpaceHeight = this.a.getBottomSpaceHeight();
        MateMultiUserPagerView mateMultiUserPagerView = this.a;
        if (UIUtils.getScreenWidth(mateMultiUserPagerView.a) * 17 > UIUtils.getScreenHeight(mateMultiUserPagerView.a) * 10) {
            d = 6.0d;
        } else {
            d = 20.0d;
        }
        int iDp2px = UnitUtils.dp2px(d);
        if (bottomSpaceHeight == 0) {
            iDp2px += bottomTabHeight;
        }
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = iDp2px;
        }
        this.b.requestLayout();
    }
}
