package X;

import com.GlobalProxyLancet;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pinch.quick.presenter.FeedPinchPresenterV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0t5P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1656000t5P implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HandyViewPager a;
    public final /* synthetic */ FeedPinchPresenterV2 b;

    public RunnableC1656000t5P(HandyViewPager handyViewPager, FeedPinchPresenterV2 feedPinchPresenterV2) {
        this.a = handyViewPager;
        this.b = feedPinchPresenterV2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.getChildCount() > 0) {
            HandyViewPager handyViewPager = this.a;
            FeedPinchPresenterV2 feedPinchPresenterV2 = this.b;
            int childCount = handyViewPager.getChildCount();
            for (int i = 0; i < childCount; i++) {
                AssembleScaleView assembleScaleView = (AssembleScaleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(handyViewPager, i), R.id.lgv);
                if (assembleScaleView != null) {
                    feedPinchPresenterV2.Z(assembleScaleView);
                }
            }
        }
    }
}
