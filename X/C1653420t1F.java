package X;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.play.FeedPlayTimePresenter_ViewBinding;

/* renamed from: X.0t1F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653420t1F extends AbstractC1656950t6w {
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f3544m;
    public FrameLayout n;

    @Override // X.AbstractC1656950t6w
    public final long Z() {
        return 1027L;
    }

    @Override // X.AbstractC1656950t6w
    public final boolean b0() {
        return true;
    }

    @Override // X.AbstractC1656950t6w, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC1656950t6w
    public final void d0() {
        new FeedPlayTimePresenter_ViewBinding(this, this.view);
        super.d0();
    }

    public C1653420t1F(Fragment fragment) {
        super(fragment);
    }

    @Override // X.AbstractC1656950t6w
    public final void k0(FeedPlayCompletedParam feedPlayCompletedParam, VideoItemParams videoItemParams) {
        C1289590jYQ.LIZIZ();
    }

    @Override // X.AbstractC1656950t6w
    public final void v0(VideoItemParams videoItemParams, FeedPlayReadyParam feedPlayReadyParam) {
        C1670170tSG.LJIL(videoItemParams.getAweme(), videoItemParams.getEventType());
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0t1G] */
    @Override // X.AbstractC1656950t6w
    public final void u0(VideoItemParams videoItemParams, FeedFirstFrameParam feedFirstFrameParam) {
        super.u0(videoItemParams, feedFirstFrameParam);
        this.g.G3.setValue(Long.valueOf(System.currentTimeMillis()));
        this.l.getHeight();
        this.f3544m.getHeight();
        videoItemParams.mVideoUIConfig = new Object() { // from class: X.0t1G
        };
        videoItemParams.infoAreaHeight = UIUtils.px2dip(this.qContext.context(), this.f3544m.getMeasuredHeight() + this.n.getMeasuredHeight());
    }
}
