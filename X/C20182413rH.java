package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.MediaPlayMob;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayFinishEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayTimeEvent;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13rH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20182413rH extends MediaPlayMob implements InterfaceC20176413qJ {
    public final AbstractC20184013rX b;
    public final C20182513rI c;
    public final boolean d;
    public final Lazy e;

    @Override // X.InterfaceC20176413qJ
    public final void LJJLJLI(int i) {
    }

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

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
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
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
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

    @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "use onPlayPrepare")
    public final void onPreparePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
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
    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
        OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // X.InterfaceC20176413qJ, X.InterfaceC20176913qO
    public final void onSurfaceAvailable(int i, int i2) {
    }

    @Override // X.InterfaceC20176413qJ, X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.MediaPlayMob
    public final boolean LIZIZ() {
        return this.d;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.MediaPlayMob
    public final AbstractC20184113rY getDataProvider() {
        return this.b;
    }

    public final InterfaceC20182613rJ LJ() {
        return (InterfaceC20182613rJ) this.e.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.MediaPlayMob, X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
    public final void releaseMedia() {
        super.releaseMedia();
        LJ().release();
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
    public final void LJJLIIIJLJLI() {
        LJ().setAweme(LIZ());
        LJ().LIZLLL();
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.MediaPlayMob
    public final void LIZJ() {
        Aweme awemeLIZ;
        InterfaceC20182813rL interfaceC20182813rLLJFF = this.b.LJFF();
        if (interfaceC20182813rLLJFF == null) {
            return;
        }
        long jLIZLLL = interfaceC20182813rLLJFF.LIZLLL();
        if (jLIZLLL <= -1) {
            jLIZLLL = this.b.LJIILIIL;
        }
        interfaceC20182813rLLJFF.LIZ();
        this.b.LJIILIIL = -1L;
        if (jLIZLLL < 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - jLIZLLL;
        if (jCurrentTimeMillis > 0 && (awemeLIZ = LIZ()) != null) {
            VideoPlayTimeEvent videoPlayTimeEvent = new VideoPlayTimeEvent();
            for (String str : ((LinkedHashMap) this.c.LIZLLL).keySet()) {
                videoPlayTimeEvent.LIZLLL(str, (String) ((LinkedHashMap) this.c.LIZLLL).get(str));
            }
            videoPlayTimeEvent.LJJJJL(awemeLIZ);
            C20182513rI c20182513rI = this.c;
            videoPlayTimeEvent.LIZJ = c20182513rI.LIZIZ;
            videoPlayTimeEvent.LIZLLL = c20182513rI.LIZJ;
            videoPlayTimeEvent.LJJLIIIJ = awemeLIZ.getRequestId();
            videoPlayTimeEvent.LLIIL = awemeLIZ.getRequestId();
            videoPlayTimeEvent.LJJJLIIL = jCurrentTimeMillis;
            videoPlayTimeEvent.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        LIZJ();
    }

    @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        AbstractC20184013rX abstractC20184013rX = this.b;
        abstractC20184013rX.LJIILIIL = -1L;
        InterfaceC20182813rL interfaceC20182813rLLJFF = abstractC20184013rX.LJFF();
        if (interfaceC20182813rLLJFF != null) {
            interfaceC20182813rLLJFF.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        ISimPlayer iSimPlayerLLIIJLIL;
        InterfaceC20182613rJ interfaceC20182613rJLJ = LJ();
        IPlayerManager iPlayerManager = this.b.LJIIL;
        if (iPlayerManager != null) {
            iSimPlayerLLIIJLIL = iPlayerManager.LLIIJLIL();
        } else {
            iSimPlayerLLIIJLIL = null;
        }
        interfaceC20182613rJLJ.AP(iSimPlayerLLIIJLIL);
        LJ().onPlayPrepare(str);
    }

    @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        Aweme awemeLIZ = LIZ();
        if (awemeLIZ != null) {
            getDataProvider().getClass();
            VideoPlayFinishEvent videoPlayFinishEvent = new VideoPlayFinishEvent();
            for (String str2 : ((LinkedHashMap) this.c.LIZLLL).keySet()) {
                videoPlayFinishEvent.LIZLLL(str2, (String) ((LinkedHashMap) this.c.LIZLLL).get(str2));
            }
            videoPlayFinishEvent.LJJJJJL(this.c.LIZ, awemeLIZ);
            videoPlayFinishEvent.LIZJ = this.c.LIZIZ;
            videoPlayFinishEvent.LJLJJLL = awemeLIZ.getRequestId();
            videoPlayFinishEvent.LJJJZ = this.c.LIZJ;
            videoPlayFinishEvent.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        LJ().onBuffering(str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        LJ().onDecoderBuffering(str, z);
    }

    public C20182413rH(AbstractC20184013rX dataProvider, C20182513rI mobParam) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        this.b = dataProvider;
        this.c = mobParam;
        this.d = false;
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS871S0100000_40(this, 46));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        int awemeType;
        int i = this.c.LIZ;
        Aweme awemeLIZ = LIZ();
        if (awemeLIZ != null) {
            awemeType = awemeLIZ.getAwemeType();
        } else {
            awemeType = 0;
        }
        C2266291DgO.LIZ(i, str, awemeType, LIZ(), null, (IBDNetworkTagContextProvider) this.a.getValue());
        Aweme awemeLIZ2 = LIZ();
        if (awemeLIZ2 != null) {
            getDataProvider().getClass();
            getDataProvider().getClass();
            VideoPlayEvent videoPlayEvent = new VideoPlayEvent();
            for (String str2 : ((LinkedHashMap) this.c.LIZLLL).keySet()) {
                videoPlayEvent.LIZLLL(str2, (String) ((LinkedHashMap) this.c.LIZLLL).get(str2));
            }
            videoPlayEvent.LJJJJJL(this.c.LIZ, awemeLIZ2);
            videoPlayEvent.LIZJ = this.c.LIZIZ;
            videoPlayEvent.LJJIJL = awemeLIZ2.getRequestId();
            videoPlayEvent.LJJLJ = this.c.LIZJ;
            videoPlayEvent.post();
        }
        AbstractC20184013rX abstractC20184013rX = this.b;
        abstractC20184013rX.LJIILIIL = -1L;
        InterfaceC20182813rL interfaceC20182813rLLJFF = abstractC20184013rX.LJFF();
        if (interfaceC20182813rLLJFF != null) {
            interfaceC20182813rLLJFF.LIZ();
            interfaceC20182813rLLJFF.LIZIZ();
        }
        LJ().onRenderFirstFrame(str, playerFirstFrameEvent);
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }
}
