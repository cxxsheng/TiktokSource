package X;

import android.os.Handler;
import android.util.AndroidRuntimeException;
import android.view.Surface;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.buffer.TextureBufferImpl;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.engine.VideoTrack;
import com.ss.avframework.livestreamv2.RenderView;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.player.AVPlayerBase;
import com.ss.avframework.player.IAVPlayer;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.ThreadUtils;

/* renamed from: X.0Ocg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627550Ocg implements InterfaceC627600Ocl, InterfaceC627850OdA, RenderVideoSink.RenderInfoListener {
    public LiveCore a;
    public IAVPlayer b;
    public AudioDeviceModule.AudioRenderSink c;
    public final LiveCore.Builder d;
    public RenderView e;
    public Surface f;
    public C627590Ock g;
    public Handler h;
    public int i;
    public int j;
    public VideoTrack k;
    public VideoMixer n;
    public C626110OaM o;
    public final C627010Obo p;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1927t;
    public RunnableC627580Ocj u;
    public int l = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f1926m = -1;
    public final VideoMixer.VideoMixerDescription q = VideoMixer.VideoMixerDescription.LEFT_HALF();
    public final VideoMixer.VideoMixerDescription r = VideoMixer.VideoMixerDescription.RIGHT_HALF();

    public final void LIZIZ() {
        IAVPlayer iAVPlayer = this.b;
        if (iAVPlayer != null) {
            iAVPlayer.setDisplay((Surface) null);
        }
        Surface surface = this.f;
        if (surface != null) {
            surface.release();
            this.f = null;
        }
        C627590Ock c627590Ock = this.g;
        if (c627590Ock != null) {
            c627590Ock.dispose();
            this.g = null;
        }
        RenderView renderView = this.e;
        if (renderView != null) {
            renderView.setRenderInfoListener(null);
            this.e.release();
            this.e = null;
        }
    }

    public final synchronized void LJ() {
        int i;
        VideoMixer videoMixer = this.n;
        if (videoMixer != null && (i = this.l) >= 0 && this.f1926m >= 0) {
            VideoMixer.VideoMixerDescription videoMixerDescription = this.q;
            if (videoMixerDescription != null) {
                videoMixer.updateDescription(i, videoMixerDescription);
            }
            VideoMixer.VideoMixerDescription videoMixerDescription2 = this.r;
            if (videoMixerDescription2 != null) {
                videoMixer.updateDescription(this.f1926m, videoMixerDescription2);
            }
        }
    }

    public final void LIZJ(View view) {
        IAVPlayer iAVPlayer = this.b;
        if (iAVPlayer != null) {
            if (view != null) {
                RenderView renderView = new RenderView(view);
                this.e = renderView;
                renderView.setFitMode(this.s);
                this.e.setAutoFullAspectRatioOnFit(false);
                this.e.setRenderInfoListener(this);
                Handler glThreadHandler = this.e.getGlThreadHandler();
                this.h = glThreadHandler;
                ThreadUtils.invokeAtFrontUninterruptibly(glThreadHandler, new Runnable() { // from class: X.0Oci
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Ock] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        C627550Ocg c627550Ocg = this.a;
                        c627550Ocg.g = new SurfaceTextureHelper(c627550Ocg.h) { // from class: X.0Ock
                            @Override // com.ss.avframework.buffer.SurfaceTextureHelper
                            public final void handlerExit() {
                            }
                        };
                    }
                });
                startListening(this);
                this.f = new Surface(getSurfaceTexture());
            } else {
                LIZIZ();
            }
            iAVPlayer.setDisplay(this.f);
        }
    }

    public final synchronized void LIZLLL(int i, VideoMixer.VideoMixerDescription videoMixerDescription) {
        if (i == 0) {
            if (videoMixerDescription != null) {
                this.q.copy(videoMixerDescription);
            }
        } else if (i == 1 && videoMixerDescription != null) {
            this.r.copy(videoMixerDescription);
        }
        LJ();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Obo] */
    public C627550Ocg(LiveCore liveCore, C656970Pj2 c656970Pj2) {
        this.a = liveCore;
        liveCore.startAudioPlayer();
        this.b = c656970Pj2;
        this.d = this.a.getBuilder();
        this.p = new VideoSink() { // from class: X.0Obo
            @Override // com.ss.avframework.engine.VideoSink
            public final void OnDiscardedFrame() {
            }

            @Override // com.ss.avframework.engine.VideoSink
            public final void onFrame(VideoFrame videoFrame) {
                int i;
                C627550Ocg c627550Ocg = this.a;
                VideoMixer videoMixer = c627550Ocg.n;
                if (videoMixer != null && (i = c627550Ocg.l) >= 0) {
                    videoMixer.mixFrame(i, videoFrame);
                }
            }
        };
        IAVPlayer iAVPlayer = this.b;
        if (iAVPlayer instanceof AVPlayerBase) {
            AVPlayerBase aVPlayerBase = (AVPlayerBase) iAVPlayer;
            if (aVPlayerBase.isTTPlayer()) {
                aVPlayerBase.isSystemMediaPlayer();
            }
        }
        iAVPlayer.setErrorListener(new IAVPlayer.ErrorListener() { // from class: X.0Obp
            @Override // com.ss.avframework.player.IAVPlayer.ErrorListener
            public final void onError(IAVPlayer iAVPlayer2, int i, Exception exc) {
                C627550Ocg c627550Ocg = this.LIZ;
                c627550Ocg.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error at ");
                sb.append(c627550Ocg);
                sb.append(" code ");
                sb.append(i);
                AVLog.ioe("KaraokeMovie", StringBuilderCache.release(sb), exc);
            }
        });
        iAVPlayer.setEventListener(new IAVPlayer.EventListener() { // from class: X.0Obn
            @Override // com.ss.avframework.player.IAVPlayer.EventListener
            public final void onProgress(IAVPlayer iAVPlayer2, long j) {
            }

            @Override // com.ss.avframework.player.IAVPlayer.EventListener
            public final void onCompletion(IAVPlayer iAVPlayer2) {
                this.LIZ.getClass();
            }

            @Override // com.ss.avframework.player.IAVPlayer.EventListener
            public final void onPause(IAVPlayer iAVPlayer2, int i) {
                this.LIZ.getClass();
            }

            @Override // com.ss.avframework.player.IAVPlayer.EventListener
            public final void onStop(IAVPlayer iAVPlayer2, int i) {
                this.LIZ.getClass();
            }

            @Override // com.ss.avframework.player.IAVPlayer.EventListener
            public final void onStarted(IAVPlayer iAVPlayer2, int i) {
                C627550Ocg c627550Ocg = this.LIZ;
                if (!c627550Ocg.f1927t) {
                    c627550Ocg.f1927t = true;
                }
                c627550Ocg.getClass();
            }

            @Override // com.ss.avframework.player.IAVPlayer.EventListener
            public final void onPrepared(IAVPlayer iAVPlayer2, int i) {
                this.LIZ.i = iAVPlayer2.getMetaData().getInt("video_height");
                this.LIZ.j = iAVPlayer2.getMetaData().getInt("video_width");
                C627550Ocg c627550Ocg = this.LIZ;
                if (c627550Ocg.j != 0 && c627550Ocg.i != 0) {
                    if (c627550Ocg.o != null) {
                        AVLog.iow("KaraokeMovie", "VideoCapture already created.");
                    } else {
                        try {
                            int videoWidth = c627550Ocg.a.getBuilder().getVideoWidth();
                            int videoHeight = c627550Ocg.a.getBuilder().getVideoHeight();
                            int videoFps = c627550Ocg.a.getBuilder().getVideoFps();
                            C626110OaM c626110OaM = new C626110OaM();
                            VideoMixer videoMixer = null;
                            VideoTrack videoTrack = (VideoTrack) c627550Ocg.a.createTrack(c626110OaM, null);
                            if (videoTrack != null) {
                                c626110OaM.start(videoWidth, videoHeight, videoFps);
                                videoTrack.setEnable(true);
                                videoMixer = c626110OaM.a;
                                c627550Ocg.l = videoMixer.createTrack();
                                c627550Ocg.f1926m = videoMixer.createTrack();
                                videoMixer.setOriginTrackIndex(c627550Ocg.l);
                                if (c627550Ocg.l < 0 || c627550Ocg.f1926m < 0) {
                                    videoTrack.release();
                                    c626110OaM.stop();
                                    c626110OaM.release();
                                    c627550Ocg.f1926m = -1;
                                    c627550Ocg.l = -1;
                                    AVLog.ioe("KaraokeMovie", "InitVideoMixer failed " + videoWidth + "x" + videoHeight + "@" + videoFps);
                                }
                            } else {
                                c626110OaM.release();
                            }
                            c627550Ocg.o = c626110OaM;
                            c627550Ocg.k = videoTrack;
                            c627550Ocg.n = videoMixer;
                            c627550Ocg.LJ();
                            AVLog.iod("KaraokeMovie", "InitVideoMixer succeed - " + videoWidth + "x" + videoHeight + "@" + videoFps);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.av.liv2.kt.MoviePlayer", "initVideoMixer", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
                this.LIZ.getClass();
            }

            @Override // com.ss.avframework.player.IAVPlayer.EventListener
            public final void onSeeked(IAVPlayer iAVPlayer2, long j, boolean z) {
                this.LIZ.getClass();
            }
        });
    }

    public final void LIZ(int i, float[] fArr) {
        VideoFrame videoFrame;
        C627590Ock c627590Ock;
        RenderView renderView = this.e;
        boolean z = false;
        if (renderView != null) {
            videoFrame = new VideoFrame(new TextureBufferImpl(this.j, this.i, VideoFrame.TextureBuffer.Type.OES, i, RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr), new TextureBufferImpl.ToI420Interface() { // from class: X.0Obq
                @Override // com.ss.avframework.buffer.TextureBufferImpl.ToI420Interface
                public final VideoFrame.I420Buffer toI420(VideoFrame.TextureBuffer textureBuffer) {
                    throw new AndroidRuntimeException("BUG");
                }
            }, new Runnable() { // from class: X.0Och
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C627590Ock c627590Ock2 = this.a.g;
                    if (c627590Ock2 != null) {
                        c627590Ock2.returnTextureFrame();
                    }
                }
            }), 0, 0L);
            renderView.onFrame(videoFrame);
        } else {
            videoFrame = null;
        }
        VideoMixer videoMixer = this.n;
        if (videoMixer != null && this.f1926m >= 0) {
            int i2 = this.j;
            int i3 = this.i;
            if (i2 > 0 && i3 > 0) {
                videoMixer.mixFrame(this.f1926m, new VideoMixer.VideoMixerTexture(i2, i3, 0, VideoMixer.TEXTURE_TYPE_OES, new int[]{i, 0, 0}, fArr, 0));
                z = true;
            }
        }
        if (videoFrame != null) {
            videoFrame.release();
        } else {
            if (!z || (c627590Ock = this.g) == null) {
                return;
            }
            c627590Ock.returnTextureFrame();
        }
    }

    @Override // com.ss.avframework.opengl.RenderVideoSink.RenderInfoListener
    public final void onInfo(int i, int i2, int i3) {
        if (i == 2) {
            RunnableC627580Ocj runnableC627580Ocj = this.u;
            Handler handler = this.h;
            if (runnableC627580Ocj != null && handler != null) {
                handler.post(runnableC627580Ocj);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Ocj] */
    @Override // X.InterfaceC627850OdA
    public final void onTextureFrameAvailable(final int i, final float[] fArr, final long j) {
        if (this.u == null) {
            this.u = new Runnable(i, fArr, j) { // from class: X.0Ocj
                public CallbackRunnable _d_p;
                public final /* synthetic */ int a;
                public final /* synthetic */ float[] b;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.LIZ(this.a, this.b);
                }
            };
        }
        LIZ(i, fArr);
    }
}
