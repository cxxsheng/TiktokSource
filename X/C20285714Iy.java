package X;

import X.C20285214It;
import X.C20285714Iy;
import android.view.Surface;
import bytekn.foundation.concurrent.lock.AtomicBoolean;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.music.ability.uniplayer.player.TTVideoEngineWrapper$videoEngineCallback$1;
import com.ss.android.ugc.aweme.tools.music.ability.utils.ThreadExtensionKt;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.14Iy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20285714Iy {
    public final InterfaceC20284614In LIZ;
    public final AtomicReference<C14J1> LIZIZ;
    public final AtomicInteger LIZJ;
    public final CoroutineScope LIZLLL;
    public Job LJ;
    public final AtomicBoolean LJFF;
    public final AtomicBoolean LJI;
    public final Lazy LJII;
    public final TTVideoEngineWrapper$videoEngineCallback$1 LJIIIIZZ;

    public final TTVideoEngine LIZ() {
        return (TTVideoEngine) this.LJII.getValue();
    }

    public final void LIZIZ() {
        C20285214It.LIZJ("released.");
        this.LJI.setValue(true);
        if (this.LJFF.getValue()) {
            LIZ().release();
            LIZ().setVideoEngineCallback(null);
        } else {
            C20285214It.LIZJ("player not initialized");
        }
        this.LIZIZ.set(null);
        Job job = this.LJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.LJ = null;
        CoroutineScopeKt.cancel$default(this.LIZLLL, null, 1, null);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [com.ss.android.ugc.aweme.tools.music.ability.uniplayer.player.TTVideoEngineWrapper$videoEngineCallback$1] */
    public C20285714Iy(C101O config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new AtomicReference<>(null);
        this.LIZJ = new AtomicInteger(Integer.MIN_VALUE);
        this.LIZLLL = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
        this.LJFF = new AtomicBoolean(false);
        this.LJI = new AtomicBoolean(false);
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 255));
        this.LJIIIIZZ = new VideoEngineCallback() { // from class: com.ss.android.ugc.aweme.tools.music.ability.uniplayer.player.TTVideoEngineWrapper$videoEngineCallback$1
            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ String getEncryptedLocalTime() {
                return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onABRPredictBitrate(int i, int i2) {
                VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onAVBadInterlaced(Map map) {
                VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map map) {
                VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j, j2, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameDraw(int i, Map map) {
                VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onInfoIdChanged(int i) {
                VideoEngineCallback.CC.$default$onInfoIdChanged(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onLoadStateChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onPrepare(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onPrepare(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onSARChanged(int i, int i2) {
                VideoEngineCallback.CC.$default$onSARChanged(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onStreamChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                VideoEngineCallback.CC.$default$onVideoSizeChanged(this, tTVideoEngine, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStatusException(int i) {
                VideoEngineCallback.CC.$default$onVideoStatusException(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i) {
                VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str) {
                VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onBufferEnd(int i) {
                ThreadExtensionKt.LIZ(new TTVideoEngineWrapper$videoEngineCallback$1$onBufferEnd$1(i, this.a, null));
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onCompletion(TTVideoEngine tTVideoEngine) {
                ThreadExtensionKt.LIZ(new TTVideoEngineWrapper$videoEngineCallback$1$onCompletion$1(this.a, null));
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onError(Error error) {
                ThreadExtensionKt.LIZ(new TTVideoEngineWrapper$videoEngineCallback$1$onError$1(error, this.a, null));
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepared(TTVideoEngine tTVideoEngine) {
                ThreadExtensionKt.LIZ(new TTVideoEngineWrapper$videoEngineCallback$1$onPrepared$1(this.a, null));
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onRenderStart(TTVideoEngine tTVideoEngine) {
                ThreadExtensionKt.LIZ(new TTVideoEngineWrapper$videoEngineCallback$1$onRenderStart$1(this.a, null));
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                ThreadExtensionKt.LIZ(new TTVideoEngineWrapper$videoEngineCallback$1$onBufferingUpdate$1(i, this.a, null));
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                boolean z;
                try {
                    C20285214It.LIZJ("onPlaybackStateChanged changed " + i);
                    C20285714Iy c20285714Iy = this.a;
                    if (i == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Job job = c20285714Iy.LJ;
                    Job jobLaunch$default = null;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    if (z) {
                        jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(c20285714Iy.LIZLLL, null, null, new TTVideoEngineWrapper$toggleTimer$1(c20285714Iy, null), 3, null);
                    }
                    c20285714Iy.LJ = jobLaunch$default;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.abi.uniplayer.pl.TTVideoEngineWrapper$videoEngineCallback$1", "onPlaybackStateChanged", "java/lang/Exception", ProfileManager.VERSION);
                    C20285214It.LIZIZ("onPlaybackStateChanged error: " + e);
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onBufferStart(int i, int i2, int i3) {
                ThreadExtensionKt.LIZ(new TTVideoEngineWrapper$videoEngineCallback$1$onBufferStart$1(i, this.a, null));
            }
        };
    }
}
