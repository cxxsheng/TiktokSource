package X;

import android.content.Context;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.util.alphaplayer.ComplianceAlphaPlayerEngineTypeSettings;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;

/* renamed from: X.15Iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20540115Iu {
    public static C2354571GzU LIZ(C2339031GaQ c2339031GaQ, final Context context) {
        if (!((Boolean) ComplianceAlphaPlayerEngineTypeSettings.LIZ.getValue()).booleanValue()) {
            return new C2354571GzU(c2339031GaQ, new C1FRC());
        }
        try {
            return new C2354571GzU(c2339031GaQ, new C658060Pkn<C21245617yN>(context) { // from class: X.17yN
                public TTVideoEngine g;
                public final C212625182q h;

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void LIZIZ() {
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final String LJI() {
                    return "TTEnginePlayerImpl";
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void reset() {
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
                    this.d.LIZ(this);
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void release() {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.release();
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
                public final void LIZLLL() throws Exception {
                    TTVideoEngine tTVideoEngine = new TTVideoEngine(this.b, 0);
                    this.g = tTVideoEngine;
                    if (!tTVideoEngine.isSystemPlayer()) {
                        this.g.setIntOption(4, 1);
                        this.g.setListener(this.h);
                        return;
                    }
                    throw new Exception("create ttVideoEngine failure");
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final VideoInfo getVideoInfo() {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        return new VideoInfo(tTVideoEngine.getVideoWidth(), this.g.getVideoHeight(), this.g.getDuration());
                    }
                    return new VideoInfo(0, 0, 0);
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setDataSource(String str) {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.setLocalURL(str);
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setLooping(boolean z) {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.setLooping(z);
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setSurface(Surface surface) {
                    TTVideoEngine tTVideoEngine = this.g;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.setSurface(surface);
                    }
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [X.182q] */
                {
                    super(context);
                    this.h = new VideoEngineListener() { // from class: X.182q
                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                            VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onPrepare(TTVideoEngine tTVideoEngine) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                            VideoEngineListener.CC.$default$onRefreshSurface(this, tTVideoEngine);
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                            return VideoEngineListener.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                            VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onVideoStatusException(int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onCompletion(TTVideoEngine tTVideoEngine) {
                            C21245617yN c21245617yN = this.a;
                            InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd = c21245617yN.c;
                            if (interfaceC657960Pkd != 0) {
                                interfaceC657960Pkd.LIZ(c21245617yN.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onPrepared(TTVideoEngine tTVideoEngine) {
                            C21245617yN c21245617yN = this.a;
                            InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = c21245617yN.d;
                            if (interfaceC657990Pkg != 0) {
                                interfaceC657990Pkg.LIZ(c21245617yN.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public void onRenderStart(TTVideoEngine tTVideoEngine) {
                            C21245617yN c21245617yN = this.a;
                            InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf = c21245617yN.f;
                            if (interfaceC657980Pkf != 0) {
                                interfaceC657980Pkf.LIZ(c21245617yN.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onError(Error error) {
                            C21245617yN c21245617yN = this.a;
                            InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = c21245617yN.e;
                            if (interfaceC657970Pke != 0) {
                                interfaceC657970Pke.LIZ(error.code, error.internalCode, error.description, c21245617yN.a);
                            }
                        }
                    };
                    this.b = context;
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.uti.alp.alp2", "cplcon25", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new C2354571GzU(c2339031GaQ, new C1FRC());
        }
    }
}
