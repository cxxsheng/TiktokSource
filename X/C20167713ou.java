package X;

import android.view.Surface;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feedliveshare.player.FeedShareVideoPlayerManager$getVoiceTraitListener$1;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.model.PlayConfig;
import com.ss.android.ugc.aweme.video.resolution.ResolutionWrapper;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.13ou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20167713ou implements OnUIPlayListener {
    public Surface a;
    public final List<OnUIPlayListener> b;
    public volatile String c;
    public int d;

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
    public final /* synthetic */ void onBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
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
    public final /* synthetic */ void onPlayPrepare(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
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
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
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

    public final IPlayerManager LIZIZ() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        IPlayerManager iPlayerManager = C1681600tkh.LIZ;
        if (iPlayerManager != null && iPlayerManager.getOnUIPlayListener() == null) {
            iPlayerManager.setOnUIPlayListener(this);
        }
        return iPlayerManager;
    }

    public C20167713ou() {
        if (LIZIZ() != null) {
            LIZIZ().setOnUIPlayListener(this);
        }
        this.b = new ArrayList();
    }

    public final void LJ() {
        if (LIZIZ() != null) {
            LIZIZ().stopPlay();
            this.c = "";
        }
    }

    public final void LJFF() {
        if (this.a != null && LIZIZ() != null) {
            LIZIZ().stopSamplePlayProgress();
        }
    }

    public final void LJI() {
        if (this.a != null && LIZIZ() != null) {
            LIZIZ().LJIIIZ();
        }
    }

    public final void LIZ(OnUIPlayListener onUIPlayListener) {
        synchronized (this) {
            if (!((ArrayList) this.b).contains(onUIPlayListener) && ((ArrayList) this.b).add(onUIPlayListener)) {
                this.d++;
            }
        }
    }

    public final void LIZJ(OnUIPlayListener onUIPlayListener) {
        synchronized (this) {
            if (((ArrayList) this.b).remove(onUIPlayListener)) {
                this.d--;
            }
        }
    }

    public final void LJIIJ(Video video) {
        if (this.a != null && LIZIZ() != null) {
            LIZIZ().setSurface(this.a);
            LIZIZ().LLFZ(video, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        synchronized (this) {
            ((ArrayList) this.b).size();
            for (int i = 0; i < this.d; i++) {
                if (((ArrayList) this.b).get(i) != null) {
                    ((OnUIPlayListener) ((ArrayList) this.b).get(i)).onBuffering(z);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
        synchronized (this) {
            ((ArrayList) this.b).size();
            for (int i = 0; i < this.d; i++) {
                if (((ArrayList) this.b).get(i) != null) {
                    ((OnUIPlayListener) ((ArrayList) this.b).get(i)).onDecoderBuffering(z);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        synchronized (this) {
            ((ArrayList) this.b).size();
            for (int i = 0; i < this.d; i++) {
                if (((ArrayList) this.b).get(i) != null) {
                    ((OnUIPlayListener) ((ArrayList) this.b).get(i)).onPausePlay(str);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        synchronized (this) {
            ((ArrayList) this.b).size();
            for (int i = 0; i < this.d; i++) {
                if (((ArrayList) this.b).get(i) != null) {
                    ((OnUIPlayListener) ((ArrayList) this.b).get(i)).onPlayCompleted(str);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        synchronized (this) {
            ((ArrayList) this.b).size();
            for (int i = 0; i < this.d; i++) {
                if (((ArrayList) this.b).get(i) != null) {
                    ((OnUIPlayListener) ((ArrayList) this.b).get(i)).onPlayCompletedFirstTime(str);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        synchronized (this) {
            ((ArrayList) this.b).size();
            for (int i = 0; i < this.d; i++) {
                if (((ArrayList) this.b).get(i) != null) {
                    ((OnUIPlayListener) ((ArrayList) this.b).get(i)).onPlayFailed(mediaError);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
        synchronized (this) {
            ((ArrayList) this.b).size();
            for (int i = 0; i < this.d; i++) {
                if (((ArrayList) this.b).get(i) != null) {
                    ((OnUIPlayListener) ((ArrayList) this.b).get(i)).onPreparePlay(str);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        synchronized (this) {
            ((ArrayList) this.b).size();
            for (int i = 0; i < this.d; i++) {
                if (((ArrayList) this.b).get(i) != null) {
                    ((OnUIPlayListener) ((ArrayList) this.b).get(i)).onRenderFirstFrame(playerFirstFrameEvent);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        synchronized (this) {
            ((ArrayList) this.b).size();
            for (int i = 0; i < this.d; i++) {
                if (((ArrayList) this.b).get(i) != null) {
                    ((OnUIPlayListener) ((ArrayList) this.b).get(i)).onResumePlay(str);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(MediaError mediaError) {
        synchronized (this) {
            ((ArrayList) this.b).size();
            for (int i = 0; i < this.d; i++) {
                if (((ArrayList) this.b).get(i) != null) {
                    ((OnUIPlayListener) ((ArrayList) this.b).get(i)).onRetryOnError(mediaError);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
        synchronized (this) {
            ((ArrayList) this.b).size();
            for (int i = 0; i < this.d; i++) {
                if (((ArrayList) this.b).get(i) != null) {
                    ((OnUIPlayListener) ((ArrayList) this.b).get(i)).onPlayProgressChange(f);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        synchronized (this) {
            ((ArrayList) this.b).size();
            for (int i = 0; i < this.d; i++) {
                if (((ArrayList) this.b).get(i) != null) {
                    ((OnUIPlayListener) ((ArrayList) this.b).get(i)).onRenderFirstFrame(str, playerFirstFrameEvent);
                }
            }
            if (LIZIZ() != null) {
                LIZIZ().startSamplePlayProgress();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        synchronized (this) {
            ((ArrayList) this.b).size();
            for (int i = 0; i < this.d; i++) {
                if (((ArrayList) this.b).get(i) != null) {
                    ((OnUIPlayListener) ((ArrayList) this.b).get(i)).onPlayProgressChange(str, j, j2);
                }
            }
        }
    }

    public final void LJII(Video video, String str, Boolean bool, int i) {
        long jLJIILJJIL;
        FeedShareVideoPlayerManager$getVoiceTraitListener$1 feedShareVideoPlayerManager$getVoiceTraitListener$1;
        InterfaceC20045313Om<Long, Long> interfaceC20045313Om;
        if (LIZIZ() == null) {
            return;
        }
        if (this.a != null) {
            LIZIZ().setSurface(this.a);
        }
        LIZIZ().setSurface(this.a);
        PlayConfig playConfigLIZ = C1674090tYa.LIZ();
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        if (AnonymousClass1477.f4144t != null) {
            feedShareVideoPlayerManager$getVoiceTraitListener$1 = new FeedShareVideoPlayerManager$getVoiceTraitListener$1();
            jLJIILJJIL = AnonymousClass1477.f4144t.LJIILJJIL();
        } else {
            jLJIILJJIL = -1;
            feedShareVideoPlayerManager$getVoiceTraitListener$1 = null;
        }
        if (anonymousClass1477.LIZIZ()) {
            playConfigLIZ.LJII = true;
            playConfigLIZ.LJIIIZ = feedShareVideoPlayerManager$getVoiceTraitListener$1;
            playConfigLIZ.LIZIZ = false;
        } else if (jLJIILJJIL > 0) {
            playConfigLIZ.LJII = true;
            playConfigLIZ.LJIIIIZZ = jLJIILJJIL;
            final AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
            if (anonymousClass1478 != null) {
                interfaceC20045313Om = new InterfaceC20045313Om() { // from class: X.13ov
                    @Override // X.InterfaceC20045313Om
                    public final Object apply(Object obj) {
                        return Long.valueOf(anonymousClass1478.LJIILJJIL());
                    }
                };
            } else {
                interfaceC20045313Om = new InterfaceC20045313Om() { // from class: X.13ox
                    @Override // X.InterfaceC20045313Om
                    public final Object apply(Object obj) {
                        return null;
                    }
                };
            }
            playConfigLIZ.LJIIJ = interfaceC20045313Om;
            playConfigLIZ.LIZIZ = false;
        }
        LIZIZ().LJLJJLL(new C20077613aN(video, ResolutionWrapper.Standard, i, playConfigLIZ, bool.booleanValue()));
        this.c = str;
    }
}
