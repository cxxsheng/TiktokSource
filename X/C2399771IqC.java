package X;

import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1IqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2399771IqC implements OnUIPlayListener, InterfaceC20089613cJ {
    public static final C2399771IqC a = new C2399771IqC();
    public static final List<InterfaceC1674070tYY> b = new ArrayList();
    public static OnUIPlayListener c;
    public static Function1<? super String, Unit> d;
    public static boolean e;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final OnUIPlayListener getWrapperedListener() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedTimeMs(String str, long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onBuffering(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onDecoderBuffering(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onFrameAboutToBeRendered(int i, long j, long j2, Map<Integer, String> map) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onPlayProgressChange(float f) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSpeedChanged(String str, float f) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
    }

    @Override // X.InterfaceC20089613cJ
    public final boolean Oa() {
        return e;
    }

    @Override // X.InterfaceC20089613cJ
    public final void OT(OnUIPlayListener onUIPlayListener) {
        c = onUIPlayListener;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(final String str) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1Iq8
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPausePlay(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(final String str) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqB
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPlayCompletedFirstTime(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(final String str) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqN
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPlayPause(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(final String str) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqO
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPlayPrepare(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepared(final String str) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqP
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPlayPrepared(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayRelease(final String str) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqQ
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPlayRelease(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreRenderSessionMissed(final String str) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqS
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPreRenderSessionMissed(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRenderFirstFrameFromResume(final String str) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqU
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onRenderFirstFrameFromResume(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRenderReady(final PlayerEvent playerEvent) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqK
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onRenderReady(playerEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRetryOnError(final MediaError mediaError) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqM
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onRetryOnError(mediaError);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(final String str) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1Iq9
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPlayCompleted(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onPlayFailed(final MediaError mediaError) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqE
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPlayFailed(mediaError);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(final String str) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqR
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPlaying(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onPreparePlay(final String str) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqT
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPreparePlay(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRenderFirstFrame(final PlayerFirstFrameEvent playerFirstFrameEvent) {
        Function1<? super String, Unit> function1 = d;
        String id = null;
        d = null;
        if (function1 != null) {
            if (playerFirstFrameEvent != null) {
                id = playerFirstFrameEvent.getId();
            }
            function1.invoke(id);
        }
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqI
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onRenderFirstFrame(playerFirstFrameEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(final String str) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqV
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onResumePlay(str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(final String str, final int i) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqA
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPlayCompleted(str, i);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(final String str, final MediaError mediaError) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqF
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPlayFailed(str, mediaError);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(final String str, final PlayerEvent playerEvent) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqG
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPlaying(str, playerEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(final String str, final PlayerEvent playerEvent) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqH
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPreparePlay(str, playerEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(final String str, final PlayerFirstFrameEvent playerFirstFrameEvent) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqJ
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onRenderFirstFrame(str, playerFirstFrameEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(final String str, final PlayerEvent playerEvent) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqL
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onResumePlay(str, playerEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(final String str, final boolean z) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqW
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onSeekEnd(str, z);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(final String str, final JSONObject jSONObject) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1Iq6
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPlayStop(str, jSONObject);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayerInternalEvent(final String str, final int i, final JSONObject jSONObject) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1Iq7
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onPlayerInternalEvent(str, i, jSONObject);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(final String str, final int i, final float f) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1Iq5
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onSeekStart(str, i, f);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoBitrateChanged(final String str, final IResolution iResolution, final int i) {
        ((ArrayList) b).add(new InterfaceC1674070tYY() { // from class: X.1IqD
            @Override // X.InterfaceC1674070tYY
            public void onEvent(OnUIPlayListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.onVideoBitrateChanged(str, iResolution, i);
            }
        });
    }
}
