package X;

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
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2229708hg extends C818150VwQ {
    public final C1397830mN0 a = new FeedPlayContextObserver() { // from class: X.0mN0
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.FLAG_RenderFirstFrame | FeedPlayContextObserver.I0;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LI(FeedPausePlayParam feedPausePlayParam) {
            FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Na(FeedResumePlayParam feedResumePlayParam) {
            FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void eN(FeedPlayingParam feedPlayingParam) {
            FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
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
        public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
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
        public final void cI(FeedPlayFailedParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            this.a.T(Integer.valueOf(param.LIZJ().errorCode), param.getId(), false);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void j9(FeedFirstFrameParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            this.a.T(null, param.getId(), true);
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

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.removeObserverForever(this.a);
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        C1025120cfr c1025120cfr;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        super.onBindSafe(qModel);
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.observer(c1025120cfr, this.a);
        }
    }

    public final void T(final Integer num, String str, final boolean z) {
        final Aweme aweme;
        final ISimPlayer iSimPlayerLLIIJLIL;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || !Intrinsics.areEqual(aweme.getAid(), str)) {
            return;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        final String eventType = null;
        if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
            iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ.LLIIJLIL();
        } else {
            iSimPlayerLLIIJLIL = null;
        }
        VideoItemParams videoItemParams3 = this.videoItemParams;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        }
        if (aweme.isCopyRightLongVideo()) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.091F
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:5:0x0011  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 261
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C091F.run():void");
                }
            });
        }
    }
}
