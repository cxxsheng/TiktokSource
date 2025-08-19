package X;

import Y.ACListenerS16S0200000_2;
import Y.AObjectS166S0100000_29;
import Y.AObserverS259S0100000_29;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.media.AudioManager;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.FakeMomentAweme;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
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
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mP2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1399090mP2 extends MomentSyncPresenter implements IAudioControlView, FeedPlayContextObserver {
    public DuxImageView n;
    public View o;
    public C1399130mP6 p;
    public Animator q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public long f3311t;
    public boolean u;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
    public final void onErrorState() {
        IAudioControlView.DefaultImpls.onErrorState(this);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
    public final void onRenderFirstFrame() {
        IAudioControlView.DefaultImpls.onRenderFirstFrame(this);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void unBind() {
        onNonPlayingState();
        this.f3311t = -1L;
    }

    public C1399090mP2() {
        super(0);
        this.f3311t = -1L;
    }

    public final MomentFeedPageParam Z() {
        QArchLiveData<MomentFeedPageParam> qArchLiveData;
        C1402880mV9 c1402880mV9 = this.a.LIZ;
        if (c1402880mV9 != null && (qArchLiveData = c1402880mV9.h) != null) {
            return qArchLiveData.getValue();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
    public final long getFeedPlayerContextFlags() {
        return FeedPlayContextObserver.FLAG_Playing | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.M0 | FeedPlayContextObserver.J0 | FeedPlayContextObserver.I0 | FeedPlayContextObserver.D0 | FeedPlayContextObserver.F0;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
    public final void onNonPlayingState() {
        IAudioControlView.DefaultImpls.onNonPlayingState(this);
        Animator animator = this.q;
        if (animator != null) {
            animator.cancel();
        }
        DuxImageView duxImageView = this.n;
        if (duxImageView != null) {
            duxImageView.setRotation(0.0f);
        }
        DuxImageView duxImageView2 = this.n;
        if (duxImageView2 != null) {
            duxImageView2.setImageResource(R.drawable.__res_0x7f084900);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
    public final void onPlayingState() {
        IAudioControlView.DefaultImpls.onPlayingState(this);
        Animator animator = this.q;
        if (animator != null) {
            animator.cancel();
        }
        DuxImageView duxImageView = this.n;
        if (duxImageView != null) {
            duxImageView.setRotation(0.0f);
        }
        DuxImageView duxImageView2 = this.n;
        if (duxImageView2 != null) {
            duxImageView2.setImageResource(R.drawable.__res_0x7f0848ff);
        }
    }

    public final void c0() {
        String strLJIIJJI;
        FeedPlayerContext feedPlayerContext;
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc == null || (strLJIIJJI = interfaceC1400690mRc.LJIIJJI()) == null) {
            strLJIIJJI = "";
        }
        C037C.LIZ(strLJIIJJI);
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.d.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.LJJIL(this.l);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioControlView
    public final void onBufferingState() {
        Animator animator;
        IAudioControlView.DefaultImpls.onBufferingState(this);
        DuxImageView duxImageView = this.n;
        if (duxImageView != null) {
            duxImageView.setImageResource(R.drawable.__res_0x7f0848fe);
        }
        if (this.q == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 41));
            valueAnimatorOfFloat.setDuration(800L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.setRepeatMode(1);
            this.q = valueAnimatorOfFloat;
        }
        Animator animator2 = this.q;
        if ((animator2 != null && animator2.isRunning()) || (animator = this.q) == null) {
            return;
        }
        animator.start();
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
        onNonPlayingState();
        this.u = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void LI(FeedPausePlayParam param) {
        String strLJIIJJI;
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
            onNonPlayingState();
            Long lLIZJ = param.LIZJ();
            if (lLIZJ != null && lLIZJ.longValue() > 0) {
                b0(param.LIZJ());
            }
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
            onNonPlayingState();
            this.r = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.a7v);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.a7w);
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 360));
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
            onNonPlayingState();
            this.r = false;
        }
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
                onBufferingState();
                return;
            }
            onPlayingState();
            this.r = true;
            this.f3311t = System.currentTimeMillis();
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
            onBufferingState();
            b0(Long.valueOf(this.d.mFeedContext.feedPlayerContext().currentPosition(this.l)));
        } else {
            onPlayingState();
            this.f3311t = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QArchLiveData<C969203jr> qArchLiveData;
        QLiveData<Integer> qLiveData;
        FeedPlayerContext feedPlayerContext;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        this.p = C1398540mO9.LIZ(fragment);
        C1399130mP6 c1399130mP6LIZ = C1398540mO9.LIZ(fragment);
        if (c1399130mP6LIZ != null) {
            c1399130mP6LIZ.d.observe(fragment, new AObjectS166S0100000_29(this, 67));
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.d.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.observer(fragment, this);
        }
        FeedItemFragmentVM feedItemFragmentVM = this.i;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.e) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 42));
        }
        C1399130mP6 c1399130mP6 = this.p;
        if (c1399130mP6 != null) {
            c1399130mP6.f.observe(fragment, new AObjectS166S0100000_29(this, 68));
        }
        C968603jl c968603jl = this.a.LIZJ;
        if (c968603jl != null && (qArchLiveData = c968603jl.e) != null) {
            qArchLiveData.observe(fragment, new C1307204xH(new ALambdaS913S0100000_29(this, 165)));
        }
        C1399130mP6 c1399130mP62 = this.p;
        if (c1399130mP62 != null) {
            c1399130mP62.e.observe(fragment, new AObjectS166S0100000_29(this, 69));
        }
    }

    public final void a0(String str) {
        String enterFrom;
        String aid;
        String authorUid;
        Integer numValueOf;
        String str2;
        Video video;
        User author;
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MomentFeedPageParam momentFeedPageParamZ = Z();
        String authorUid2 = null;
        if (momentFeedPageParamZ != null) {
            enterFrom = momentFeedPageParamZ.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        Aweme aweme = this.l;
        String str3 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.l;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null && (uid = author.getUid()) != null) {
            str3 = uid;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", str3);
        Aweme aweme3 = this.l;
        if (aweme3 != null) {
            authorUid = aweme3.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_host", Intrinsics.areEqual(authorUid, AccountProxyService.userService().getCurUserId()) ? 1 : 0);
        Aweme aweme4 = this.l;
        if (aweme4 != null && (video = aweme4.getVideo()) != null) {
            numValueOf = Integer.valueOf(video.getDuration());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("voice_duration", numValueOf);
        eventMapBuilderNewBuilder.appendParam("play_type", str);
        if (this.s) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_autoplay", str2);
        eventMapBuilderNewBuilder.appendParam("privacy_status", C1402410mUO.LIZLLL(this.l));
        Aweme aweme5 = this.l;
        if (aweme5 != null) {
            authorUid2 = aweme5.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("close_friends_relation_tag", C1402410mUO.LIZ(authorUid2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("voice_moment_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment3.item.quick.audio.MomentAudioPlayBtnPresenter", "com.ss.android.ugc.aweme.closefriends.moment3.item.quick.audio.MomentAudioPlayBtnPresenter", "mobVoiceMomentPlay", "(Ljava/lang/String;)V", "0");
    }

    public final void b0(Long l) {
        String enterFrom;
        String aid;
        String authorUid;
        Integer numValueOf;
        String str;
        Video video;
        int duration;
        long jLongValue;
        Video video2;
        User author;
        String uid;
        if (this.f3311t == -1) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f3311t;
        this.f3311t = -1L;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MomentFeedPageParam momentFeedPageParamZ = Z();
        String authorUid2 = null;
        if (momentFeedPageParamZ != null) {
            enterFrom = momentFeedPageParamZ.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        Aweme aweme = this.l;
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.l;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null && (uid = author.getUid()) != null) {
            str2 = uid;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
        Aweme aweme3 = this.l;
        if (aweme3 != null) {
            authorUid = aweme3.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_host", Intrinsics.areEqual(authorUid, AccountProxyService.userService().getCurUserId()) ? 1 : 0);
        Aweme aweme4 = this.l;
        if (aweme4 != null && (video2 = aweme4.getVideo()) != null) {
            numValueOf = Integer.valueOf(video2.getDuration());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("voice_duration", numValueOf);
        if (this.s) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_autoplay", str);
        eventMapBuilderNewBuilder.appendParam("play_time", jCurrentTimeMillis);
        eventMapBuilderNewBuilder.appendParam("privacy_status", C1402410mUO.LIZLLL(this.l));
        Aweme aweme5 = this.l;
        if (aweme5 != null) {
            authorUid2 = aweme5.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("close_friends_relation_tag", C1402410mUO.LIZ(authorUid2));
        Aweme aweme6 = this.l;
        if (aweme6 != null && (video = aweme6.getVideo()) != null && (duration = video.getDuration()) > 0) {
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            eventMapBuilderNewBuilder.appendParam("current_percent", (int) ((jLongValue / duration) * 100));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("voice_moment_play_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment3.item.quick.audio.MomentAudioPlayBtnPresenter", "com.ss.android.ugc.aweme.closefriends.moment3.item.quick.audio.MomentAudioPlayBtnPresenter", "mobVoiceMomentPlayTime", "(Ljava/lang/Long;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void ip(FeedPlayCompletedParam param) {
        String strLJIIJJI;
        Long lValueOf;
        String enterFrom;
        String aid;
        String authorUid;
        Integer numValueOf;
        String str;
        Video video;
        User author;
        String uid;
        Video video2;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, param);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        String authorUid2 = null;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        if (Intrinsics.areEqual(id, strLJIIJJI)) {
            onNonPlayingState();
            this.r = false;
            Aweme aweme = this.l;
            if (aweme != null && (video2 = aweme.getVideo()) != null) {
                lValueOf = Long.valueOf(video2.getDuration());
            } else {
                lValueOf = null;
            }
            b0(lValueOf);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            MomentFeedPageParam momentFeedPageParamZ = Z();
            if (momentFeedPageParamZ != null) {
                enterFrom = momentFeedPageParamZ.getEnterFrom();
            } else {
                enterFrom = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            Aweme aweme2 = this.l;
            String str2 = "";
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            Aweme aweme3 = this.l;
            if (aweme3 != null && (author = aweme3.getAuthor()) != null && (uid = author.getUid()) != null) {
                str2 = uid;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
            Aweme aweme4 = this.l;
            if (aweme4 != null) {
                authorUid = aweme4.getAuthorUid();
            } else {
                authorUid = null;
            }
            eventMapBuilderNewBuilder.appendParam("is_host", Intrinsics.areEqual(authorUid, AccountProxyService.userService().getCurUserId()) ? 1 : 0);
            Aweme aweme5 = this.l;
            if (aweme5 != null && (video = aweme5.getVideo()) != null) {
                numValueOf = Integer.valueOf(video.getDuration());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("voice_duration", numValueOf);
            if (this.s) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_autoplay", str);
            eventMapBuilderNewBuilder.appendParam("privacy_status", C1402410mUO.LIZLLL(this.l));
            Aweme aweme6 = this.l;
            if (aweme6 != null) {
                authorUid2 = aweme6.getAuthorUid();
            }
            eventMapBuilderNewBuilder.appendParam("close_friends_relation_tag", C1402410mUO.LIZ(authorUid2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("voice_moment_play_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment3.item.quick.audio.MomentAudioPlayBtnPresenter", "com.ss.android.ugc.aweme.closefriends.moment3.item.quick.audio.MomentAudioPlayBtnPresenter", "mobVoiceMomentPlayFinish", "()V", "0");
        }
    }

    public final void onClick(View view) {
        FeedPlayerContext feedPlayerContext;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IPlayState playState;
        String strLJIIJJI;
        AudioManager audioManager;
        FeedPlayerContext feedPlayerContext2;
        String strLJJIJL;
        C1406650mbE c1406650mbE;
        Object orNull;
        VideoUrlModel playAddr;
        List<String> urlList;
        String str;
        String str2;
        VideoUrlModel playAddr2;
        List<String> urlList2;
        FakeMomentAweme fakeMomentAweme;
        Aweme awemeLJJIFFI;
        Video video;
        VideoUrlModel playAddr3;
        List<String> urlList3;
        String strLJIIJJI2;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.d.mFeedContext;
        if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iSimPlayerLLIIJLIL = feedPlayerContext.LJIIJ().LLIIJLIL()) != null && (playState = iSimPlayerLLIIJLIL.getPlayState()) != null) {
            String str3 = "";
            if (playState.isPlaying()) {
                InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
                if (interfaceC1400690mRc != null && (strLJIIJJI2 = interfaceC1400690mRc.LJIIJJI()) != null) {
                    str3 = strLJIIJJI2;
                }
                if (str3.length() != 0) {
                    C037C.LIZ.put(str3, 0L);
                }
                feedPlayerContext.LJJIJIL(this.l, false);
                this.r = false;
                return;
            }
            if (playState.isPaused() && this.u) {
                c0();
                this.s = false;
                a0("continue");
                return;
            }
            InterfaceC1400690mRc interfaceC1400690mRc2 = this.a.LJI;
            String aid = null;
            if ((interfaceC1400690mRc2 instanceof C1406650mbE) && (c1406650mbE = (C1406650mbE) interfaceC1400690mRc2) != null && c1406650mbE.LIZLLL != null) {
                Object obj = c1406650mbE.LIZJ;
                if ((obj instanceof C2396891IlY) && (fakeMomentAweme = (FakeMomentAweme) obj) != null && (awemeLJJIFFI = fakeMomentAweme.LJJIFFI()) != null && (video = awemeLJJIFFI.getVideo()) != null && (playAddr3 = video.getPlayAddr()) != null && (urlList3 = playAddr3.getUrlList()) != null) {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(urlList3, 0);
                } else {
                    orNull = null;
                }
                Video video2 = c1406650mbE.LIZIZ.getVideo();
                if (video2 != null && (playAddr = video2.getPlayAddr()) != null && (urlList = playAddr.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null && str.length() != 0 && Intrinsics.areEqual(str, orNull) && !new File(str).exists()) {
                    c1406650mbE.LIZIZ.setVideo(c1406650mbE.LIZLLL);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rollback aweme video, aid: ");
                    sb.append(c1406650mbE.LIZIZ.getAid());
                    sb.append(", url: ");
                    Video video3 = c1406650mbE.LIZLLL;
                    if (video3 != null && (playAddr2 = video3.getPlayAddr()) != null && (urlList2 = playAddr2.getUrlList()) != null) {
                        str2 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList2, 0);
                    } else {
                        str2 = null;
                    }
                    sb.append(str2);
                    ALog.i("MomentAudioPostAweme", StringBuilderCache.release(sb));
                }
            }
            InterfaceC1400690mRc interfaceC1400690mRc3 = this.a.LJI;
            if (interfaceC1400690mRc3 == null || (strLJIIJJI = interfaceC1400690mRc3.LJIIJJI()) == null) {
                strLJIIJJI = "";
            }
            C037C.LIZ(strLJIIJJI);
            InterfaceC1659530tB6 interfaceC1659530tB62 = this.d.mFeedContext;
            if (interfaceC1659530tB62 != null && (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) != null && (strLJJIJL = feedPlayerContext2.LJJIJL(this.l, false, null)) != null) {
                str3 = strLJJIJL;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onClick: try play result: ");
            sb2.append(str3);
            sb2.append(" aid: ");
            Aweme aweme = this.l;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            sb2.append(aid);
            sb2.append(", hasTryPlay: ");
            sb2.append(this.u);
            StringBuilderCache.release(sb2);
            if (!Intrinsics.areEqual(str3, "20")) {
                return;
            }
            this.u = true;
            Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("audio");
            if ((systemService instanceof AudioManager) && (audioManager = (AudioManager) systemService) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3) == 0) {
                String string = getQContext().context().getString(R.string.__res_0x7f115de4);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, getQContext().context(), string, null, null, 0, false, null, false, 236, null);
            }
            this.s = false;
            a0("from_beginning");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void VC(FeedPlayProgressParam param, String str) {
        String strLJIIJJI;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        Animator animator;
        Intrinsics.checkNotNullParameter(param, "param");
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param, str);
        String id = param.getId();
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        if (Intrinsics.areEqual(id, strLJIIJJI) && (interfaceC1659530tB6 = this.d.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && feedPlayerContext.LJIJJLI(this.l) && (animator = this.q) != null && animator.isRunning()) {
            onPlayingState();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
    }
}
