package X;

import Y.AObjectS170S0100000_33;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.control.progressbar.presenter.StoryProgressPresenter;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import org.json.JSONException;

/* renamed from: X.0t8R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657880t8R extends StoryProgressPresenter {
    public QUIManager T;
    public final String S = "PinchProgress";
    public final AObjectS170S0100000_33 U = new AObjectS170S0100000_33(this, NitaOptAB.OPEN_ALL);

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.StoryProgressPresenter, com.ss.android.ugc.aweme.control.progressbar.presenter.FamiliarProgressPresenter
    public final String b0() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter, X.InterfaceC1076310e0Q
    public final boolean LJLI() {
        if (super.LJLI() && !((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LJIIL().LIZ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter
    public final void n0(VideoItemParams videoItemParams) {
        ALog.e("StoryProgressPtr", " on PinchViewStoryProgress Bind: do nothing");
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.StoryProgressPresenter, com.ss.android.ugc.aweme.control.progressbar.presenter.BaseStoryProgressPresenter, X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) throws JSONException {
        super.bind(videoItemParams);
        long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
        long duration = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration();
        if (currentPosition != 0 && duration != 0) {
            o0((currentPosition * 100.0f) / duration, 0, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.control.progressbar.presenter.StoryProgressPresenter
    public final void r0(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" on PinchViewStoryProgress Page Selected ");
        sb.append(z);
        sb.append(": do nothing");
        ALog.e("StoryProgressPtr", StringBuilderCache.release(sb));
        if (FeedPinchService.INSTANCE.getPinchService().canPinchSlideAndMoveToNext()) {
            this.y = true;
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        Fragment fragment;
        FragmentActivity activity;
        LifecycleOwner lifecycleOwner;
        super.mustBind(qModel, qUIManager);
        if (qModel != null && (qModel instanceof VideoItemParams) && (fragment = (videoItemParams = (VideoItemParams) qModel).fragment) != null && (activity = fragment.getActivity()) != null) {
            this.A = FeedPinchService.INSTANCE.getPinchViewModel(activity, this.videoItemParams.getEventType());
            this.T = qUIManager;
            if (ViewLeakFixV3.LIZ()) {
                lifecycleOwner = videoItemParams.feedItemFragment;
            } else {
                lifecycleOwner = videoItemParams.fragment;
            }
            IPinchViewModel iPinchViewModel = this.A;
            if (iPinchViewModel != null) {
                iPinchViewModel.V30(lifecycleOwner, this.U);
            }
        }
    }
}
