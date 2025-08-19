package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedLVideoMidAdsBtnPresenter;
import com.ss.android.ugc.aweme.pad_api.business.homepage.grid.PadHomepageGridStyle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Vv2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC817290Vv2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FeedLVideoMidAdsBtnPresenter a;

    public RunnableC817290Vv2(FeedLVideoMidAdsBtnPresenter feedLVideoMidAdsBtnPresenter) {
        this.a = feedLVideoMidAdsBtnPresenter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C817380VvB c817380VvBLIZIZ = C10G3.LIZIZ.LIZIZ(PadHomepageGridStyle.MESSAGE_TRANSFER_BUTTON, 1, false, null, null);
        ViewGroup.LayoutParams layoutParams = this.a.getView().getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i = marginLayoutParams.width;
            int i2 = c817380VvBLIZIZ.LIZIZ;
            if (i != i2) {
                marginLayoutParams.width = i2;
                this.a.getView().requestLayout();
            }
        }
    }
}
