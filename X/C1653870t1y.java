package X;

import Y.AObjectS157S0300000_33;
import Y.AObserverS397S0200000_33;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;

/* renamed from: X.0t1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653870t1y extends AbstractC1656950t6w {
    public Aweme l;

    @Override // X.AbstractC1656950t6w
    public final long Z() {
        return 1032L;
    }

    @Override // X.AbstractC1656950t6w, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC1656950t6w
    public final void c0() {
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null) {
            return;
        }
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.b.observe(videoItemParams.feedItemFragment, new AObserverS397S0200000_33(this, videoItemParams, 13));
        }
    }

    public C1653870t1y(Fragment fragment) {
        super(fragment);
    }

    @Override // X.AbstractC1656950t6w
    public final void k0(FeedPlayCompletedParam feedPlayCompletedParam, VideoItemParams videoItemParams) {
        C978530bSi c978530bSi = C978530bSi.LIZ;
        AObjectS157S0300000_33 aObjectS157S0300000_33 = new AObjectS157S0300000_33(this, videoItemParams, feedPlayCompletedParam, 6);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aObjectS157S0300000_33);
    }

    @Override // X.AbstractC1656950t6w
    public final void r0(VideoItemParams videoItemParams, FeedPlayProgressParam feedPlayProgressParam) {
        C978530bSi c978530bSi = C978530bSi.LIZ;
        AObjectS157S0300000_33 aObjectS157S0300000_33 = new AObjectS157S0300000_33(this, videoItemParams, feedPlayProgressParam, 7);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aObjectS157S0300000_33);
    }
}
