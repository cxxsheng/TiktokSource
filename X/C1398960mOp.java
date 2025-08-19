package X;

import android.os.Bundle;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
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
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.AbsCompilationComponent;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1398960mOp extends AbsCompilationComponent {
    public boolean e;

    public final void LJIIIIZZ() {
        String mixId;
        C1296910jkE c1296910jkE;
        if (this.e) {
            return;
        }
        MixVideoParam mixParam = ((CompilationPageParam) getDetailFeedContext().LJJIL()).getMixParam();
        if (mixParam != null) {
            mixId = mixParam.getMixId();
        } else {
            mixId = null;
        }
        if (mixId == null) {
            c1296910jkE = C1296900jkD.LIZLLL;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(mixId);
            sb.append('-');
            sb.append("mix_video_play");
            c1296910jkE = (C1296910jkE) ((LinkedHashMap) C1296900jkD.LIZIZ).get(StringBuilderCache.release(sb));
            if (c1296910jkE == null) {
                c1296910jkE = C1296900jkD.LIZLLL;
            }
        }
        c1296910jkE.getClass();
        C1296910jkE c1296910jkE2 = C1296900jkD.LIZLLL;
        if (!Intrinsics.areEqual(c1296910jkE, c1296910jkE2) && c1296910jkE.LIZLLL > 0) {
            c1296910jkE.LJ = System.currentTimeMillis() - c1296910jkE.LIZLLL;
        }
        if (!Intrinsics.areEqual(c1296910jkE, c1296910jkE2) && c1296910jkE.LIZLLL > 0) {
            String str = c1296910jkE.LIZIZ;
            String str2 = c1296910jkE.LIZJ;
            if (str != null && str2 != null) {
                String str3 = str + '-' + str2;
                Map<String, C1296910jkE> map = C1296900jkD.LIZIZ;
                C1296910jkE c1296910jkE3 = (C1296910jkE) ((LinkedHashMap) map).get(str3);
                if (c1296910jkE3 != null && c1296910jkE3.LIZLLL != 0) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("aid", c1296910jkE3.LIZ);
                    eventMapBuilderNewBuilder.appendParam("mix_id", c1296910jkE3.LIZIZ);
                    eventMapBuilderNewBuilder.appendParam("page_name", str2);
                    eventMapBuilderNewBuilder.appendParam("render_first_frame_cost", c1296910jkE3.LJ);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_performance_monitor_first_frame", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.performance.CompilationEventTracker", "com.ss.android.ugc.aweme.mix.performance.CompilationEventTracker", "reportRenderFirstFrameEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                    map.remove(str3);
                }
            }
            c1296910jkE.LIZLLL = 0L;
        }
        this.e = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1398960mOp(IDetailFeedContext<CompilationPageParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void beforeOnViewCreated(View view, Bundle bundle) {
        FeedPlayerContext feedPlayerContext;
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC1659530tB6 feedContextNullable = getDetailFeedContext().getFeedContextNullable();
        if (feedContextNullable != null && (feedPlayerContext = feedContextNullable.feedPlayerContext()) != null) {
            feedPlayerContext.observer(getDetailFeedContext().getActivity(), new FeedPlayContextObserver() { // from class: X.0mOo
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_RenderFirstFrame;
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
                public final void Na(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                    this.a.LJIIIIZZ();
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                    this.a.LJIIIIZZ();
                    Aweme awemeLIZJ = this.a.LIZJ();
                    if (awemeLIZJ != null) {
                        C13T3.LJIIJJI(awemeLIZJ);
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, param);
                    if (Intrinsics.areEqual(this.a.getDetailFeedContext().LJJIL().getPreviousPage(), "offline_active_download")) {
                        int i = C13T3.LIZ;
                        C13T3.LJIIJ(this.a.LIZJ(), param.LIZJ());
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, param);
                    if (Intrinsics.areEqual(this.a.getDetailFeedContext().LJJIL().getPreviousPage(), "offline_active_download")) {
                        int i = C13T3.LIZ;
                        C13T3.LJIIIIZZ(this.a.LIZJ());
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
            });
        }
    }
}
