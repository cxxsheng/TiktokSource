package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedAlbumTypeDescPresenter;
import com.ss.android.ugc.aweme.pad_api.business.homepage.grid.PadHomepageGridStyle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0VrS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC815070VrS implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FeedAlbumTypeDescPresenter a;

    public RunnableC815070VrS(FeedAlbumTypeDescPresenter feedAlbumTypeDescPresenter) {
        this.a = feedAlbumTypeDescPresenter;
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
