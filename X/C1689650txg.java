package X;

import android.os.Bundle;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.client.player.provider.DPlayBaseProvider;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0txg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1689650txg extends DPlayBaseProvider implements InterfaceC1689570txY {
    @Override // X.AbstractC1685700trJ, X.InterfaceC1685720trL
    public final void LJJIFFI() {
    }

    @Override // X.AbstractC1685700trJ, X.InterfaceC1685720trL
    public final void LJJLIIJ() {
    }

    @Override // X.InterfaceC1689570txY
    public final void releaseCurrentPlayerManually() {
        LJJJLZIJ().releaseCurrentPlayerManually();
    }

    @Override // X.InterfaceC1689570txY
    public final void LLF() {
        LJJJLZIJ().reset();
        LJJJLZIJ().release();
    }

    @Override // X.InterfaceC1689570txY
    public final void stopSamplePlayProgress() {
        LJJJLZIJ().getVideoInfoProvider().stopSamplePlayProgress();
    }

    @Override // X.InterfaceC1689570txY
    public final void LJJ() {
        ((C1312000k8Z) LJJJLZIJ().getLegacy()).LIZ.mPlayer.LJJ();
    }

    @Override // X.InterfaceC1689570txY
    public final void LJLL() {
        if (LJJJLIIL().LJJLIIIIJ()) {
            LLIZ();
        } else {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIJ(this.a, "DDefaultOperateSimPlayerProvider", "pauseWithPlayListener", "is not SameUIPlayerListener", null, 48);
        }
    }

    @Override // X.InterfaceC1689570txY
    public void LLIZ() {
        LJJJLZIJ().pause();
        LJJL().LLIIL(DPlayerState.STATE_PAUSED);
    }

    @Override // X.InterfaceC1689570txY
    public final void LJJI() {
        LJJJLZIJ().setOnUIPlayListener(LJJJLL().getOnUIPlayListener());
        LJJJLZIJ().getConfigSetter().setSdkReporterListener(((InterfaceC1689510txS) this.g.getValue()).LJLI());
    }

    @Override // X.InterfaceC1689570txY
    public final void mute() {
        if (LJJJJIZL().LLIIIILZ()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DDefaultOperateSimPlayerProvider", "mute", "interceptMute", null, 48);
        } else {
            LJJJLZIJ().getConfigSetter().mute();
        }
    }

    @Override // X.InterfaceC1689570txY
    public void pause() {
        if (LJJJJIZL().LJIILLIIL()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIJ(this.a, "DDefaultOperateSimPlayerProvider", "pause", "interceptPause", null, 48);
        } else {
            LJJJLZIJ().pause();
            LJJL().LLIIL(DPlayerState.STATE_PAUSED);
        }
    }

    @Override // X.InterfaceC1689570txY
    public void resume() {
        if (LJJJJIZL().LJIIL()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIJ(this.a, "DDefaultOperateSimPlayerProvider", "resume", "interceptResume", null, 48);
        } else {
            LJJJLZIJ().resume();
            LJJL().LLIIL(DPlayerState.STATE_PLAYING);
        }
    }

    @Override // X.InterfaceC1689570txY
    public void stop() {
        if (LJJJJIZL().LLILZIL()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DDefaultOperateSimPlayerProvider", "interceptStop", "interceptStop", null, 48);
        } else {
            LJJJLZIJ().stop();
            LJJL().LLIIL(DPlayerState.STATE_STOPPED);
        }
    }

    @Override // X.InterfaceC1689570txY
    public final void unMute() {
        if (LJJJJIZL().LLJILJIL()) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DDefaultOperateSimPlayerProvider", "unMute", "interceptUnMute", null, 48);
        } else {
            LJJJLZIJ().getConfigSetter().unmute();
        }
    }

    @Override // X.InterfaceC1689570txY
    public final void LJLLL(Bundle bundle) {
        LJJJLZIJ().configGaussianParams(bundle);
    }

    @Override // X.InterfaceC1689570txY
    public final void setRadioModeEnable(boolean z) {
        LJJJLZIJ().setRadioModeEnable(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1689650txg(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
    }

    @Override // X.InterfaceC1689570txY
    public final void LIZIZ(int i) {
        LJJJLZIJ().getVideoInfoProvider().LIZIZ(i);
    }

    @Override // X.InterfaceC1689570txY
    public final void LJIIJ(Surface surface) {
        LJJLIIIJ().o = surface;
        LJJJLZIJ().setSurface(surface, true);
    }

    @Override // X.InterfaceC1689570txY
    public final void LJIJJLI(boolean z) {
        LJJJLZIJ().execCommand(new C1685790trS(z));
    }

    @Override // X.InterfaceC1689570txY
    public final <T> T execCommand(PlayerCommand<T> playerCommand) {
        return (T) LJJJLZIJ().execCommand(playerCommand);
    }

    @Override // X.InterfaceC1689570txY
    public final void resume(String str) {
        ((C1312000k8Z) LJJJLZIJ().getLegacy()).LIZ.mPlayer.resume(str);
        LJJL().LLIIL(DPlayerState.STATE_PLAYING);
    }

    @Override // X.InterfaceC1689570txY
    public final void LJIIZILJ(ManualResolution resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        if (LJJJLZIJ().getVideoInfoProvider().LJI() == resolution) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DClientConfig dClientConfig = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("return resolution = ");
            sb.append(resolution);
            DPlayerLogger.LJIIIIZZ(dClientConfig, "DDefaultOperateSimPlayerProvider", "setManualResolution", StringBuilderCache.release(sb), null, 48);
            return;
        }
        LJJJLZIJ().getConfigSetter().configManualResolution(resolution);
    }

    @Override // X.InterfaceC1689570txY
    public void LJIL(IResolution resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        if (LJJJLZIJ().getVideoInfoProvider().getCurrentResolution() == resolution) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DClientConfig dClientConfig = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("return resolution = ");
            sb.append(resolution);
            DPlayerLogger.LJIIIIZZ(dClientConfig, "DDefaultOperateSimPlayerProvider", "setResolution", StringBuilderCache.release(sb), null, 48);
            return;
        }
        LJJJLZIJ().getConfigSetter().configResolution(resolution);
    }

    @Override // X.InterfaceC1689570txY
    public void seek(float f) {
        if (LJJJJIZL().LLILZLL(f)) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DDefaultOperateSimPlayerProvider", "seek", "interceptSeek", null, 48);
        } else {
            LJJJLZIJ().seek(f);
        }
    }

    @Override // X.InterfaceC1689570txY
    public final void setLoop(boolean z) {
        if (LJJJJIZL().LJJJJZ(z)) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DDefaultOperateSimPlayerProvider", "setLoop", "interceptSetLoop", null, 48);
        } else {
            LJJJLZIJ().setLoop(z);
        }
    }

    @Override // X.InterfaceC1689570txY
    public final void setSpeed(float f) {
        if (LJJJJIZL().LLILLL(f)) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DPlayerLogger.LJIIIIZZ(this.a, "DDefaultOperateSimPlayerProvider", "setSpeed", "interceptSetSpeed", null, 48);
        } else {
            LJJJLZIJ().setSpeed(f);
        }
    }

    @Override // X.InterfaceC1689570txY
    public void setSurface(Surface surface) {
        if (LJJJJIZL().LLILII(surface)) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DClientConfig dClientConfig = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interceptSetSurface, surface=");
            sb.append(surface);
            DPlayerLogger.LJIIJ(dClientConfig, "DDefaultOperateSimPlayerProvider", "setSurface", StringBuilderCache.release(sb), null, 48);
            return;
        }
        LJJLIIIJ().o = surface;
        LJJJLZIJ().setSurface(surface);
    }

    @Override // X.InterfaceC1689570txY
    public void LJJJJZI(InterfaceC1685040tqF playData) {
        Surface surface;
        Intrinsics.checkNotNullParameter(playData, "playData");
        this.a.LJIIJ.LJII = playData.getId();
        this.a.LJIIJ.LJIIIIZZ = playData.LIZIZ();
        ISimPlayer iSimPlayerLJJJLZIJ = LJJJLZIJ();
        InterfaceC20106313f0 interfaceC20106313f0LJJLIIIIJ = ((C20106213ez) playData).LJJLIIIIJ(true);
        Surface surface2 = interfaceC20106313f0LJJLIIIIJ.getSurface();
        if ((surface2 == null || !surface2.isValid()) && (surface = LJJLIIIJ().o) != null && surface.isValid()) {
            interfaceC20106313f0LJJLIIIIJ.setSurface(LJJLIIIJ().o);
        }
        OnPreRenderListener onPreRenderListenerLJJIIJZLJL = interfaceC20106313f0LJJLIIIIJ.LJJIIJZLJL();
        if (onPreRenderListenerLJJIIJZLJL != null) {
            LJJJLL().LJJJJLL(onPreRenderListenerLJJIIJZLJL);
        }
        interfaceC20106313f0LJJLIIIIJ.LJJIJ(LJJJLL().LJLIIL());
        iSimPlayerLJJJLZIJ.prepareNext(interfaceC20106313f0LJJLIIIIJ);
    }

    @Override // X.InterfaceC1689570txY
    public void LJJLJ(InterfaceC1685040tqF playData) {
        Intrinsics.checkNotNullParameter(playData, "playData");
        C20106213ez c20106213ez = (C20106213ez) playData;
        if (LJJJJIZL().LLIIIZ(c20106213ez)) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DClientConfig dClientConfig = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interceptPlay, aid = ");
            sb.append(c20106213ez.LIZJ);
            DPlayerLogger.LJIIJ(dClientConfig, "DDefaultOperateSimPlayerProvider", "playInternal", StringBuilderCache.release(sb), null, 48);
            return;
        }
        this.a.LJIIJ.LJII = c20106213ez.LIZJ;
        LJJLIIIJ().p = c20106213ez;
        LJJJLZIJ().prepare(c20106213ez.LJJLIIIIJ(true));
        LJJL().LLIIL(DPlayerState.STATE_PREPARE);
    }

    @Override // X.InterfaceC1689570txY
    public final void LJJZ(PlayRequest playRequest) {
        String sourceId;
        Surface surface;
        Intrinsics.checkNotNullParameter(playRequest, "playRequest");
        C1682790tmc c1682790tmc = this.a.LJIIJ;
        SimVideo simVideo = playRequest.LIZJ;
        Surface surface2 = null;
        if (simVideo != null) {
            sourceId = simVideo.getSourceId();
        } else {
            sourceId = null;
        }
        c1682790tmc.LJII = sourceId;
        LJJLIIIJ().q = playRequest;
        C1689600txb c1689600txbLJJLIIIJ = LJJLIIIJ();
        if (c1689600txbLJJLIIIJ != null && (surface = c1689600txbLJJLIIIJ.o) != null && surface.isValid()) {
            ISimPlayer iSimPlayerLJJJLZIJ = LJJJLZIJ();
            C1689600txb c1689600txbLJJLIIIJ2 = LJJLIIIJ();
            if (c1689600txbLJJLIIIJ2 != null) {
                surface2 = c1689600txbLJJLIIIJ2.o;
            }
            iSimPlayerLJJJLZIJ.setSurface(surface2);
        }
        LJJJLZIJ().prepare(playRequest);
        LJJL().LLIIL(DPlayerState.STATE_PREPARE);
    }

    @Override // X.InterfaceC1689570txY
    public final void LJIIJJI(float f, float f2) {
        LJJJLZIJ().getConfigSetter().setVolume(f, f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    @Override // X.InterfaceC1689570txY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIL(boolean r14, kotlin.Pair<java.lang.Long, java.lang.Long> r15) {
        /*
            r13 = this;
            X.0txk r0 = r13.LJJJJIZL()
            boolean r0 = r0.LJJJJZ(r14)
            if (r0 == 0) goto L1b
            com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger r0 = com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LIZ
            com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig r0 = r13.a
            java.lang.String r1 = "DDefaultOperateSimPlayerProvider"
            java.lang.String r2 = "setLoopRange"
            java.lang.String r3 = "interceptSetLoop"
            r4 = 0
            r5 = 48
            com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LJIIIIZZ(r0, r1, r2, r3, r4, r5)
            return
        L1b:
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r13.LJJJLZIJ()
            r0.setLoop(r14)
            r8 = 0
            if (r14 == 0) goto L74
            if (r15 == 0) goto L74
            java.lang.Object r0 = r15.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            long r11 = r0.longValue()
            java.lang.Object r0 = r15.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            long r9 = r0.longValue()
            X.0txb r0 = r13.LJJLIIIJ()
            X.0tqF r0 = r0.p
            if (r0 == 0) goto L72
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideo r0 = r0.getVideo()
            if (r0 == 0) goto L72
            int r0 = r0.getDuration()
        L4d:
            X.0txb r7 = r13.LJJLIIIJ()
            if (r0 <= 0) goto L6e
            r5 = 0
            int r4 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r4 < 0) goto L6e
            long r2 = (long) r0
            int r0 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r0 >= 0) goto L6e
            int r0 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r0 <= 0) goto L6e
            int r1 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r1 > 0) goto L6e
            int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r0 >= 0) goto L6e
            if (r4 != 0) goto L6f
            if (r1 != 0) goto L6f
        L6e:
            r15 = r8
        L6f:
            r7.n = r15
            return
        L72:
            r0 = 0
            goto L4d
        L74:
            X.0txb r0 = r13.LJJLIIIJ()
            r0.n = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1689650txg.LJJLIL(boolean, kotlin.Pair):void");
    }
}
