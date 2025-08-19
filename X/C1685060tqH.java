package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayBaseProvider;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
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

/* renamed from: X.0tqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685060tqH extends DPlayBaseProvider implements InterfaceC1685730trM, InterfaceC1689750txq {
    public InterfaceC1685070tqI k;
    public long l;

    @Override // X.InterfaceC1689750txq
    public final void LJJZZIII(boolean z) {
    }

    @Override // X.InterfaceC1689750txq
    public final void LJLLJ(float f) {
    }

    @Override // X.InterfaceC1689750txq
    public final void LJLLLLLL(float f, int i) {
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
    public final /* synthetic */ void onPausePlay(String str) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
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
    public final /* synthetic */ void onPlaying(String str) {
        OnUIPlayListener.CC.$default$onPlaying(this, str);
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

    @Override // X.InterfaceC1689750txq
    public final void LJIJ() {
        LJJLIIIJJI();
    }

    @Override // X.AbstractC1685700trJ, X.InterfaceC1685720trL
    public final void LJJLIIJ() {
        LJJIFFI();
    }

    @Override // X.InterfaceC1689750txq
    public final void onResume() {
        LJJLIIIJILLIZJL();
    }

    @Override // X.AbstractC1685700trJ, X.InterfaceC1685720trL
    public final void LJJIFFI() {
        LJJLIIIJJI();
        this.k = null;
        this.l = 0L;
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayCompleted() {
        InterfaceC1689670txi interfaceC1689670txiLJJJLIIL = LJJJLIIL();
        if (interfaceC1689670txiLJJJLIIL != null && interfaceC1689670txiLJJJLIIL.isLoop()) {
            return;
        }
        LJJLIIIJJI();
    }

    public final void LJJLIIIJILLIZJL() {
        if (!this.a.LJIJJLI.LIZJ) {
            return;
        }
        this.l = SystemClock.elapsedRealtime();
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTime = ");
        sb.append(this.l);
        DPlayerLogger.LJII(dClientConfig, "DPlayMobProvider", "recordStartTime", StringBuilderCache.release(sb), null, 48);
    }

    @Override // X.InterfaceC1689750txq
    public final void LJIILL() {
        InterfaceC1685070tqI interfaceC1685070tqI;
        if (this.a.LJIJJLI.LIZJ && (interfaceC1685070tqI = this.k) != null && interfaceC1685070tqI.LIZIZ()) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            Map<String, Object> mapCommonParams = interfaceC1685070tqI.commonParams();
            if (!mapCommonParams.isEmpty()) {
                for (Map.Entry<String, Object> entry : mapCommonParams.entrySet()) {
                    eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
                }
                Map<String, Object> mapOnReportVideoPlayFinishEvent = interfaceC1685070tqI.onReportVideoPlayFinishEvent();
                if (mapOnReportVideoPlayFinishEvent != null) {
                    for (Map.Entry<String, Object> entry2 : mapOnReportVideoPlayFinishEvent.entrySet()) {
                        eventMapBuilder.appendParam(entry2.getKey(), entry2.getValue());
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play_finish", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayMobProvider", "com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayMobProvider", "reportPlayFinish", "()V", "0");
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJII(this.a, "DPlayMobProvider", "reportPlayFinish", null, null, 56);
            }
        }
    }

    public final void LJJLIIIJJI() {
        InterfaceC1685070tqI interfaceC1685070tqI;
        if (this.a.LJIJJLI.LIZJ && this.l != 0 && (interfaceC1685070tqI = this.k) != null && interfaceC1685070tqI.LIZJ()) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            Map<String, Object> mapCommonParams = interfaceC1685070tqI.commonParams();
            if (!mapCommonParams.isEmpty()) {
                for (Map.Entry<String, Object> entry : mapCommonParams.entrySet()) {
                    eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.l;
                this.l = 0L;
                eventMapBuilder.appendParam("duration", String.valueOf(jElapsedRealtime));
                Map<String, Object> mapOnReportVideoPlayTimeEvent = interfaceC1685070tqI.onReportVideoPlayTimeEvent();
                if (mapOnReportVideoPlayTimeEvent != null) {
                    for (Map.Entry<String, Object> entry2 : mapOnReportVideoPlayTimeEvent.entrySet()) {
                        eventMapBuilder.appendParam(entry2.getKey(), entry2.getValue());
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("play_time", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayMobProvider", "com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayMobProvider", "reportPlayTime", "()V", "0");
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJII(this.a, "DPlayMobProvider", "reportPlayTime", "duration = " + jElapsedRealtime, null, 48);
            }
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
        InterfaceC1685070tqI interfaceC1685070tqI;
        LJJLIIIJILLIZJL();
        if (this.a.LJIJJLI.LIZJ && (interfaceC1685070tqI = this.k) != null && interfaceC1685070tqI.LIZ()) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            Map<String, Object> mapCommonParams = interfaceC1685070tqI.commonParams();
            if (!mapCommonParams.isEmpty()) {
                for (Map.Entry<String, Object> entry : mapCommonParams.entrySet()) {
                    eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
                }
                Map<String, Object> mapOnReportVideoPlayEvent = interfaceC1685070tqI.onReportVideoPlayEvent();
                if (mapOnReportVideoPlayEvent != null) {
                    for (Map.Entry<String, Object> entry2 : mapOnReportVideoPlayEvent.entrySet()) {
                        eventMapBuilder.appendParam(entry2.getKey(), entry2.getValue());
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayMobProvider", "com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayMobProvider", "reportPlay", "()V", "0");
                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                DPlayerLogger.LJII(this.a, "DPlayMobProvider", "reportPlay", null, null, 56);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1685060tqH(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
    }

    @Override // X.InterfaceC1685730trM
    public final void LJJLIIIJLLLLLLLZ(InterfaceC1685070tqI provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.k = provider;
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("provider = ");
        sb.append(C878700YSj.LIZIZ(provider.getClass()));
        DPlayerLogger.LJII(dClientConfig, "DPlayMobProvider", "setParamsProvider", StringBuilderCache.release(sb), null, 48);
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        InterfaceC1685070tqI interfaceC1685070tqI;
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (newState == DPlayerState.STATE_PAUSED) {
            if (this.a.LJIJJLI.LIZJ && (interfaceC1685070tqI = this.k) != null && interfaceC1685070tqI.LJ()) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                Map<String, Object> mapCommonParams = interfaceC1685070tqI.commonParams();
                if (!mapCommonParams.isEmpty()) {
                    for (Map.Entry<String, Object> entry : mapCommonParams.entrySet()) {
                        eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
                    }
                    interfaceC1685070tqI.LIZLLL();
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play_pause", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayMobProvider", "com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayMobProvider", "reportPause", "()V", "0");
                    DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                    DPlayerLogger.LJII(this.a, "DPlayMobProvider", "reportPause", null, null, 56);
                }
            }
            LJJLIIIJJI();
        }
    }
}
