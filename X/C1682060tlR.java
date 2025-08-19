package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel;
import com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.List;

/* renamed from: X.0tlR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682060tlR implements InterfaceC202552147f {
    public final /* synthetic */ FeedShareFragmentPanel LIZ;

    @Override // X.InterfaceC202552147f
    public final void LJFF() {
    }

    @Override // X.InterfaceC202552147f
    public final boolean LIZIZ() {
        return !this.LIZ.mPageResumed;
    }

    @Override // X.InterfaceC202552147f
    public final IPlayerManager getPlayerManager() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        return C1681600tkh.LIZ;
    }

    @Override // X.InterfaceC202552147f
    public final int LIZLLL() {
        FeedShareCommandViewModel feedShareCommandViewModel = this.LIZ.y2;
        if (feedShareCommandViewModel != null) {
            return feedShareCommandViewModel.cl1();
        }
        return 0;
    }

    @Override // X.InterfaceC202552147f
    public final List<Aweme> getAwemeList() {
        AbstractFeedAdapter abstractFeedAdapter = this.LIZ.mAdapter;
        if (abstractFeedAdapter != null) {
            return abstractFeedAdapter.LJJJLIIL();
        }
        return null;
    }

    @Override // X.InterfaceC202552147f
    public final Aweme getCurrentAweme() {
        IFeedViewHolder curViewHolder = this.LIZ.getCurViewHolder();
        if (curViewHolder != null) {
            return curViewHolder.getWrappedOriginalAweme();
        }
        return null;
    }

    @Override // X.InterfaceC202552147f
    public final Integer LIZJ() {
        VerticalViewPager verticalViewPager = this.LIZ.mViewPager;
        if (verticalViewPager != null) {
            return Integer.valueOf(verticalViewPager.getCurrentItem());
        }
        return null;
    }

    @Override // X.InterfaceC202552147f
    public final boolean LJI() {
        FragmentActivity fragmentActivity;
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        Activity activity = this.LIZ.getActivity();
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(fragmentActivity, this.LIZ.getEventType());
        if (pinchViewModel == null || !pinchViewModel.XA0()) {
            return false;
        }
        return true;
    }

    public C1682060tlR(FeedShareFragmentPanel feedShareFragmentPanel) {
        this.LIZ = feedShareFragmentPanel;
    }

    @Override // X.InterfaceC202552147f
    public final Aweme LIZ(Integer num) {
        if (num == null) {
            return null;
        }
        num.intValue();
        AbstractFeedAdapter abstractFeedAdapter = this.LIZ.mAdapter;
        if (abstractFeedAdapter == null) {
            return null;
        }
        return abstractFeedAdapter.LJJL(num.intValue());
    }

    @Override // X.InterfaceC202552147f
    public final void LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("主态的aid：");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        this.LIZ.v2 = str;
    }

    @Override // X.InterfaceC202552147f
    public final void LJII(Integer num) {
        num.intValue();
        VerticalViewPager verticalViewPager = this.LIZ.mViewPager;
        if (verticalViewPager != null) {
            verticalViewPager.LJJIL(num.intValue(), true);
        }
    }

    @Override // X.InterfaceC202552147f
    public final void onPlayStatusChange(boolean z) {
        if ((this.LIZ.getPlayStatus() == 2 && !z) || (this.LIZ.getPlayStatus() == 3 && z)) {
            FeedShareFragmentPanel feedShareFragmentPanel = this.LIZ;
            feedShareFragmentPanel.handlePlay(feedShareFragmentPanel.getCurrentAweme());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayStatusChange in panel ignore, playStatus = ");
        sb.append(this.LIZ.getPlayStatus());
        sb.append(", toPlay = ");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
    }
}
