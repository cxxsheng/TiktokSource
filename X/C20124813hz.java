package X;

import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.13hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20124813hz extends C1678230tfG<OnUIPlayListener> implements OnUIPlayListener {
    public OnUIPlayListener getWrapperedListener() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(final String str) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iB
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayPause(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(final String str) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iI
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayPrepare(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepared(final String str) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iV
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayPrepared(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayRelease(final String str) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iP
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayRelease(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreRenderSessionMissed(final String str) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iX
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPreRenderSessionMissed(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrameFromResume(final String str) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iG
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onRenderFirstFrameFromResume(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(final PlayerEvent playerEvent) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13Dx
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onRenderReady(playerEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(final String str) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iL
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPausePlay(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(final String str) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iD
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayCompleted(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(final String str) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iZ
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayCompletedFirstTime(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(final float f) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13i1
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayProgressChange(f);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(final String str) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iF
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlaying(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(final String str) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iS
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPreparePlay(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(final PlayerFirstFrameEvent playerFirstFrameEvent) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13i4
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onRenderFirstFrame(playerFirstFrameEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(final String str) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iY
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onResumePlay(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(final MediaError mediaError) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13i3
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onRetryOnError(mediaError);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(final boolean z) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iU
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onBuffering(z);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(final boolean z) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iJ
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onDecoderBuffering(z);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(final MediaError mediaError) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13i2
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayFailed(mediaError);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(final String str) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iT
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayStop(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedTimeMs(final String str, final long j) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iE
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onBufferedTimeMs(str, j);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(final String str, final boolean z) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iN
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onBuffering(str, z);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(final String str, final boolean z) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iW
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onCompleteLoaded(str, z);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(final String str, final boolean z) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iQ
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onDecoderBuffering(str, z);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onMaskInfoCallback(final String str, final BarrageMaskData barrageMaskData) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13cr
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onMaskInfoCallback(str, barrageMaskData);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(final String str, final PlayerEvent playerEvent) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13hx
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPausePlay(str, playerEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(final String str, final int i) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iH
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayCompleted(str, i);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(final String str, final PlayerEvent playerEvent) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13co
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayCompletedFirstTime(str, playerEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(final String str, final MediaError mediaError) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iA
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayFailed(str, mediaError);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(final String str, final boolean z) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iC
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayStop(str, z);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(final String str, final PlayerEvent playerEvent) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13hv
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlaying(str, playerEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(final String str, final PlayerEvent playerEvent) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13i7
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPreparePlay(str, playerEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(final String str, final PlayerFirstFrameEvent playerFirstFrameEvent) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13i5
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onRenderFirstFrame(str, playerFirstFrameEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(final String str, final PlayerEvent playerEvent) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13hw
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onResumePlay(str, playerEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(final String str, final MediaError mediaError) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13hy
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onRetryOnError(str, mediaError);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(final String str, final boolean z) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iK
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onSeekEnd(str, z);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSpeedChanged(final String str, final float f) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13cq
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onSpeedChanged(str, f);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(final String str, final JSONObject jSONObject) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13i9
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayStop(str, jSONObject);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedPercent(final String str, final long j, final int i) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iR
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onBufferedPercent(str, j, i);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onManualResolutionChanged(final String str, final ManualResolution manualResolution, final int i) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13cn
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onManualResolutionChanged(str, manualResolution, i);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(final String str, final long j, final long j2) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iO
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayProgressChange(str, j, j2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayerInternalEvent(final String str, final int i, final JSONObject jSONObject) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13i6
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayerInternalEvent(str, i, jSONObject);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(final String str, final int i, final float f) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13i0
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onSeekStart(str, i, f);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoBitrateChanged(final String str, final IResolution iResolution, final int i) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13i8
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onVideoBitrateChanged(str, iResolution, i);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoSizeChanged(final String str, final int i, final int i2) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13iM
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onVideoSizeChanged(str, i, i2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(final String str, final boolean z, final PlayerEvent playerEvent) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13cs
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onBuffering(str, z, playerEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(final String str, final boolean z, final PlayerEvent playerEvent) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13cp
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onDecoderBuffering(str, z, playerEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(final String str, final MediaError mediaError, final PlayerEvent playerEvent) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13cb
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayFailed(str, mediaError, playerEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(final String str, final JSONObject jSONObject, final PlayerEvent playerEvent) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.13cc
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayStop(str, jSONObject, playerEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onFrameAboutToBeRendered(final int i, final long j, final long j2, final Map<Integer, String> map) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.0txu
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onFrameAboutToBeRendered(i, j, j2, map);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(final String str, final long j, final long j2, final boolean z) {
        LIZIZ(new InterfaceC791210Uu4() { // from class: X.0txy
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                ((OnUIPlayListener) obj).onPlayProgressChange(str, j, j2, z);
            }
        });
    }
}
