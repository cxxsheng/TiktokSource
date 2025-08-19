package X;

import Y.AObjectS141S0100000_1;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feedliveshare.api.model.ScreenChangedEvent;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.08Ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2127408Ez extends AbsLVFeedPresenter {
    public final AObjectS141S0100000_1 b = new AObjectS141S0100000_1(this, 57);

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        ViewGroup viewGroup;
        C1025120cfr c1025120cfr;
        super.onUnBind();
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr)).b.removeObserver(this.b);
        }
        View view = getView();
        if ((view instanceof FrameLayout) && (viewGroup = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).b.observe(getQContext().activity(), this.b);
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }

    public final void V(VideoItemParams videoItemParams) {
        View viewLJ;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ActivityResultCaller activityResultCaller = videoItemParams.fragment;
        if (activityResultCaller instanceof InterfaceC202564147r) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add microphone, aid = ");
            Aweme aweme = videoItemParams.getAweme();
            String aid = null;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            sb.append(aid);
            ALog.i("lv_feed_share_tag", StringBuilderCache.release(sb));
            C202543146w c202543146wRJ = ((InterfaceC202564147r) activityResultCaller).RJ();
            if (c202543146wRJ != null && (viewLJ = c202543146wRJ.LJ()) != null) {
                if (viewLJ.getParent() == null) {
                    View view = getView();
                    if ((view instanceof FrameLayout) && (viewGroup3 = (ViewGroup) view) != null) {
                        viewGroup3.addView(viewLJ);
                        return;
                    }
                    return;
                }
                ViewParent parent = viewLJ.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                }
                View view2 = getView();
                if (!(view2 instanceof FrameLayout) || (viewGroup = (ViewGroup) view2) == null) {
                    return;
                }
                viewGroup.addView(viewLJ);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onScreenChangedEvent(ScreenChangedEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, event.getAwemeId()) || NoDoubleClickUtils.isDoubleClick(getView())) {
            return;
        }
        InterfaceC1659530tB6 mFeedContext = this.videoItemParams.mFeedContext;
        Intrinsics.checkNotNullExpressionValue(mFeedContext, "mFeedContext");
        if (C2297908sg.LIZJ(mFeedContext)) {
            VideoItemParams videoItemParams = this.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
            V(videoItemParams);
        }
    }
}
