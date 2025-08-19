package X;

import Y.ACListenerS18S0200000_4;
import Y.AObjectS144S0100000_4;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08NM, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08NM extends AbsLVFeedPresenter {
    public final C1397260mM5 b = new FeedPlayContextObserver() { // from class: X.0mM5
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.E0 | FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.F0;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void eN(FeedPlayingParam feedPlayingParam) {
            FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
            FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
            FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void wm(FeedResumeParam feedResumeParam) {
            FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void yF(boolean z) {
            FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void I1(FeedTryPreRenderParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void In(FeedPlayReadyParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Ks(FeedSeekStartParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void OG(FeedPlayReadyParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void PJ(FeedSeekEndParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void SL(FeedSubtitleInfoParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void a4(FeedPlayStopParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void yD(FeedResumePlayParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LI(FeedPausePlayParam param) {
            String aid;
            Aweme aweme;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
            String id = param.getId();
            VideoItemParams videoItemParams = this.a.videoItemParams;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(id, aid)) {
                this.a.X(true);
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Na(FeedResumePlayParam param) {
            String aid;
            Aweme aweme;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
            String id = param.getId();
            VideoItemParams videoItemParams = this.a.videoItemParams;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(id, aid)) {
                this.a.W();
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void ip(FeedPlayCompletedParam param) {
            String aid;
            Aweme aweme;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, param);
            String id = param.getId();
            VideoItemParams videoItemParams = this.a.videoItemParams;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(id, aid)) {
                this.a.X(false);
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void j9(FeedFirstFrameParam param) {
            String aid;
            Aweme aweme;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
            String id = param.getId();
            VideoItemParams videoItemParams = this.a.videoItemParams;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(id, aid)) {
                this.a.W();
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void qe(FeedPlayPrepareParam param) {
            String aid;
            Aweme aweme;
            Intrinsics.checkNotNullParameter(param, "param");
            FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, param);
            String id = param.getId();
            VideoItemParams videoItemParams = this.a.videoItemParams;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(id, aid)) {
                this.a.X(false);
            }
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
            Intrinsics.checkNotNullParameter(param, "param");
        }
    };
    public final AObjectS144S0100000_4 c = new AObjectS144S0100000_4(this, 189);
    public final AObjectS144S0100000_4 d = new AObjectS144S0100000_4(this, BuildConfig.VERSION_CODE);

    public final void W() {
        ALog.i("lv_feed_share_tag", "change to pause icon");
        getQuery().find(R.id.cl2).image(R.drawable.__res_0x7f085257);
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1025120cfr c1025120cfr;
        FeedPlayerContext feedPlayerContext;
        super.onUnBind();
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            C2145808Mb.LIZ(c1025120cfr).Zk1().removeObserver(this.d);
            C2145808Mb.LIZ(c1025120cfr).c.removeObserver(this.c);
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.videoItemParams.mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext.removeObserverForever(this.b);
            }
        }
    }

    public final void X(boolean z) {
        C1025120cfr c1025120cfr;
        ALog.i("lv_feed_share_tag", "change to play icon");
        getQuery().find(R.id.cl2).image(R.drawable.__res_0x7f085258);
        if (!z) {
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null) {
                c1025120cfr = videoItemParams.feedItemFragment;
            } else {
                c1025120cfr = null;
            }
            C2145808Mb.LIZ(c1025120cfr).Yk1().postValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        FeedPlayerContext feedPlayerContext;
        super.observeVM(fragment);
        if (fragment != null) {
            C2145808Mb.LIZ(fragment).Zk1().observe(fragment, this.d);
            C2145808Mb.LIZ(fragment).c.observe(fragment, this.c);
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.videoItemParams.mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext.observer(fragment, this.b);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.longvideo.AbsLVFeedPresenter
    public final void bind(VideoItemParams videoItemParams) {
        FeedPlayerContext feedPlayerContext;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.videoItemParams = videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && feedPlayerContext.LJIJI(videoItemParams.getAweme())) {
            X(true);
        } else {
            W();
        }
        if (videoItemParams.isFeedLongVideoCardInLandscape) {
            View viewViewNullable = getQuery().find(R.id.i4g).viewNullable();
            if (viewViewNullable != null) {
                viewViewNullable.setBackground(null);
                V(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewViewNullable);
            }
            V(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), getQuery().find(R.id.cl2).view());
        } else {
            View viewViewNullable2 = getQuery().find(R.id.i4g).viewNullable();
            if (viewViewNullable2 != null) {
                viewViewNullable2.setBackground(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f08527a));
                V(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewViewNullable2);
            }
            View viewViewNullable3 = getQuery().find(R.id.cl2).viewNullable();
            if (viewViewNullable3 != null) {
                V(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewViewNullable3);
            }
        }
        View view = getView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(view, videoItemParams, 234));
    }

    public static void V(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i;
            layoutParams.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
