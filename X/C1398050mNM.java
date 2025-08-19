package X;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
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
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.AbsCompilationComponent;
import com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerActivity;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mNM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1398050mNM extends AbsCompilationComponent {
    public String e;
    public final HashMap<String, Float> f;
    public final C1398020mNJ g;

    @Override // com.ss.android.ugc.aweme.mix.refactor.extension.component.AbsCompilationComponent
    public final void LIZIZ() {
        try {
            getDetailFeedContext().getFeedContext().feedPlayerContext().removeObserverForever(this.g);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mix1.re.ext1.com3.xta10", "dowhdes", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0mNJ] */
    public C1398050mNM(IDetailFeedContext<CompilationPageParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.e = "";
        this.f = new HashMap<>();
        this.g = new FeedPlayContextObserver() { // from class: X.0mNJ
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.C0;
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
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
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
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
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
            public final void Pz(FeedPlayProgressParam param) {
                String aid;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                C1398050mNM c1398050mNM = this.a;
                String str = c1398050mNM.e;
                Aweme awemeLIZJ = c1398050mNM.LIZJ();
                if (awemeLIZJ != null) {
                    aid = awemeLIZJ.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(str, aid)) {
                    C1398050mNM c1398050mNM2 = this.a;
                    c1398050mNM2.f.put(c1398050mNM2.e, Float.valueOf((((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 1.0f) / ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration()));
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
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        Float xTabPageVideoProgress;
        Intrinsics.checkNotNullParameter(view, "view");
        MixVideoParam mixVideoParamLJI = LJI();
        if (mixVideoParamLJI != null && mixVideoParamLJI.isXTabPage()) {
            MixVideoParam mixVideoParamLJI2 = LJI();
            if (mixVideoParamLJI2 != null && (xTabPageVideoProgress = mixVideoParamLJI2.getXTabPageVideoProgress()) != null && xTabPageVideoProgress.floatValue() >= 0.0f) {
                final float fFloatValue = xTabPageVideoProgress.floatValue();
                getDetailFeedContext().getFeedContext().feedPlayerContext().observerForever(new FeedPlayContextObserver() { // from class: X.0mNK
                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                    public final long getFeedPlayerContextFlags() {
                        return FeedPlayContextObserver.z0;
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
                    public final void Na(FeedResumePlayParam feedResumePlayParam) {
                        FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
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
                    public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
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
                    public final void LLLJ(FeedPlayReadyParam param) {
                        String aid;
                        Intrinsics.checkNotNullParameter(param, "param");
                        FeedPlayContextObserver.DefaultImpls.onRenderReady(this, param);
                        C1398050mNM c1398050mNM = this.a;
                        Aweme awemeLIZJ = c1398050mNM.LIZJ();
                        if (awemeLIZJ == null || (aid = awemeLIZJ.getAid()) == null) {
                            aid = "";
                        }
                        c1398050mNM.e = aid;
                        C1690690tzM.LIZJ().getClass();
                        DPlayerFeedUtilsKt.LJI().seek(fFloatValue);
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "XTabComponent$initPlayerSeekForXTab$2$1_onRenderReady");
                        final C1398050mNM c1398050mNM2 = this.a;
                        transmitHandler.post(new Runnable() { // from class: X.0mNL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c1398050mNM2.getDetailFeedContext().getFeedContext().feedPlayerContext().removeObserverForever(this);
                            }
                        });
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
            getDetailFeedContext().getFeedContext().feedPlayerContext().observerForever(this.g);
            FragmentActivity fragmentActivityLIZ = LIZ();
            if (fragmentActivityLIZ != null) {
                fragmentActivityLIZ.setResult(3, new Intent(fragmentActivityLIZ, (Class<?>) CompilationInnerActivity.class).putExtra("x_tab_result", this.f));
            }
        }
    }
}
