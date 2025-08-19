package X;

import android.app.Activity;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.os.Message;
import android.text.TextUtils;
import android.view.TextureView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.adapter.FlowFeedPlayerHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptPreloadExperiment;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptUseSingletonExperiment;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.Map;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* renamed from: X.0Y5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C872870Y5y extends C872880Y5z implements OnUIPlayListener {
    public final C0YWY k;
    public final PlayStatusHelper l;

    /* renamed from: m, reason: collision with root package name */
    public IPlayerManager f2510m;
    public final KeepSurfaceTextureView n;
    public final int o;
    public Aweme p;
    public boolean q;
    public int r;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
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
    public final void onDecoderBuffering(boolean z) {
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

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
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
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayRelease(String str) {
        OnUIPlayListener.CC.$default$onPlayRelease(this, str);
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
    public final /* synthetic */ void onPlaying(String str) {
        OnUIPlayListener.CC.$default$onPlaying(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreRenderSessionMissed(String str) {
        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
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
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError mediaError) {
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
    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
        OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @Override // X.C872880Y5z, com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
        super.LJ();
    }

    @Override // X.C872880Y5z, X.C0Y6K
    public final void onAttach() {
        super.onAttach();
    }

    @Override // X.C872880Y5z
    public final void LJII() {
        p pVarLJFF;
        super.LJII();
        LJIJJ();
        if (this.b != null && (pVarLJFF = LJFF()) != null) {
            pVarLJFF.LIZIZ = 0;
        }
    }

    public final void LJIJI() {
        if (this.p == null) {
            return;
        }
        QmiHandler.removeMessages2(this.g, 16);
        this.k.LJIIIIZZ();
    }

    public final boolean LJIJJLI() {
        this.k.LJIILJJIL(LJIILJJIL());
        if (FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
            this.k.LJIIIZ(this.r);
            return true;
        }
        this.k.LJIIJ();
        return true;
    }

    @Override // X.C872880Y5z, X.C0Y6K
    public final void onResume() {
        this.f = false;
        if (this.a.getContext() instanceof FragmentActivity) {
            C860410XiO.Yk1((FragmentActivity) this.a.getContext(), this.d).a = false;
        }
    }

    public final IPlayerManager LJIILJJIL() {
        IPlayerManager iPlayerManager;
        if (FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
            this.f2510m = FlowFeedPlayerHolder.instance.getFlowFeedPlayer(this.a.getContext());
        } else if (this.f2510m == null) {
            p pVarLJFF = LJFF();
            if (pVarLJFF != null && (iPlayerManager = pVarLJFF.LJI) != null) {
                this.f2510m = iPlayerManager;
            } else {
                int i = C0YVD.LIZJ;
                this.f2510m = C0LOC.LIZ.LIZ();
            }
        }
        return this.f2510m;
    }

    public final void LJIJJ() {
        if (FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
            if (FlowFeedPlayerHolder.instance.getFlowFeedPlayer(this.a.getContext()) != null) {
                if (FlowFeedPlayerHolder.instance.getFlowFeedPlayer(this.a.getContext()).LJJII() != null && this.b != null && !TextUtils.equals(FlowFeedPlayerHolder.instance.getFlowFeedPlayer(this.a.getContext()).LJJII().getSourceId(), this.b.getAid())) {
                    return;
                }
                LJIJI();
                return;
            }
            return;
        }
        LJIJI();
    }

    @Override // X.C872880Y5z, X.C0Y6K
    public final void onDetach() {
        super.onDetach();
        QmiHandler.removeMessages2(this.g, 16);
        ((C0Y6L) this.a).LJJJJLL(true);
        LJIJJ();
        this.a.stopAnimation();
        ((C0Y6L) this.a).Z1();
        if (this.f2510m != null) {
            Aweme aweme = this.b;
            if (aweme != null) {
                if (aweme.getAwemeType() == 13) {
                    C13S7.LJ(this.b.getForwardItem());
                } else if (this.b.getAwemeType() == 0) {
                    C13S7.LJ(this.b);
                }
            }
            if (!FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
                int i = C0YVD.LIZJ;
                C0LOC.LIZ.LIZIZ(this.f2510m);
            }
            this.k.LIZJ();
            this.k.LJIILJJIL(null);
            this.f2510m = null;
            this.r = 0;
            this.j = false;
        }
        LJIIL();
    }

    @Override // X.C872880Y5z, X.C0Y6K
    public final void onPause() {
        p pVarLJFF;
        if (this.q) {
            this.q = false;
            return;
        }
        if (!(this.a.getContext() instanceof FragmentActivity) || !C865590Xqk.LIZ((FragmentActivity) this.a.getContext(), this.d).a) {
            super.onPause();
        }
        if (LJI() || (this.b != null && (pVarLJFF = LJFF()) != null && pVarLJFF.LIZJ.LIZ(256))) {
            this.a.stopAnimation();
            return;
        }
        LJIJI();
        if (!FlowFeedPlayOptPreloadExperiment.LIZ()) {
            C13J7.LIZ().cancelAll();
        }
    }

    public final void LJIIZILJ() {
        C0YWY c0ywy = this.k;
        if (c0ywy.LJI == null) {
            c0ywy.LJIILJJIL(LJIILJJIL());
        }
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            DmtToast.makeNegativeToast(this.a.getContext(), R.string.network_unavailable).show();
            return;
        }
        if (!this.f && this.b != null && this.p.getVideo() != null) {
            int i = this.l.LIZ;
            if (i != 2 && i != 1) {
                if ((i != 3 && i != 0) || this.p.getVideo().getProperPlayAddr() == null) {
                    return;
                }
                FollowStatisticsServiceImpl.LJJI().LJIIJJI(this.b);
                ((C0Y6L) this.a).LJJLJLI(0);
                this.p.getVideo().setRationAndSourceId(this.b.getAid());
                this.k.LJIILJJIL(LJIILJJIL());
                this.k.LJIIJ();
                if (LJFF() != null) {
                    LJFF().LIZIZ = 4;
                    return;
                }
                return;
            }
            FollowStatisticsServiceImpl.LJJI().LJIILLIIL(this.b, this.d);
            LJIJI();
            if (LJFF() != null) {
                LJFF().LIZIZ = 3;
            }
        }
    }

    public final boolean LJIILLIIL(String str) {
        Aweme aweme = this.b;
        if (aweme == null) {
            return false;
        }
        return TextUtils.equals(str, aweme.getAid());
    }

    @Subscribe
    public void onFollowFeedDetailEvent(C868690Xvk c868690Xvk) {
        C0Y66 c0y66 = this.a;
        if (c0y66 != null && c0y66.isActive()) {
            throw null;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        IVideoPreloadManager iVideoPreloadManagerLIZ = C13U1.LIZ();
        if (iVideoPreloadManagerLIZ != null) {
            iVideoPreloadManagerLIZ.LJJJJLI(null);
        }
    }

    @Override // X.C872880Y5z
    public final void LJIIJJI(int i) {
        QmiHandler.removeMessages2(this.g, 16);
        Message message = new Message();
        message.what = 16;
        message.obj = this.b;
        this.g.sendMessage(message);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        if (!LJIILLIIL(str)) {
            return;
        }
        ((C0Y6L) this.a).LLJJIJIIJIL(new C871930Y2i(7));
    }

    @Override // X.C872880Y5z
    public final void LJIIJ(int i) {
        super.LJIIJ(i);
        if (i != 0 && i != 1) {
            return;
        }
        QmiHandler.removeMessages2(this.g, 16);
        Message message = new Message();
        message.what = 16;
        message.obj = this.b;
        this.g.sendMessageDelayed(message, 150L);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (!LJIILLIIL(str)) {
            return;
        }
        ((C0Y6L) this.a).LLJJIJIIJIL(new C871930Y2i(6));
        LJIILIIL(0L);
        FollowStatisticsServiceImpl.LJJI().LJIJJLI(this.b, this.e, "", this.d);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        if (!LJIILLIIL(mediaError.sourceId)) {
            return;
        }
        this.a.pauseAnimation();
        ((C0Y6L) this.a).LLJJIJIIJIL(new C871930Y2i(1));
        ((C0Y6L) this.a).LJJLJLI(1);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
        if (!LJIILLIIL(str)) {
            return;
        }
        ((C0Y6L) this.a).LJJLJLI(2);
        this.l.LIZ = 1;
        ((C0Y6L) this.a).LLJJIJIIJIL(new C871930Y2i(2));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        p pVarLJFF;
        if (!LJIILLIIL(str)) {
            return;
        }
        if (this.l.LIZ != 3) {
            this.a.pauseAnimation();
            ((C0Y6L) this.a).LJJLJLI(1);
            this.l.LIZ = 3;
            ((C0Y6L) this.a).LLJJIJIIJIL(new C871930Y2i(4));
        }
        if (!LJI() && (pVarLJFF = LJFF()) != null && this.f2510m != null) {
            pVarLJFF.LJIIIZ(this.d, this.e, "");
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        int awemeType;
        if (this.f || !LJIILLIIL(playerEvent.LIZ)) {
            return;
        }
        ((C0Y6L) this.a).LJJLJLI(0);
        this.a.startAnimation();
        this.l.LIZ = 2;
        Aweme aweme = this.b;
        int i = this.o;
        String str = playerEvent.LIZ;
        if (aweme != null) {
            awemeType = aweme.getAwemeType();
        } else {
            awemeType = 0;
        }
        C2266291DgO.LIZIZ(str, i, awemeType, this.b);
        EventBusWrapper.post(new C0Y16(this.b));
        ((C0Y6L) this.a).LLJJIJIIJIL(new C871930Y2i(0, playerEvent.LIZJ));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        if (!LJIILLIIL(str)) {
            return;
        }
        ((C0Y6L) this.a).LJJJJLL(false);
        ((C0Y6L) this.a).LJJLJLI(0);
        this.a.startAnimation();
        this.l.LIZ = 2;
        ((C0Y6L) this.a).LLJJIJIIJIL(new C871930Y2i(11, this.k.LJI(), this.k.LIZLLL()));
        p pVarLJFF = LJFF();
        if (pVarLJFF != null) {
            pVarLJFF.LJII();
        }
    }

    @Override // X.C872880Y5z, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Aweme aweme;
        if (message.what == 16) {
            Aweme aweme2 = (Aweme) message.obj;
            if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                ((C0Y6L) this.a).LJJLJLI(3);
                DmtToast.makeNegativeToast(this.a.getContext(), R.string.network_unavailable).show();
                return;
            }
            if (this.f || !this.a.isActive() || !this.a.M() || aweme2 == null || (aweme = this.b) == null || !TextUtils.equals(aweme.getAid(), aweme2.getAid())) {
                return;
            }
            p pVarLJFF = LJFF();
            if (pVarLJFF != null) {
                pVarLJFF.LJ();
                if (pVarLJFF.LIZJ.LIZ(ViewCompat.MEASURED_STATE_TOO_SMALL) || pVarLJFF.LIZJ.LIZ(256)) {
                    return;
                }
                if (pVarLJFF.LIZIZ == 3) {
                    LJIJJLI();
                    LJIJI();
                    ((C0Y6L) this.a).LJJLJLI(1);
                    this.l.LIZ = 3;
                    ((C0Y6L) this.a).LLJJIJIIJIL(new C871930Y2i(12, this.k.LJI(), this.k.LIZLLL()));
                    return;
                }
            } else {
                this.l.LIZ = 4;
            }
            LJIJJLI();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        Intent intent;
        if (!LJIILLIIL(playerFirstFrameEvent.getId())) {
            return;
        }
        ((C0Y6L) this.a).LJJJJLL(false);
        ((C0Y6L) this.a).LLJJIJIIJIL(new C871930Y2i(5));
        p pVarLJFF = LJFF();
        if (pVarLJFF != null) {
            String str = this.d;
            String str2 = this.e;
            if (!pVarLJFF.LJ) {
                pVarLJFF.LJ = true;
                FollowStatisticsServiceImpl.LJJI().LJIILJJIL(pVarLJFF.LIZ, str, str2, "", "");
            }
            if ((this.a.getContext() instanceof Activity) && (intent = ((Activity) this.a.getContext()).getIntent()) != null && intent.getBooleanExtra("from_notification", false)) {
                String stringExtra = intent.getStringExtra("rule_id");
                if (!TextUtils.isEmpty(stringExtra)) {
                    VideoPlayEvent videoPlayEvent = new VideoPlayEvent(0);
                    videoPlayEvent.LJLJJLL = stringExtra;
                    videoPlayEvent.post();
                }
            }
        }
        p pVarLJFF2 = LJFF();
        if (pVarLJFF2 != null) {
            pVarLJFF2.LJII();
        }
        C0YC6.LIZ();
        this.j = true;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        int i;
        if (!LJIILLIIL(str)) {
            return;
        }
        ((C0Y6L) this.a).LLJJIJIIJIL(new C871930Y2i(z));
        C0Y6L c0y6l = (C0Y6L) this.a;
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        c0y6l.LJJLJLI(i);
    }

    public final void LJIL(int i, int i2) {
        Aweme forwardItem = this.b;
        if (forwardItem == null) {
            return;
        }
        if ((forwardItem.getAwemeType() != 13 || (forwardItem = forwardItem.getForwardItem()) != null) && forwardItem.getVideo() != null) {
            C878690YSi.LIZIZ(forwardItem.getVideo().getHeight() / forwardItem.getVideo().getWidth(), i, i2, this.n);
            ((C0Y6L) this.a).LLJJL();
        }
    }

    @Override // X.C872880Y5z, X.C0Y6K
    public final void LIZ(Aweme aweme, String str, String str2) {
        super.LIZ(aweme, str, str2);
        this.p = aweme.getForwardItem();
        this.k.LJIILIIL(aweme);
        this.k.LJII = str;
        this.r = 0;
        this.j = false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        if (!LJIILLIIL(str)) {
            return;
        }
        int iLIZLLL = (int) this.k.LIZLLL();
        if (iLIZLLL <= 0) {
            iLIZLLL = this.r;
        }
        this.r = iLIZLLL;
    }

    public C872870Y5y(C872830Y5u c872830Y5u, a0 a0Var, int i) {
        C872870Y5y c872870Y5y;
        super(c872830Y5u, a0Var);
        this.l = new PlayStatusHelper();
        this.r = 0;
        KeepSurfaceTextureView keepSurfaceTextureView = c872830Y5u.P0;
        this.n = keepSurfaceTextureView;
        if (FlowFeedPlayOptUseSingletonExperiment.LIZ()) {
            c872870Y5y = null;
        } else {
            c872870Y5y = this;
        }
        this.k = new C0YWY(keepSurfaceTextureView, c872870Y5y);
        this.o = i;
        keepSurfaceTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0Y61
            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                C872870Y5y c872870Y5y2 = this.a;
                ((C0Y6L) c872870Y5y2.a).LJJJJLL(true);
                EventBusWrapper.unregister(c872870Y5y2);
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
                this.a.LJIL(i2, i3);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
                C872870Y5y c872870Y5y2 = this.a;
                if (c872870Y5y2.a.isActive()) {
                    c872870Y5y2.c.LJIJI(c872870Y5y2.i);
                    c872870Y5y2.c.LJII();
                }
                c872870Y5y2.LJIL(i2, i3);
                EventBusWrapper.register(c872870Y5y2);
            }
        });
    }
}
