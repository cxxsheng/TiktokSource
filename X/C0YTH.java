package X;

import Y.ACListenerS58S0100000_21;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.player.PlaySpeedMode;
import com.ss.android.ugc.aweme.listen.v2.RefreshParam;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YTH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YTH extends ListenAwemeBasePresenter {
    public PlaySpeedMode i;
    public C0Y1J j;
    public DuxImageView k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final C0Y1I f2598m;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        e0(this.i, PlaySpeedMode.P100);
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void b0() {
        ListenAwemeNewPlayer listenAwemeNewPlayer;
        i0();
        C1400400mR9 c1400400mR9Y = Y();
        if (c1400400mR9Y != null && (listenAwemeNewPlayer = c1400400mR9Y.a) != null) {
            listenAwemeNewPlayer.LIZ(this.f2598m);
        }
        f0(this.i);
    }

    public final PlaySpeedMode d0() {
        float f;
        ListenAwemeNewPlayer listenAwemeNewPlayer;
        C1CVL c1cvl = PlaySpeedMode.Companion;
        C1400400mR9 c1400400mR9Y = Y();
        if (c1400400mR9Y != null && (listenAwemeNewPlayer = c1400400mR9Y.a) != null) {
            f = listenAwemeNewPlayer.LJIIJJI;
        } else {
            f = 1.0f;
        }
        c1cvl.getClass();
        return C1CVL.LIZIZ(f);
    }

    public final void i0() {
        if (this.i == d0()) {
            return;
        }
        this.i = d0();
        DuxTextView duxTextView = this.l;
        if (duxTextView != null) {
            duxTextView.setText(d0().getTips());
        }
        DuxTextView duxTextView2 = this.l;
        if (duxTextView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("倍速按钮，当前");
            sb.append(d0().getSpeedValue());
            sb.append("倍速");
            duxTextView2.setContentDescription(StringBuilderCache.release(sb));
        }
        DuxImageView duxImageView = this.k;
        if (duxImageView != null) {
            duxImageView.setImageResource(d0().getResId());
        }
        DuxImageView duxImageView2 = this.k;
        if (duxImageView2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("倍速按钮，当前");
            sb2.append(d0().getSpeedValue());
            sb2.append("倍速");
            duxImageView2.setContentDescription(StringBuilderCache.release(sb2));
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void c0() {
        ListenAwemeNewPlayer listenAwemeNewPlayer;
        e0(this.i, PlaySpeedMode.P100);
        Fragment fragment = getFragment();
        if (fragment != null) {
            fragment.getText(R.string.__res_0x7f11510d);
        }
        PlaySpeedMode.Companion.getClass();
        PlaySpeedMode playSpeedModeLIZIZ = C1CVL.LIZIZ(1.0f);
        this.i = playSpeedModeLIZIZ;
        String tips = playSpeedModeLIZIZ.getTips();
        DuxTextView duxTextView = this.l;
        if (duxTextView != null) {
            duxTextView.setText(tips);
        }
        DuxTextView duxTextView2 = this.l;
        if (duxTextView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("倍速按钮，当前");
            sb.append(d0().getSpeedValue());
            sb.append("倍速");
            duxTextView2.setContentDescription(StringBuilderCache.release(sb));
        }
        DuxImageView duxImageView = this.k;
        if (duxImageView != null) {
            duxImageView.setImageResource(this.i.getResId());
        }
        DuxImageView duxImageView2 = this.k;
        if (duxImageView2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("倍速按钮，当前");
            sb2.append(d0().getSpeedValue());
            sb2.append("倍速");
            duxImageView2.setContentDescription(StringBuilderCache.release(sb2));
        }
        C1400400mR9 c1400400mR9Y = Y();
        if (c1400400mR9Y != null && (listenAwemeNewPlayer = c1400400mR9Y.a) != null) {
            listenAwemeNewPlayer.LJIIJ(this.f2598m);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Y1I] */
    public C0YTH(Fragment f) {
        super(f);
        Intrinsics.checkNotNullParameter(f, "f");
        PlaySpeedMode.Companion.getClass();
        this.i = C1CVL.LIZIZ(1.0f);
        this.f2598m = new InterfaceC1324110kS6() { // from class: X.0Y1I
            @Override // X.InterfaceC1324110kS6
            public final void Ii(C20140813kZ c20140813kZ, C20140813kZ c20140813kZ2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJJZZIII(boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLJ(float f2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLLLLL(float f2, int i) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void O0(BarrageMaskData barrageMaskData) {
            }

            @Override // X.InterfaceC1689750txq
            public final void X0() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // X.InterfaceC1689750txq
            public final void j1() {
            }

            @Override // X.InterfaceC1324110kS6
            public final void jo(String str, PlayerFirstFrameEvent playerFirstFrameEvent, boolean z) {
            }

            @Override // X.InterfaceC1689750txq
            public final void jr(int i, long j) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
            }

            @Override // X.InterfaceC1324110kS6, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayStop() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreRenderReady(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPrepared() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreparing() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onReplay() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f2) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f2) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
                OnUIPlayListener.CC.$default$onPlaying(this, str);
                C0YTH c0yth = this.a;
                c0yth.f0(c0yth.i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                String aid;
                Aweme aweme;
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
                C0Y1J c0y1j = this.a.j;
                if (c0y1j != null && (aweme = c0y1j.LIZ) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(str, aid)) {
                    C0YTH c0yth = this.a;
                    c0yth.e0(c0yth.i, PlaySpeedMode.P100);
                }
            }
        };
    }

    public final void f0(PlaySpeedMode playSpeedMode) {
        ListenAwemeFragmentVM listenAwemeFragmentVMU;
        C20140813kZ c20140813kZYk1;
        Aweme aweme;
        if (playSpeedMode != PlaySpeedMode.P100 && (listenAwemeFragmentVMU = U()) != null && (c20140813kZYk1 = listenAwemeFragmentVMU.Yk1()) != null && (aweme = c20140813kZYk1.getAweme()) != null) {
            this.j = new C0Y1J(aweme, playSpeedMode, System.currentTimeMillis());
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void a0(RefreshParam refreshParam) {
        Float fValueOf;
        ListenAwemeNewPlayer listenAwemeNewPlayer;
        Float fValueOf2 = null;
        if (refreshParam != null) {
            fValueOf = Float.valueOf(refreshParam.d);
        } else {
            fValueOf = null;
        }
        if (!Intrinsics.areEqual(fValueOf, d0().getSpeedValue())) {
            if (refreshParam != null) {
                fValueOf2 = Float.valueOf(refreshParam.d);
            }
            if (!Intrinsics.areEqual(fValueOf2, 0.0f) && refreshParam != null) {
                float f = refreshParam.d;
                ListenAwemeNewPlayer.LJJIJIIJIL.getClass();
                if (C20202513uW.LIZ()) {
                    C1400400mR9 c1400400mR9Y = Y();
                    if (c1400400mR9Y != null && (listenAwemeNewPlayer = c1400400mR9Y.a) != null) {
                        listenAwemeNewPlayer.LJIJ(f);
                    }
                    i0();
                }
                refreshParam.d = 0.0f;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(C20140813kZ c20140813kZ) {
        this.l = (DuxTextView) getQuery().find(R.id.n5o).viewNullable();
        this.k = (DuxImageView) getQuery().find(R.id.n5n).viewNullable();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS58S0100000_21(this, 62));
        DuxTextView duxTextView = this.l;
        if (duxTextView != null) {
            duxTextView.setText(d0().getTips());
        }
        DuxTextView duxTextView2 = this.l;
        if (duxTextView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("倍速按钮，当前");
            sb.append(d0().getSpeedValue());
            sb.append("倍速");
            duxTextView2.setContentDescription(StringBuilderCache.release(sb));
        }
        DuxImageView duxImageView = this.k;
        if (duxImageView != null) {
            duxImageView.setImageResource(d0().getResId());
        }
        DuxImageView duxImageView2 = this.k;
        if (duxImageView2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("倍速按钮，当前");
            sb2.append(d0().getSpeedValue());
            sb2.append("倍速");
            duxImageView2.setContentDescription(StringBuilderCache.release(sb2));
        }
    }

    public final void e0(PlaySpeedMode mode, PlaySpeedMode playSpeedMode) {
        C0Y1J c0y1j = this.j;
        if (c0y1j != null && mode == c0y1j.LIZIZ) {
            ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
            if (listenAwemeFragmentVMU != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - c0y1j.LIZJ;
                if (jCurrentTimeMillis > 100) {
                    Aweme aweme = c0y1j.LIZ;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(mode, "mode");
                    String strValueOf = String.valueOf(mode.getSpeedValue());
                    EventMapBuilder eventMapBuilderLJIIIZ = C20139813kP.LJIIIZ(listenAwemeFragmentVMU, aweme);
                    eventMapBuilderLJIIIZ.appendParam("to_status", strValueOf);
                    eventMapBuilderLJIIIZ.appendParam("duration", jCurrentTimeMillis);
                    eventMapBuilderLJIIIZ.appendParam("enter_method", "listen_video");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("speed_mode_play_time", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "speedModePlayTimeEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/listen/player/PlaySpeedMode;J)V", ProfileManager.VERSION);
                }
            }
            this.j = null;
        }
        f0(playSpeedMode);
    }
}
