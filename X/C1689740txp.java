package X;

import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0txp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689740txp implements InterfaceC1689750txq {
    public final CopyOnWriteArraySet<InterfaceC1689750txq> a = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<OnPreRenderListener> b = new CopyOnWriteArraySet<>();

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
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
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // X.InterfaceC1689750txq
    public final void LJIILL() {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJIILL();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LJIJ() {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJIJ();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void X0() {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().X0();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void j1() {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().j1();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onPause() {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayStop() {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayStop();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onPrepared() {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPrepared();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onPreparing() {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPreparing();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onReplay() {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onReplay();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onResume() {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayCompleted() {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompleted();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrame();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LJJZZIII(boolean z) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJJZZIII(z);
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LJLLJ(float f) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJLLJ(f);
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void O0(BarrageMaskData barrageMaskData) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().O0(barrageMaskData);
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().Ya(newState);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPausePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompleted(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompletedFirstTime(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayPause(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayPrepare(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepared(String str) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayPrepared(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(float f) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayProgressChange(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayRelease(String str) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayRelease(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlaying(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreRenderSessionMissed(String str) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPreRenderSessionMissed(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPreparePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrame(playerFirstFrameEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrameFromResume(String str) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrameFromResume(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderReady(PlayerEvent playerEvent) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onRenderReady(playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onResumePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onBuffering(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(boolean z) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onDecoderBuffering(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayFailed(mediaError);
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onPreRenderReady(String str) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPreRenderReady(str);
        }
        Iterator<OnPreRenderListener> it2 = this.b.iterator();
        while (it2.hasNext()) {
            it2.next().onPreRenderReady(str);
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LJLLLLLL(float f, int i) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJLLLLLL(f, i);
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LLILZ(j, j2);
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void jr(int i, long j) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().jr(i, j);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedTimeMs(String str, long j) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onBufferedTimeMs(str, j);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onCompleteLoaded(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onMaskInfoCallback(str, barrageMaskData);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onSeekEnd(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSpeedChanged(String str, float f) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onSpeedChanged(str, f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str, PlayerEvent playerEvent) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPausePlay(str, playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompletedFirstTime(str, playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str, PlayerEvent playerEvent) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlaying(str, playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str, PlayerEvent playerEvent) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPreparePlay(str, playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str, PlayerEvent playerEvent) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onResumePlay(str, playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError mediaError) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onRetryOnError(mediaError);
        }
        Iterator<InterfaceC1689750txq> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onRetryOnError(str, mediaError);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onDecoderBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str, int i) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompleted(str, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayFailed(str, mediaError);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrame(str, playerFirstFrameEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onBufferedPercent(str, j, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onBuffering(str, z, playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onDecoderBuffering(str, z, playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onManualResolutionChanged(str, manualResolution, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayFailed(str, mediaError, playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(String str, int i, float f) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onSeekStart(str, i, f);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onVideoBitrateChanged(str, iResolution, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(str, i, i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayProgressChange(str, j, j2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayStop(str);
        }
        Iterator<InterfaceC1689750txq> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().onPlayStop(str, jSONObject);
        }
        Iterator<InterfaceC1689750txq> it3 = this.a.iterator();
        while (it3.hasNext()) {
            it3.next().onPlayStop(str, jSONObject, playerEvent);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2, boolean z) {
        Iterator<InterfaceC1689750txq> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayProgressChange(str, j, j2, z);
        }
    }
}
