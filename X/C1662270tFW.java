package X;

import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.simkit.api.IPlayer$CC;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tFW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662270tFW implements InterfaceC1662260tFV {
    public final InterfaceC1662260tFV LIZ;
    public final CopyOnWriteArrayList<IPlayListener> LIZIZ;

    @Override // X.InterfaceC1662260tFV
    public final void LIZ(InterfaceC20076613aD interfaceC20076613aD) {
        this.LIZ.LIZ(interfaceC20076613aD);
    }

    @Override // X.InterfaceC1662260tFV
    public final void LIZIZ(InterfaceC20091213cZ interfaceC20091213cZ) {
        this.LIZ.LIZIZ(interfaceC20091213cZ);
    }

    @Override // X.InterfaceC1662260tFV
    public final void LIZLLL(InterfaceC20091213cZ p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.LIZ.LIZLLL(p0);
    }

    @Override // X.InterfaceC1662260tFV
    public final void LJ(InterfaceC20091213cZ p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.LIZ.LJ(p0);
    }

    @Override // X.InterfaceC1662260tFV
    public final void LJFF(List<InterfaceC20076613aD> list) {
        this.LIZ.LJFF(list);
    }

    @Override // X.InterfaceC1662260tFV
    public final void LJI(String str, List<InterfaceC20076613aD> list) {
        this.LIZ.LJI(str, list);
    }

    @Override // X.InterfaceC1662260tFV
    public final boolean LJII() {
        return this.LIZ.LJII();
    }

    @Override // X.InterfaceC1662260tFV
    public final /* synthetic */ void LJIIIIZZ(C1661930tEy c1661930tEy) {
        IPlayer$CC.$default$setReportListener(this, c1661930tEy);
    }

    @Override // X.InterfaceC1662260tFV
    public final void LJIIIZ(IPlayListener iPlayListener) {
        this.LIZ.LJIIIZ(iPlayListener);
    }

    @Override // X.InterfaceC1662260tFV
    public final void LJIIJ(InterfaceC20076613aD interfaceC20076613aD) {
        this.LIZ.LJIIJ(interfaceC20076613aD);
    }

    @Override // X.InterfaceC1662260tFV
    @Deprecated(message = "Deprecated in Java")
    public final ISimPlayer LLIIJLIL() {
        return this.LIZ.LLIIJLIL();
    }

    @Override // X.InterfaceC1662260tFV
    public final InterfaceC1664750tJW getConfigSetter() {
        return this.LIZ.getConfigSetter();
    }

    @Override // X.InterfaceC1662260tFV
    public final InterfaceC1343810kxs getPlayState() {
        return this.LIZ.getPlayState();
    }

    @Override // X.InterfaceC1662260tFV
    public final InterfaceC20180213qv getVideoInfoProvider() {
        return this.LIZ.getVideoInfoProvider();
    }

    @Override // X.InterfaceC1662260tFV
    public final void pause() {
        this.LIZ.pause();
    }

    @Override // X.InterfaceC1662260tFV
    public final void resume() {
        this.LIZ.resume();
    }

    @Override // X.InterfaceC1662260tFV
    public final void seek(float f) {
        this.LIZ.seek(f);
    }

    @Override // X.InterfaceC1662260tFV
    public final void setLoop(boolean z) {
        this.LIZ.setLoop(z);
    }

    @Override // X.InterfaceC1662260tFV
    public final void setRadioModeEnable(boolean z) {
        this.LIZ.setRadioModeEnable(z);
    }

    @Override // X.InterfaceC1662260tFV
    public final void setSpeed(float f) {
        this.LIZ.setSpeed(f);
    }

    @Override // X.InterfaceC1662260tFV
    public final void stop() {
        this.LIZ.stop();
    }

    @Override // X.InterfaceC1662260tFV
    public final void stop(String str) {
        this.LIZ.stop(str);
    }

    @Override // X.InterfaceC1662260tFV
    public final void release() {
        this.LIZIZ.clear();
        this.LIZ.release();
    }

    public C1662270tFW(InterfaceC1662260tFV origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
        this.LIZIZ = new CopyOnWriteArrayList<>();
        origin.LJIIIZ(new IPlayListener() { // from class: X.13fz
            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onBuffering(boolean z) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onBuffering(z);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onDecoderBuffering(boolean z) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onDecoderBuffering(z);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPausePlay(String str) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPausePlay(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayCompleted(String str) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlayCompleted(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayCompletedFirstTime(String str) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlayCompletedFirstTime(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayFailed(MediaError mediaError) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlayFailed(mediaError);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayPause(String str) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlayPause(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayPrepare(String str) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlayPrepare(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayProgressChange(float f) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlayProgressChange(f);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayRelease(String str) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlayRelease(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayStop(String str) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlayStop(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlaying(String str) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlaying(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
            public final void onPreRenderReady(String str) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPreRenderReady(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPreparePlay(String str) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPreparePlay(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onRenderFirstFrame(playerFirstFrameEvent);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRenderFirstFrameFromResume(String str) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onRenderFirstFrameFromResume(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRenderReady(PlayerEvent playerEvent) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onRenderReady(playerEvent);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onResumePlay(String str) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onResumePlay(str);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRetryOnError(MediaError mediaError) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onRetryOnError(mediaError);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onBufferedTimeMs(String str, long j) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onBufferedTimeMs(str, j);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onCompleteLoaded(String str, boolean z) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onCompleteLoaded(str, z);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onSeekEnd(String str, boolean z) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onSeekEnd(str, z);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onBuffering(String str, boolean z) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onBuffering(str, z);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onDecoderBuffering(String str, boolean z) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onDecoderBuffering(str, z);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayCompleted(String str, int i) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlayCompleted(str, i);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlayFailed(str, mediaError);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayStop(String str, JSONObject jSONObject) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlayStop(str, jSONObject);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onRenderFirstFrame(str, playerFirstFrameEvent);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onRetryOnError(String str, MediaError mediaError) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onRetryOnError(str, mediaError);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onBufferedPercent(String str, long j, int i) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onBufferedPercent(str, j, i);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlayerInternalEvent(str, i, jSONObject);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onSeekStart(String str, int i, float f) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onSeekStart(str, i, f);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onVideoBitrateChanged(str, iResolution, i);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onVideoSizeChanged(String str, int i, int i2) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onVideoSizeChanged(str, i, i2);
                }
            }

            @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                Iterator<IPlayListener> it = this.a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onPlayProgressChange(str, j, j2);
                }
            }
        });
    }
}
