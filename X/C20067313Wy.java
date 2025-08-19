package X;

import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20067313Wy extends C20049813Qf {
    public final String c;
    public Surface d;
    public boolean e;

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJJJI() {
        this.d = null;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        final C13XJ player = this.b.getPlayer();
        if (player != null) {
            player.LIZ(new VideoEngineCallback() { // from class: X.0QZy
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
                public final /* synthetic */ void onBufferEnd(int i) {
                    VideoEngineCallback.CC.$default$onBufferEnd(this, i);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onBufferStart(int i, int i2, int i3) {
                    VideoEngineCallback.CC.$default$onBufferStart(this, i, i2, i3);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                    VideoEngineCallback.CC.$default$onBufferingUpdate(this, tTVideoEngine, i);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onCompletion(TTVideoEngine tTVideoEngine) {
                    VideoEngineCallback.CC.$default$onCompletion(this, tTVideoEngine);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
                    VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onError(Error error) {
                    VideoEngineCallback.CC.$default$onError(this, error);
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
                public final /* synthetic */ void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                    VideoEngineCallback.CC.$default$onPlaybackStateChanged(this, tTVideoEngine, i);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onPrepare(TTVideoEngine tTVideoEngine) {
                    VideoEngineCallback.CC.$default$onPrepare(this, tTVideoEngine);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onPrepared(TTVideoEngine tTVideoEngine) {
                    VideoEngineCallback.CC.$default$onPrepared(this, tTVideoEngine);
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
                public final void onRenderStart(TTVideoEngine tTVideoEngine) {
                    C20067313Wy c20067313Wy = this.a;
                    C13XJ c13xj = player;
                    c20067313Wy.getClass();
                    int intOption = c13xj.getIntOption(1071);
                    boolean z = true;
                    if (intOption != 1) {
                        z = false;
                    }
                    Surface surface = this.a.d;
                    if (surface != null) {
                        C13XX.LIZ(surface, z);
                    }
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                    if (PlayerSettingCenter.getFixTextureRefresh()) {
                        C20067313Wy c20067313Wy = this.a;
                        C13XJ c13xj = player;
                        c20067313Wy.getClass();
                        boolean z = true;
                        if (c13xj.getIntOption(1071) != 1) {
                            z = false;
                        }
                        Surface surface = this.a.d;
                        if (surface != null) {
                            C13XX.LIZ(surface, z);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onReadyForDisplay: player ");
                        sb.append(player);
                        sb.append(" engine ");
                        sb.append(tTVideoEngine);
                        sb.append(" isUseNativeRender: ");
                        sb.append(z);
                        StringBuilderCache.release(sb);
                    }
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                    if (videoSurface != null && surface != null) {
                        return C13YW.LIZIZ(Boolean.valueOf(this.a.LJFF("TextureRenderSetSurface", surface)));
                    }
                    return 0;
                }
            });
        }
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJJJIZL() {
        boolean z;
        boolean z2;
        Surface surface;
        Boolean bool;
        C13XJ player = this.b.getPlayer();
        if (player != null) {
            if (this.b.LJJJJL().LJJII && player.getIntOption(43) != 2) {
                z = true;
            } else {
                z = false;
            }
            if (player.getIntOption(1071) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((!PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze() && !z) || (PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze() && !z2)) {
                LJFF("StartWithoutNativeRender", this.d);
                return;
            }
            if (!PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze()) {
                return;
            }
            Surface surface2 = this.d;
            if ((surface2 != null && (bool = C13XX.LIZIZ.get(surface2)) != null && bool.booleanValue()) || (surface = this.d) == null) {
                return;
            }
            C13XX.LIZ(surface, true);
        }
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJLIIIJILLIZJL(boolean z) {
        this.d = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20067313Wy(InterfaceC20049613Qd info) {
        super(info);
        Intrinsics.checkNotNullParameter(info, "info");
        this.c = "T_RefreshSurfaceHelper";
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILJJIL(Surface surface) {
        boolean z;
        this.d = surface;
        if (surface != null) {
            if (C13XX.LIZIZ(surface) != null) {
                z = true;
            } else {
                z = false;
            }
            this.e = z;
        }
    }

    public final boolean LJFF(final String str, final Surface surface) {
        Surface surface2;
        boolean z;
        Boolean bool;
        if (PlayerSettingCenter.getPlayerKitFixSurfaceRefresh()) {
            if (surface != null && C13XX.LIZIZ(surface) == null) {
                z = false;
                surface2 = surface;
            }
            return false;
        }
        surface2 = this.d;
        z = this.e;
        if (z || surface == null || !Intrinsics.areEqual(surface2, surface) || surface2 == null || (bool = C13XX.LIZIZ.get(surface2)) == null || !bool.booleanValue() || !PlayerSettingCenter.isTryFixNativeRenderErrorOnTextureView() || !(surface instanceof InterfaceC20067813Xd)) {
            return false;
        }
        this.a.post(new Runnable() { // from class: X.13X8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC20067813Xd interfaceC20067813Xd = (InterfaceC20067813Xd) surface;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NativeRender: ");
                sb.append(str);
                sb.append(": call refreshSurface");
                interfaceC20067813Xd.LJJI(StringBuilderCache.release(sb));
            }
        });
        return true;
    }
}
