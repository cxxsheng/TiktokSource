package X;

import Y.AObjectS338S0200000_33;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;

/* renamed from: X.0t3Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1654860t3Z extends AbstractC1656950t6w {
    public C1655810t56 l;

    /* renamed from: m, reason: collision with root package name */
    public C1655810t56 f3548m;

    @Override // X.AbstractC1656950t6w
    public final long Z() {
        return 1554L;
    }

    @Override // X.AbstractC1656950t6w, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C1654860t3Z(Fragment fragment) {
        super(fragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1656950t6w, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        C1025120cfr c1025120cfr;
        super.onBindSafe(qModel);
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.getActivity() != null) {
            C1025120cfr c1025120cfr2 = videoItemParams.feedItemFragment;
            this.l = (C1655810t56) ViewModelProviders.of(c1025120cfr2, c1025120cfr2.getFactory()).get(C1655810t56.class);
            Fragment fragment = this.videoItemParams.fragment;
            if (fragment != null && fragment.getActivity() != null) {
                ActivityResultCaller activityResultCaller = this.videoItemParams.fragment;
                if ((activityResultCaller instanceof QViewModelOwner) && (((QViewModelOwner) activityResultCaller).getFactory() instanceof C1025410cgK)) {
                    Fragment fragment2 = this.videoItemParams.fragment;
                    this.f3548m = (C1655810t56) ViewModelProviders.of(fragment2, ((QViewModelOwner) fragment2).getFactory()).get(C1655810t56.class);
                }
            }
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void m0(FeedPlayCompletedParam feedPlayCompletedParam, VideoItemParams videoItemParams) {
        C1655810t56 c1655810t56 = this.f3548m;
        if (c1655810t56 != null) {
            c1655810t56.u.postValue(videoItemParams.getAweme());
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void q0(VideoItemParams videoItemParams, FeedPlayProgressParam feedPlayProgressParam) {
        if (videoItemParams.getAweme() != null) {
            this.l.p.postValue("video_progress");
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void k0(FeedPlayCompletedParam feedPlayCompletedParam, VideoItemParams videoItemParams) {
        if (feedPlayCompletedParam.LJIIIZ()) {
            return;
        }
        if (!AppMonitor.INSTANCE.isAppBackground() && feedPlayCompletedParam.LJI()) {
            return;
        }
        C978530bSi c978530bSi = C978530bSi.LIZ;
        AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(feedPlayCompletedParam, videoItemParams, 1);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aObjectS338S0200000_33);
        C1655810t56 c1655810t56 = this.l;
        if (c1655810t56 != null) {
            c1655810t56.v.postValue(feedPlayCompletedParam.getId());
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void u0(VideoItemParams videoItemParams, FeedFirstFrameParam feedFirstFrameParam) {
        super.u0(videoItemParams, feedFirstFrameParam);
        if (videoItemParams.getAweme() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRenderFirstFrame: aid = ");
            sb.append(videoItemParams.getAweme().getAid());
            CrashlyticsWrapper.log("FamiliarFeedDistinct: FeedPlayFamiliarPresenter ", StringBuilderCache.release(sb));
        }
        FamiliarTabService.INSTANCE.repetitionService().setAwemeRead(videoItemParams.getAweme(), videoItemParams.getEventType());
        if (C21621719cq.LJIL(videoItemParams.LJJJIL())) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            AObjectS338S0200000_33 aObjectS338S0200000_33 = new AObjectS338S0200000_33(feedFirstFrameParam, videoItemParams, 0);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aObjectS338S0200000_33);
        }
        Fragment fragment = videoItemParams.fragment;
        if (fragment != null && fragment.getActivity() != null) {
            IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
            Fragment fragment2 = videoItemParams.fragment;
            familiarStoryService.LJIIL(fragment2, fragment2, videoItemParams.getEventType()).sH0(videoItemParams.getAweme());
        }
        if (videoItemParams.getAweme() != null && videoItemParams.getAweme().isStory() && TextUtils.equals(videoItemParams.getEventType(), "personal_homepage")) {
            FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI().LIZJ();
        }
    }
}
