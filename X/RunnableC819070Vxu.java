package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedMLVideoMidAdsCardPresenter;
import com.ss.android.ugc.aweme.pad_api.business.homepage.grid.PadHomepageGridStyle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Vxu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC819070Vxu implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FeedMLVideoMidAdsCardPresenter a;

    public RunnableC819070Vxu(FeedMLVideoMidAdsCardPresenter feedMLVideoMidAdsCardPresenter) {
        this.a = feedMLVideoMidAdsCardPresenter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC202502145h interfaceC202502145h;
        C817380VvB c817380VvBLIZIZ = C10G3.LIZIZ.LIZIZ(PadHomepageGridStyle.MESSAGE_TRANSFER_BUTTON, 1, false, null, null);
        ViewGroup.LayoutParams layoutParams = this.a.getView().getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i = marginLayoutParams.width;
            int i2 = c817380VvBLIZIZ.LIZIZ;
            if (i != i2) {
                int iLJIIIZ = (int) (C1539540q3Z.LJIIIZ(i2) + 0.5f);
                marginLayoutParams.width = i2;
                this.a.f = Integer.valueOf(iLJIIIZ);
                this.a.getView().requestLayout();
                FeedMLVideoMidAdsCardPresenter feedMLVideoMidAdsCardPresenter = this.a;
                if (feedMLVideoMidAdsCardPresenter.h && (interfaceC202502145h = feedMLVideoMidAdsCardPresenter.g) != null) {
                    interfaceC202502145h.LIZ(iLJIIIZ);
                }
            }
        }
    }
}
