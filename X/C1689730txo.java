package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayBaseProvider;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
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

/* renamed from: X.0txo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689730txo extends DPlayBaseProvider implements InterfaceC1689550txW, OnUIPlayListener, OnPreRenderListener {
    public final C1689740txp k;

    @Override // X.InterfaceC1689550txW
    public final C1689730txo LJLIIL() {
        return this;
    }

    @Override // X.InterfaceC1689550txW
    public final C1689730txo LJLLLL() {
        return this;
    }

    @Override // X.InterfaceC1689550txW
    public final OnUIPlayListener getOnUIPlayListener() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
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
    public final /* synthetic */ void onPausePlay(String str) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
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
    public final /* synthetic */ void onPlayStop(String str) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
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
    public final /* synthetic */ void onPreparePlay(String str) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // X.AbstractC1685700trJ, X.InterfaceC1685720trL
    public final void LJJLIIJ() {
        LJJIFFI();
    }

    @Override // X.AbstractC1685700trJ, X.InterfaceC1685720trL
    public final void LJJIFFI() {
        C1689740txp c1689740txp = this.k;
        c1689740txp.a.clear();
        c1689740txp.b.clear();
        if (Intrinsics.areEqual(LJJJLZIJ().getOnUIPlayListener(), this)) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DClientConfig dClientConfig = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("listener = ");
            sb.append((String) null);
            DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "setSimPlayerOnUIPlayListener", StringBuilderCache.release(sb), null, 48);
            LJJJLZIJ().setOnUIPlayListener(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
        this.k.onPlayProgressChange(f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        this.k.onRenderReady(playerEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1689730txo(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.k = new C1689740txp();
    }

    @Override // X.InterfaceC1689550txW
    public final void LLIIZ(InterfaceC1689750txq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJLZ(listener);
        LJJJLZIJ().setOnUIPlayListener(this);
    }

    @Override // X.InterfaceC1689550txW
    public final void LLJIJIL(InterfaceC1689750txq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1689740txp c1689740txp = this.k;
        c1689740txp.getClass();
        c1689740txp.a.remove(listener);
    }

    @Override // X.InterfaceC1689550txW
    public final void LJJJJLL(OnPreRenderListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1689740txp c1689740txp = this.k;
        c1689740txp.getClass();
        if (!c1689740txp.b.contains(listener)) {
            c1689740txp.b.add(listener);
        }
    }

    @Override // X.InterfaceC1689550txW
    public final void LJL(C2399981IqX listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LLJIJIL(listener);
        LJJJLZIJ().setOnUIPlayListener(null);
    }

    @Override // X.InterfaceC1689550txW
    public final void LJLZ(InterfaceC1689750txq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1689740txp c1689740txp = this.k;
        c1689740txp.getClass();
        if (!c1689740txp.a.contains(listener)) {
            c1689740txp.a.add(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onPlayPause", StringBuilderCache.release(sb), null, 48);
        LJJJJIZL().LJJJJLI();
        this.k.j1();
        this.k.onPlayPause(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepared(String str) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onPlayPrepared", StringBuilderCache.release(sb), null, 48);
        this.k.onPlayPrepared(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayRelease(String str) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onPlayRelease", StringBuilderCache.release(sb), null, 48);
        this.k.onPlayRelease(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
    public final void onPreRenderReady(String str) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJII(dClientConfig, "DPlayListenerProvider", "onPreRenderReady", StringBuilderCache.release(sb), null, 48);
        LJJJJIZL().LJJIJ();
        this.k.onPreRenderReady(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreRenderSessionMissed(String str) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onPreRenderSessionMissed", StringBuilderCache.release(sb), null, 48);
        this.k.onPreRenderSessionMissed(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrameFromResume(String str) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onRenderFirstFrameFromResume", StringBuilderCache.release(sb), null, 48);
        this.k.onRenderFirstFrameFromResume(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onPlayPrepare", StringBuilderCache.release(sb), null, 48);
        if (LJJJJIZL().LJLJL()) {
            DClientConfig dClientConfig2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("intercept, sourceId=");
            sb2.append(str);
            DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayListenerProvider", "onPlayPrepare", StringBuilderCache.release(sb2), null, 48);
            return;
        }
        this.k.onPrepared();
        this.k.onPlayPrepare(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedTimeMs(String str, long j) {
        this.k.onBufferedTimeMs(str, j);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str, PlayerEvent playerEvent) {
        this.k.onPlaying(str);
        this.k.onPlaying(str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        sb.append(", isDash= ");
        sb.append(z);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onCompleteLoaded", StringBuilderCache.release(sb), null, 48);
        this.k.onCompleteLoaded(str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onMaskInfoCallback", StringBuilderCache.release(sb), null, 48);
        this.k.O0(barrageMaskData);
        this.k.onMaskInfoCallback(str, barrageMaskData);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError mediaError) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onRetryOnError", StringBuilderCache.release(sb), null, 48);
        this.k.onRetryOnError(str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSpeedChanged(String str, float f) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        sb.append(", speed=");
        sb.append(f);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onSpeedChanged", StringBuilderCache.release(sb), null, 48);
        this.k.LJLLJ(f);
        this.k.onSpeedChanged(str, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str, PlayerEvent playerEvent) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIJ(dClientConfig, "DPlayListenerProvider", "onPausePlay", StringBuilderCache.release(sb), null, 48);
        if (LJJJJIZL().LJJJJJL()) {
            DClientConfig dClientConfig2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("intercept, sourceId=");
            sb2.append(str);
            DPlayerLogger.LJIIJ(dClientConfig2, "DPlayListenerProvider", "onPausePlay", StringBuilderCache.release(sb2), null, 48);
            return;
        }
        this.k.onPause();
        this.k.onPausePlay(str);
        this.k.onPausePlay(str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onPlayCompletedFirstTime", StringBuilderCache.release(sb), null, 48);
        if (LJJJJIZL().LJJIJL()) {
            DClientConfig dClientConfig2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("intercept, sourceId=");
            sb2.append(str);
            DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayListenerProvider", "onPlayCompletedFirstTime", StringBuilderCache.release(sb2), null, 48);
            return;
        }
        this.k.LJIILL();
        this.k.onPlayCompletedFirstTime(str);
        this.k.onPlayCompletedFirstTime(str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str, PlayerEvent playerEvent) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onPreparePlay", StringBuilderCache.release(sb), null, 48);
        if (LJJJJIZL().LJJJ()) {
            DClientConfig dClientConfig2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("intercept, sourceId=");
            sb2.append(str);
            DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayListenerProvider", "onPreparePlay", StringBuilderCache.release(sb2), null, 48);
            return;
        }
        this.k.onPreparing();
        this.k.onPreparePlay(str);
        this.k.onPreparePlay(str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIJ(dClientConfig, "DPlayListenerProvider", "onRenderFirstFrame", StringBuilderCache.release(sb), null, 48);
        if (LJJJJIZL().LLIIIJ()) {
            DClientConfig dClientConfig2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("intercept, sourceId=");
            sb2.append(str);
            DPlayerLogger.LJIIJ(dClientConfig2, "DPlayListenerProvider", "onRenderFirstFrame", StringBuilderCache.release(sb2), null, 48);
            return;
        }
        this.k.onRenderFirstFrame();
        this.k.onRenderFirstFrame(playerFirstFrameEvent);
        this.k.onRenderFirstFrame(str, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str, PlayerEvent playerEvent) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIJ(dClientConfig, "DPlayListenerProvider", "onResumePlay", StringBuilderCache.release(sb), null, 48);
        if (LJJJJIZL().LJJZZI()) {
            DClientConfig dClientConfig2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("intercept, sourceId=");
            sb2.append(str);
            DPlayerLogger.LJIIJ(dClientConfig2, "DPlayListenerProvider", "onResumePlay", StringBuilderCache.release(sb2), null, 48);
            return;
        }
        this.k.onResume();
        this.k.onResumePlay(str);
        this.k.onResumePlay(str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        sb.append(", success=");
        sb.append(z);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onSeekEnd", StringBuilderCache.release(sb), null, 48);
        if (LJJJJIZL().LJJJJ(z)) {
            DClientConfig dClientConfig2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("intercept, sourceId=");
            sb2.append(str);
            sb2.append(", success=");
            sb2.append(z);
            DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayListenerProvider", "onSeekEnd", StringBuilderCache.release(sb2), null, 48);
            return;
        }
        this.k.LJJZZIII(z);
        this.k.onSeekEnd(str, z);
    }

    public final void LJJLIIIJILLIZJL(DPlayerState old, DPlayerState dPlayerState) {
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(dPlayerState, "new");
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("old = ");
        sb.append(old.name());
        sb.append(", new = ");
        sb.append(dPlayerState.name());
        DPlayerLogger.LJII(dClientConfig, "DPlayListenerProvider", "onPlayerStateChange", StringBuilderCache.release(sb), null, 48);
        if (dPlayerState == DPlayerState.STATE_STOPPED) {
            DClientConfig dClientConfig2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("STATE_STOPPED, old = ");
            sb2.append(old.name());
            DPlayerLogger.LJII(dClientConfig2, "DPlayListenerProvider", "onPlayerStateChange", StringBuilderCache.release(sb2), null, 48);
            if (LJJJJIZL().LJZ()) {
                DClientConfig dClientConfig3 = this.a;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("interceptOnPlayStop, old = ");
                sb3.append(old.name());
                DPlayerLogger.LJII(dClientConfig3, "DPlayListenerProvider", "onPlayerStateChange", StringBuilderCache.release(sb3), null, 48);
                return;
            }
            this.k.onPlayStop();
        }
        if (LJJJJIZL().LJJJIL(dPlayerState)) {
            DClientConfig dClientConfig4 = this.a;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("intercept, old = ");
            sb4.append(old.name());
            sb4.append(", new = ");
            sb4.append(dPlayerState.name());
            DPlayerLogger.LJII(dClientConfig4, "DPlayListenerProvider", "onPlayerStateChange", StringBuilderCache.release(sb4), null, 48);
            return;
        }
        this.k.Ya(dPlayerState);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str, int i) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onPlayCompleted", StringBuilderCache.release(sb), null, 48);
        if (LJJJJIZL().LJJIL()) {
            DClientConfig dClientConfig2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("intercept, sourceId=");
            sb2.append(str);
            DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayListenerProvider", "onPlayCompleted", StringBuilderCache.release(sb2), null, 48);
            return;
        }
        this.k.onPlayCompleted();
        this.k.onPlayCompleted(str);
        this.k.onPlayCompleted(str, i);
        if (LJJJLIIL().isLoop()) {
            DClientConfig dClientConfig3 = this.a;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onReplay, sourceId=");
            sb3.append(str);
            DPlayerLogger.LJIIIIZZ(dClientConfig3, "DPlayListenerProvider", "onPlayCompleted", StringBuilderCache.release(sb3), null, 48);
            LJJJJIZL().LLJ();
            this.k.onReplay();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
        if (LJJJJIZL().LLIIII(i, j)) {
            return;
        }
        this.k.jr(i, j);
        this.k.onBufferedPercent(str, j, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        if (LJJJJIZL().LJJIJIL(z)) {
            return;
        }
        this.k.onBuffering(z);
        this.k.onBuffering(str, z);
        this.k.onBuffering(str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        LJJJJIZL().LJLLILLLL();
        this.k.onDecoderBuffering(z);
        this.k.onDecoderBuffering(str, z);
        this.k.onDecoderBuffering(str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        if (LJJJJIZL().LJJJJL(j, j2)) {
            return;
        }
        this.k.LLILZ(j, j2);
        this.k.onPlayProgressChange(str, j, j2);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        sb.append(", resolution= ");
        sb.append(manualResolution);
        sb.append(", bitrate= ");
        sb.append(i);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onManualResolutionChanged", StringBuilderCache.release(sb), null, 48);
        this.k.onManualResolutionChanged(str, manualResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        DPlayerLogger.LJIIJ(dClientConfig, "DPlayListenerProvider", "onPlayStop", StringBuilderCache.release(sb), null, 48);
        LJJJJIZL().LLIL();
        this.k.X0();
        this.k.onPlayStop(str, jSONObject, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        sb.append(", resolution= ");
        sb.append(iResolution);
        sb.append(", bitrate= ");
        sb.append(i);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onVideoBitrateChanged", StringBuilderCache.release(sb), null, 48);
        this.k.onVideoBitrateChanged(str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        sb.append(", width= ");
        sb.append(i);
        sb.append(", height = ");
        sb.append(i2);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onVideoSizeChanged", StringBuilderCache.release(sb), null, 48);
        this.k.onVideoSizeChanged(str, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        sb.append(", error=");
        sb.append(mediaError);
        DPlayerLogger.LJIIJ(dClientConfig, "DPlayListenerProvider", "onPlayFailed", StringBuilderCache.release(sb), null, 48);
        if (LJJJJIZL().LLFFF()) {
            DClientConfig dClientConfig2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("intercept, sourceId=");
            sb2.append(str);
            DPlayerLogger.LJIIJ(dClientConfig2, "DPlayListenerProvider", "onPlayFailed", StringBuilderCache.release(sb2), null, 48);
            return;
        }
        this.k.LJIJ();
        this.k.onPlayFailed(mediaError);
        this.k.onPlayFailed(str, mediaError);
        this.k.onPlayFailed(str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(String str, int i, float f) {
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceId=");
        sb.append(str);
        sb.append(", progress=");
        sb.append(f);
        DPlayerLogger.LJIIIIZZ(dClientConfig, "DPlayListenerProvider", "onSeekStart", StringBuilderCache.release(sb), null, 48);
        if (LJJJJIZL().LJLJLLL(f, i)) {
            DClientConfig dClientConfig2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("intercept, sourceId=");
            sb2.append(str);
            sb2.append(", progress=");
            sb2.append(f);
            DPlayerLogger.LJIIIIZZ(dClientConfig2, "DPlayListenerProvider", "onSeekStart", StringBuilderCache.release(sb2), null, 48);
            return;
        }
        this.k.LJLLLLLL(f, i);
        this.k.onSeekStart(str, i, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2, boolean z) {
        this.k.onPlayProgressChange(str, j, j2, z);
    }
}
