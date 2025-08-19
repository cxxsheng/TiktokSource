package X;

import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomProgressPresenter;
import com.ss.android.ugc.aweme.feed.widget.LineProgressBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0tRU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class RunnableC1669690tRU implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FeedBottomProgressPresenter a;

    public RunnableC1669690tRU(FeedBottomProgressPresenter feedBottomProgressPresenter) {
        this.a = feedBottomProgressPresenter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.v) {
            C1652980t0X c1652980t0X = C1653930t24.LIZ;
            if (c1652980t0X.LIZLLL() && c1652980t0X.LIZJ() && C1653940t25.LIZJ()) {
                return;
            }
        }
        FeedBottomProgressPresenter feedBottomProgressPresenter = this.a;
        feedBottomProgressPresenter.f10025t = true;
        LineProgressBar lineProgressBar = feedBottomProgressPresenter.r;
        if (lineProgressBar != null) {
            if (!feedBottomProgressPresenter.s) {
                TimonTransmit.android_view_View_removeCallbacks(lineProgressBar, feedBottomProgressPresenter.x);
                TimonTransmit.android_view_View_postDelayed(lineProgressBar, feedBottomProgressPresenter.x, feedBottomProgressPresenter.u);
            } else {
                lineProgressBar.startAnimation();
            }
        }
    }
}
