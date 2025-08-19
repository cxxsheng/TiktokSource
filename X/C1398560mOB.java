package X;

import Y.AObjectS166S0100000_29;
import Y.AObserverS259S0100000_29;
import Y.AUListenerS213S0100000_29;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.service.MomentContinuePlayService;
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
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mOB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1398560mOB extends MomentSyncPresenter implements FeedPlayContextObserver {
    public C1399130mP6 n;
    public ValueAnimator o;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    public C1398560mOB() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
    public final long getFeedPlayerContextFlags() {
        return FeedPlayContextObserver.FLAG_Playing | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.M0 | FeedPlayContextObserver.J0 | FeedPlayContextObserver.I0 | FeedPlayContextObserver.D0 | FeedPlayContextObserver.F0;
    }

    public final void a0() {
        String aid;
        Map<String, Long> map;
        if (hasBind()) {
            FragmentActivity activity = getQContext().activity();
            Aweme aweme = this.l;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (aid != null && (map = MomentContinuePlayService.LIZ) != null) {
                map.remove(C034R.LIZ(activity, aid));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeRecord: ");
            Aweme aweme2 = this.l;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            sb.append(aid2);
            StringBuilderCache.release(sb);
        }
    }

    public final void b0() {
        InterfaceC1400810mRo interfaceC1400810mRo;
        int iCurrentPosition;
        FeedPlayerContext feedPlayerContext;
        if (this.o == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 42));
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            this.o = valueAnimatorOfFloat;
        }
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        String aid = null;
        if ((interfaceC1400690mRc instanceof InterfaceC1400810mRo) && (interfaceC1400810mRo = (InterfaceC1400810mRo) interfaceC1400690mRc) != null) {
            long duration = interfaceC1400810mRo.getDuration();
            if (duration > 0) {
                ValueAnimator valueAnimator = this.o;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    return;
                }
                InterfaceC1659530tB6 interfaceC1659530tB6 = this.d.mFeedContext;
                if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                    iCurrentPosition = feedPlayerContext.currentPosition(this.d.getAweme());
                } else {
                    iCurrentPosition = 0;
                }
                FragmentActivity fragmentActivityActivity = getQContext().activity();
                Aweme aweme = this.l;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                int iLIZIZ = (int) C034R.LIZIZ(fragmentActivityActivity, aid, this.j);
                long j = iLIZIZ;
                if (1 <= j && j < duration) {
                    long j2 = iCurrentPosition;
                    if (0 <= j2 && j2 < duration && Math.abs(iLIZIZ - iCurrentPosition) < 500) {
                        float f = duration;
                        float f2 = iLIZIZ / f;
                        float f3 = 1;
                        long j3 = (long) ((f * (f3 - (iCurrentPosition / f))) / (f3 - f2));
                        if (j3 > 0) {
                            iCurrentPosition = (int) (j3 * f2);
                            duration = j3;
                        }
                    }
                }
                ValueAnimator valueAnimator2 = this.o;
                if (valueAnimator2 != null) {
                    valueAnimator2.setDuration(duration);
                }
                ValueAnimator valueAnimator3 = this.o;
                if (valueAnimator3 != null) {
                    valueAnimator3.setCurrentPlayTime(iCurrentPosition);
                }
                ValueAnimator valueAnimator4 = this.o;
                if (valueAnimator4 != null) {
                    valueAnimator4.start();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        IPlayerManager iPlayerManagerLJIIJ;
        String aid;
        Boolean boolValueOf;
        String sourceId;
        String aid2;
        String sourceId2;
        String aid3;
        String aid4;
        InterfaceC1310080k5T legacy;
        SimVideoUrlModel simVideoUrlModel;
        ISimPlayer iSimPlayerLLIIJLIL;
        InterfaceC1310080k5T legacy2;
        SimVideoUrlModel simVideoUrlModel2;
        FeedPlayerContext feedPlayerContext;
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.d.mFeedContext;
        String aid5 = null;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ();
        } else {
            iPlayerManagerLJIIJ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mustUnbind: ");
        Aweme aweme = this.l;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(' ');
        if (iPlayerManagerLJIIJ != null) {
            boolValueOf = Boolean.valueOf(iPlayerManagerLJIIJ.isPlaying());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(' ');
        if (iPlayerManagerLJIIJ != null && (iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ.LLIIJLIL()) != null && (legacy2 = iSimPlayerLLIIJLIL.getLegacy()) != null && (simVideoUrlModel2 = ((C1312000k8Z) legacy2).LIZ.LIZLLL) != null) {
            sourceId = simVideoUrlModel2.getSourceId();
        } else {
            sourceId = null;
        }
        Aweme aweme2 = this.l;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        sb.append(Intrinsics.areEqual(sourceId, aid2));
        sb.append(' ');
        sb.append(this.a.LJI instanceof InterfaceC1401630mT8);
        StringBuilderCache.release(sb);
        if (iPlayerManagerLJIIJ != null && iPlayerManagerLJIIJ.isPlaying()) {
            ISimPlayer iSimPlayerLLIIJLIL2 = iPlayerManagerLJIIJ.LLIIJLIL();
            if (iSimPlayerLLIIJLIL2 != null && (legacy = iSimPlayerLLIIJLIL2.getLegacy()) != null && (simVideoUrlModel = ((C1312000k8Z) legacy).LIZ.LIZLLL) != null) {
                sourceId2 = simVideoUrlModel.getSourceId();
            } else {
                sourceId2 = null;
            }
            Aweme aweme3 = this.l;
            if (aweme3 != null) {
                aid3 = aweme3.getAid();
            } else {
                aid3 = null;
            }
            if (Intrinsics.areEqual(sourceId2, aid3) && (this.a.LJI instanceof InterfaceC1401630mT8)) {
                FragmentActivity fragmentActivityActivity = getQContext().activity();
                Aweme aweme4 = this.l;
                if (aweme4 != null) {
                    aid4 = aweme4.getAid();
                } else {
                    aid4 = null;
                }
                long jLIZIZ = C034R.LIZIZ(fragmentActivityActivity, aid4, this.j);
                FragmentActivity activity = getQContext().activity();
                Aweme aweme5 = this.l;
                if (aweme5 != null) {
                    aid5 = aweme5.getAid();
                }
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (aid5 != null && jLIZIZ > 0) {
                    MomentContinuePlayService.LIZIZ = TuplesKt.to(C034R.LIZ(activity, aid5), Long.valueOf(jLIZIZ));
                }
            }
        }
        a0();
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
    public final void Na(FeedResumePlayParam feedResumePlayParam) {
        FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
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

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void LI(FeedPausePlayParam param) {
        String strLJIIJJI;
        long jLongValue;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        if (Intrinsics.areEqual(id, strLJIIJJI)) {
            ValueAnimator valueAnimator = this.o;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            Long lLIZJ = param.LIZJ();
            if (lLIZJ != null) {
                jLongValue = lLIZJ.longValue();
            } else {
                jLongValue = 0;
            }
            Z(jLongValue);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void cI(FeedPlayFailedParam param) {
        String strLJIIJJI;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, param);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        if (Intrinsics.areEqual(id, strLJIIJJI)) {
            ValueAnimator valueAnimator = this.o;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            a0();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void ip(FeedPlayCompletedParam param) {
        String strLJIIJJI;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, param);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        if (Intrinsics.areEqual(id, strLJIIJJI)) {
            a0();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void k4(FeedPlayBaseParam param) {
        String strLJIIJJI;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, param);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        if (Intrinsics.areEqual(id, strLJIIJJI)) {
            ValueAnimator valueAnimator = this.o;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            a0();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void nj(FeedPlayBufferingParam param) {
        String strLJIIJJI;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onBuffering(this, param);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        if (!Intrinsics.areEqual(id, strLJIIJJI)) {
            return;
        }
        if (param.LIZJ()) {
            ValueAnimator valueAnimator = this.o;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                return;
            }
            return;
        }
        b0();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        FeedPlayerContext feedPlayerContext;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1399130mP6 c1399130mP6LIZ = C1398540mO9.LIZ(fragment);
        this.n = c1399130mP6LIZ;
        if (c1399130mP6LIZ != null) {
            c1399130mP6LIZ.e.observe(fragment, new AObjectS166S0100000_29(this, 70));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 43));
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.d.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.observer(fragment, this);
        }
    }

    public final void Z(long j) {
        String aid;
        if (j <= 0 || !hasBind()) {
            return;
        }
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        Aweme aweme = this.l;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C034R.LIZJ(j, fragmentActivityActivity, aid);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markRecord: ");
        Aweme aweme2 = this.l;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        sb.append(aid2);
        sb.append(' ');
        sb.append(j);
        StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void eN(FeedPlayingParam param) {
        String strLJIIJJI;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IPlayState playState;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlaying(this, param);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        if (Intrinsics.areEqual(id, strLJIIJJI)) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.d.mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null && (iSimPlayerLLIIJLIL = iPlayerManagerLJIIJ.LLIIJLIL()) != null && (playState = iSimPlayerLLIIJLIL.getPlayState()) != null && playState.isLoading()) {
                ValueAnimator valueAnimator = this.o;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    return;
                }
                return;
            }
            b0();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void VC(FeedPlayProgressParam param, String str) {
        String strLJIIJJI;
        FeedPlayerContext feedPlayerContext;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param, str);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        if (Intrinsics.areEqual(id, strLJIIJJI)) {
            Z(param.LJ());
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.d.mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && feedPlayerContext.LJIJJLI(this.l)) {
                ValueAnimator valueAnimator = this.o;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    return;
                }
                b0();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
    }
}
