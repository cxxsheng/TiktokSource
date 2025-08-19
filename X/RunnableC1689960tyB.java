package X;

import com.bytedance.commerce.base.res.ResUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.payment.qpresenter.lVideoAds.FeedLVideoAdsPaymentTagPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0tyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1689960tyB implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FeedLVideoAdsPaymentTagPresenter a;

    public RunnableC1689960tyB(FeedLVideoAdsPaymentTagPresenter feedLVideoAdsPaymentTagPresenter) {
        this.a = feedLVideoAdsPaymentTagPresenter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJJJZ(ResUtilKt.getString(R.string.__res_0x7f111b81));
    }
}
