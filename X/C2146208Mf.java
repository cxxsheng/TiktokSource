package X;

import Y.ACListenerS18S0200000_4;
import Y.AObjectS144S0100000_4;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Mf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2146208Mf extends AbsLVFeedPresenter {
    public LottieAnimationView b;
    public final AObjectS144S0100000_4 c;

    public C2146208Mf() {
        new CompositeDisposable();
        this.c = new AObjectS144S0100000_4(this, 182);
    }

    public final void V() {
        C1025120cfr c1025120cfr;
        ViewExtensionsKt.makeGone(getView());
        ALog.i("lv_feed_share_tag", "hideBuffering");
        LottieAnimationView lottieAnimationView = this.b;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        C2145808Mb.LIZ(c1025120cfr).c.postValue(Boolean.FALSE);
    }

    public final void W() {
        int iLIZLLL = C20049013Px.LIZLLL();
        if (iLIZLLL > 0) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ykc);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iLIZLLL);
            sb.append("Kb/s");
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        LottieAnimationView lottieAnimationView = this.b;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        ((LottieAnimationView) getQuery().find(R.id.l1b).view()).cancelAnimation();
        ((FeedItemFragmentVM) ViewModelProviders.of(this.videoItemParams.feedItemFragment).get(FeedItemFragmentVM.class)).U.removeObserver(this.c);
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        V();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS18S0200000_4(this, videoItemParams, 233));
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        if (fragment != null) {
            ((FeedItemFragmentVM) ViewModelProviders.of(fragment).get(FeedItemFragmentVM.class)).U.observe(fragment, this.c);
        }
    }
}
