package X;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;
import com.ss.texturerender.VideoSurface;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.TTPlayerConfiger;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18jZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21408618jZ {
    public static C21406618jF LIZ(final Context context, LifecycleOwner lifecycleOwner, boolean z, boolean z2) {
        C658060Pkn c1frc;
        if (context != null && lifecycleOwner != null) {
            C2339031GaQ c2339031GaQ = new C2339031GaQ();
            c2339031GaQ.LIZ = context;
            c2339031GaQ.LIZIZ = lifecycleOwner;
            c2339031GaQ.LIZJ = 1;
            try {
                if (z2) {
                    c1frc = new C658060Pkn<C21246717yY>(context) { // from class: X.17yY
                        public TTVideoEngine g;
                        public final C14J6 h;

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void LIZIZ() {
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final String LJI() {
                            return "TTEnginePlayerImpl";
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void pause() {
                            TTVideoEngine tTVideoEngine = this.g;
                            if (tTVideoEngine != null) {
                                tTVideoEngine.pause();
                            }
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void prepareAsync() {
                            InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = this.d;
                            if (interfaceC657990Pkg != 0) {
                                interfaceC657990Pkg.LIZ(this);
                            }
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void release() {
                            TTVideoEngine tTVideoEngine = this.g;
                            if (tTVideoEngine != null) {
                                tTVideoEngine.release();
                            }
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void reset() {
                            TTVideoEngine tTVideoEngine = this.g;
                            if (tTVideoEngine != null) {
                                tTVideoEngine.resetEngine();
                            }
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void start() {
                            TTVideoEngine tTVideoEngine = this.g;
                            if (tTVideoEngine != null) {
                                tTVideoEngine.play();
                            }
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void stop() {
                            TTVideoEngine tTVideoEngine = this.g;
                            if (tTVideoEngine != null) {
                                tTVideoEngine.stop();
                            }
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final int getCurrentPosition() {
                            TTVideoEngine tTVideoEngine = this.g;
                            if (tTVideoEngine != null) {
                                return tTVideoEngine.getCurrentPlaybackTime();
                            }
                            return 0;
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final boolean isPlaying() {
                            TTVideoEngine tTVideoEngine = this.g;
                            if (tTVideoEngine == null || tTVideoEngine.getPlaybackState() != 1) {
                                return false;
                            }
                            return true;
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void LIZLLL() throws Exception {
                            TTVideoEngine tTVideoEngine = new TTVideoEngine(this.b, 0);
                            this.g = tTVideoEngine;
                            if (tTVideoEngine.isSystemPlayer()) {
                                throw new Exception("create ttVideoEngine failure");
                            }
                            TTVideoEngine tTVideoEngine2 = this.g;
                            if (tTVideoEngine2 != null) {
                                tTVideoEngine2.setIntOption(4, 1);
                            }
                            TTVideoEngine tTVideoEngine3 = this.g;
                            if (tTVideoEngine3 != null) {
                                tTVideoEngine3.setIntOption(3, 1);
                            }
                            TTVideoEngine tTVideoEngine4 = this.g;
                            if (tTVideoEngine4 != null) {
                                tTVideoEngine4.setIntOption(7, 1);
                            }
                            TTVideoEngine tTVideoEngine5 = this.g;
                            if (tTVideoEngine5 != null) {
                                tTVideoEngine5.setVideoEngineCallback(this.h);
                            }
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final VideoInfo getVideoInfo() {
                            int videoWidth;
                            int videoHeight;
                            TTVideoEngine tTVideoEngine = this.g;
                            int duration = 0;
                            if (tTVideoEngine != null) {
                                videoWidth = tTVideoEngine.getVideoWidth();
                            } else {
                                videoWidth = 0;
                            }
                            TTVideoEngine tTVideoEngine2 = this.g;
                            if (tTVideoEngine2 != null) {
                                videoHeight = tTVideoEngine2.getVideoHeight();
                            } else {
                                videoHeight = 0;
                            }
                            TTVideoEngine tTVideoEngine3 = this.g;
                            if (tTVideoEngine3 != null) {
                                duration = tTVideoEngine3.getDuration();
                            }
                            return new VideoInfo(videoWidth, videoHeight, duration);
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void setDataSource(String str) {
                            TTVideoEngine tTVideoEngine = this.g;
                            if (tTVideoEngine != null) {
                                tTVideoEngine.setLocalURL(str);
                            }
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void setLooping(boolean z3) {
                            TTVideoEngine tTVideoEngine = this.g;
                            if (tTVideoEngine != null) {
                                tTVideoEngine.setLooping(z3);
                            }
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void setSurface(Surface surface) {
                            TTVideoEngine tTVideoEngine = this.g;
                            if (tTVideoEngine != null) {
                                tTVideoEngine.setSurface(surface);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Type inference failed for: r0v1, types: [X.14J6] */
                        {
                            super(context);
                            Intrinsics.checkNotNullParameter(context, "context");
                            this.h = new VideoEngineCallback() { // from class: X.14J6
                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
                                    VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
                                    VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final String getEncryptedLocalTime() {
                                    String str$default$getEncryptedLocalTime = VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
                                    Intrinsics.checkNotNullExpressionValue(str$default$getEncryptedLocalTime, "getEncryptedLocalTime(...)");
                                    return str$default$getEncryptedLocalTime;
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onAVBadInterlaced(Map<Object, Object> map) {
                                    VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onBufferEnd(int i) {
                                    VideoEngineCallback.CC.$default$onBufferEnd(this, i);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                                    VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onInfoIdChanged(int i) {
                                    VideoEngineCallback.CC.$default$onInfoIdChanged(this, i);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onPrepare(TTVideoEngine tTVideoEngine) {
                                    VideoEngineCallback.CC.$default$onPrepare(this, tTVideoEngine);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onPrepared(TTVideoEngine tTVideoEngine) {
                                    VideoEngineCallback.CC.$default$onPrepared(this, tTVideoEngine);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                                    VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                                    VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                                    VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onVideoStatusException(int i) {
                                    VideoEngineCallback.CC.$default$onVideoStatusException(this, i);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onCompletion(TTVideoEngine tTVideoEngine) {
                                    VideoEngineCallback.CC.$default$onCompletion(this, tTVideoEngine);
                                    C21246717yY c21246717yY = this.a;
                                    InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd = c21246717yY.c;
                                    if (interfaceC657960Pkd != 0) {
                                        interfaceC657960Pkd.LIZ(c21246717yY.a);
                                    }
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onRenderStart(TTVideoEngine tTVideoEngine) {
                                    VideoEngineCallback.CC.$default$onRenderStart(this, tTVideoEngine);
                                    C21246717yY c21246717yY = this.a;
                                    InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf = c21246717yY.f;
                                    if (interfaceC657980Pkf != 0) {
                                        interfaceC657980Pkf.LIZ(c21246717yY.a);
                                    }
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onError(Error error) {
                                    VideoEngineCallback.CC.$default$onError(this, error);
                                    C21246717yY c21246717yY = this.a;
                                    InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = c21246717yY.e;
                                    if (interfaceC657970Pke != 0) {
                                        C658060Pkn<T> c658060Pkn = c21246717yY.a;
                                        Intrinsics.checkNotNull(error);
                                        interfaceC657970Pke.LIZ(error.code, error.internalCode, error.description, c658060Pkn);
                                    }
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onABRPredictBitrate(int i, int i2) {
                                    VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                                    VideoEngineCallback.CC.$default$onBufferingUpdate(this, tTVideoEngine, i);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
                                    VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onFrameDraw(int i, Map<Object, Object> map) {
                                    VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                                    VideoEngineCallback.CC.$default$onLoadStateChanged(this, tTVideoEngine, i);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                                    VideoEngineCallback.CC.$default$onPlaybackStateChanged(this, tTVideoEngine, i);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onSARChanged(int i, int i2) {
                                    VideoEngineCallback.CC.$default$onSARChanged(this, i, i2);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
                                    VideoEngineCallback.CC.$default$onStreamChanged(this, tTVideoEngine, i);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onVideoStreamBitrateChanged(Resolution resolution, int i) {
                                    VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onVideoURLRouteFailed(Error error, String str) {
                                    VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onBufferStart(int i, int i2, int i3) {
                                    VideoEngineCallback.CC.$default$onBufferStart(this, i, i2, i3);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                                    VideoEngineCallback.CC.$default$onVideoSizeChanged(this, tTVideoEngine, i, i2);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                                    return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
                                }

                                @Override // com.ss.ttvideoengine.VideoEngineCallback
                                public final void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map<Integer, String> map) {
                                    VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j, j2, map);
                                }
                            };
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void seekTo(int i) {
                            TTVideoEngine tTVideoEngine = this.g;
                            if (tTVideoEngine != null) {
                                tTVideoEngine.seekTo(i, null);
                            }
                        }
                    };
                } else {
                    c1frc = new C658060Pkn<C2401231IsY>(context) { // from class: X.1IsY
                        public final Context g;
                        public C2401191IsU h;
                        public final AnonymousClass1830 i;
                        public final C212634182z j;
                        public final AnonymousClass1831 k;
                        public final AnonymousClass1832 l;

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void LIZIZ() {
                            this.h.setScreenOnWhilePlaying(true);
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final String LJI() {
                            return C2401231IsY.class.getSimpleName();
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final int getCurrentPosition() {
                            return this.h.getCurrentPosition();
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final boolean isPlaying() {
                            return this.h.isPlaying();
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void pause() {
                            this.h.pause();
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void prepareAsync() {
                            this.h.prepareAsync();
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void release() {
                            this.h.release();
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void reset() {
                            this.h.reset();
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void start() {
                            this.h.start();
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void stop() {
                            this.h.stop();
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final VideoInfo getVideoInfo() {
                            return new VideoInfo(this.h.getVideoWidth(), this.h.getVideoHeight(), this.h.getDuration());
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void LIZLLL() throws Exception {
                            TTPlayerConfiger.setValue(2, true);
                            TTPlayerConfiger.setValue(1, true);
                            TTPlayerConfiger.setValue(11, true);
                            C2401191IsU c2401191IsULIZ = C2401191IsU.LIZ(this.g);
                            if (c2401191IsULIZ == null) {
                                TTPlayerConfiger.setValue(2, true);
                                TTPlayerConfiger.setValue(1, true);
                                TTPlayerConfiger.setValue(11, true);
                                c2401191IsULIZ = C2401191IsU.LIZ(this.g);
                                if (c2401191IsULIZ == null || c2401191IsULIZ.isOSPlayer()) {
                                    throw new Exception("create ttplayer failure");
                                }
                            }
                            this.h = c2401191IsULIZ;
                            c2401191IsULIZ.setIntOption(36, 1);
                            this.h.setIntOption(293, 1);
                            this.h.setIntOption(143, 1);
                            this.h.setOnPreparedListener(this.i);
                            this.h.setOnErrorListener(this.j);
                            this.h.setOnCompletionListener(this.k);
                            this.h.setOnInfoListener(this.l);
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void seekTo(int i) {
                            this.h.seekTo(i);
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void setLooping(boolean z3) {
                            this.h.setLooping(z3);
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void setSurface(Surface surface) {
                            this.h.setSurface(surface);
                        }

                        @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                        public final void setDataSource(String str) {
                            if (this.h.isPlaying()) {
                                this.h.stop();
                            }
                            this.h.reset();
                            this.h.setDataSource(this.g, Uri.parse(str));
                        }

                        /* JADX WARN: Type inference failed for: r0v0, types: [X.1830] */
                        /* JADX WARN: Type inference failed for: r0v1, types: [X.182z] */
                        /* JADX WARN: Type inference failed for: r0v2, types: [X.1831] */
                        /* JADX WARN: Type inference failed for: r0v3, types: [X.1832] */
                        {
                            super(context);
                            this.i = new MediaPlayer.OnPreparedListener() { // from class: X.1830
                                @Override // com.ss.ttm.player.MediaPlayer.OnPreparedListener
                                public final void onPrepared(MediaPlayer mediaPlayer) {
                                    C2401231IsY c2401231IsY = this.a;
                                    InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = c2401231IsY.d;
                                    if (interfaceC657990Pkg != 0) {
                                        interfaceC657990Pkg.LIZ(c2401231IsY.a);
                                    }
                                }
                            };
                            this.j = new MediaPlayer.OnErrorListener() { // from class: X.182z
                                @Override // com.ss.ttm.player.MediaPlayer.OnErrorListener
                                public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                                    C2401231IsY c2401231IsY = this.a;
                                    InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = c2401231IsY.e;
                                    if (interfaceC657970Pke != 0) {
                                        interfaceC657970Pke.LIZ(i, i2, "TTMediaPlayer on error", c2401231IsY.a);
                                        return false;
                                    }
                                    return false;
                                }
                            };
                            this.k = new MediaPlayer.OnCompletionListener() { // from class: X.1831
                                @Override // com.ss.ttm.player.MediaPlayer.OnCompletionListener
                                public final void onCompletion(MediaPlayer mediaPlayer) {
                                    C2401231IsY c2401231IsY = this.a;
                                    InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd = c2401231IsY.c;
                                    if (interfaceC657960Pkd != 0) {
                                        interfaceC657960Pkd.LIZ(c2401231IsY.a);
                                    }
                                }
                            };
                            this.l = new MediaPlayer.OnInfoListener() { // from class: X.1832
                                @Override // com.ss.ttm.player.MediaPlayer.OnInfoListener
                                public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                                    C2401231IsY c2401231IsY = this.a;
                                    if (i == 3) {
                                        InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf = c2401231IsY.f;
                                        if (interfaceC657980Pkf != 0) {
                                            interfaceC657980Pkf.LIZ(c2401231IsY.a);
                                            return false;
                                        }
                                        return false;
                                    }
                                    c2401231IsY.getClass();
                                    return false;
                                }
                            };
                            this.g = context;
                        }
                    };
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.ad3.alp.alp6", "g", "java/lang/Exception", ProfileManager.VERSION);
                c1frc = new C1FRC();
            }
            C2354571GzU c2354571GzU = new C2354571GzU(c2339031GaQ, c1frc);
            C21406618jF c21406618jF = new C21406618jF(c2354571GzU, z);
            c2354571GzU.h = c21406618jF.g;
            c2354571GzU.LIZIZ(c21406618jF.h);
            c2354571GzU.v = c21406618jF.i;
            return c21406618jF;
        }
        return null;
    }
}
