package X;

import Y.ARunnableS376S0100000_40;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.utils.Error;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13XZ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13XZ extends C20049813Qf {
    public Surface c;
    public boolean d;
    public int e;

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJJJI() {
        this.c = null;
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJIIJ() {
        String str;
        HashMap map = new HashMap();
        if (this.d) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_surfaceview", str);
        return map;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILIIL() {
        final C13XJ player = this.b.getPlayer();
        if (player == null) {
            return;
        }
        player.LIZ(new VideoEngineCallback() { // from class: X.13Xe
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
            public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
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
            public final void onRefreshSurface(TTVideoEngine tTVideoEngine) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRefreshSurface(), curSurface = ");
                    C13XZ c13xz = this.b;
                    Surface surface = c13xz.c;
                    c13xz.getClass();
                    sb.append(C13XX.LJIIIIZZ(surface));
                    sb.append(", mark it use native render");
                    PlayerLog.LIZIZ("S_RefreshSurfaceHelper", StringBuilderCache.release(sb));
                }
                if (this.b.c == null) {
                    return;
                }
                if (PlayerSettingCenter.isEnableSetSurfaceOptimize()) {
                    C13XX.LJI(this.b.c, true);
                } else {
                    if (!PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze()) {
                        return;
                    }
                    C13XX.LIZ(this.b.c, true);
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onRenderStart(TTVideoEngine tTVideoEngine) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                Surface surface;
                if (PlayerSettingCenter.getTryFixNativeRenderSurfaceViewErrorNew() && this.b.d) {
                    boolean z = true;
                    if (player.getIntOption(1071) != 1) {
                        z = false;
                    }
                    if (PlayerLog.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onRenderStart() isUseNativeRender = ");
                        sb.append(z);
                        sb.append(", surface = ");
                        C13XZ c13xz = this.b;
                        Surface surface2 = c13xz.c;
                        c13xz.getClass();
                        sb.append(C13XX.LJIIIIZZ(surface2));
                        sb.append(", rendertype = ");
                        sb.append(player.getIntOption(1071));
                        PlayerLog.LIZIZ("S_RefreshSurfaceHelper", StringBuilderCache.release(sb));
                    }
                    if (PlayerSettingCenter.isEnableSetSurfaceOptimize() && (surface = this.b.c) != null) {
                        C13XX.LJI(surface, z);
                        return;
                    }
                    Surface surface3 = this.b.c;
                    if (surface3 != null) {
                        C13XX.LIZ(surface3, z);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
            /* JADX WARN: Type inference failed for: r0v16, types: [X.13Xc] */
            @Override // com.ss.ttvideoengine.VideoEngineCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int onSetSurface(com.ss.ttvideoengine.TTVideoEngine r9, com.ss.texturerender.VideoSurface r10, android.view.Surface r11) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
                /*
                    Method dump skipped, instructions count: 381
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20067913Xe.onSetSurface(com.ss.ttvideoengine.TTVideoEngine, com.ss.texturerender.VideoSurface, android.view.Surface):int");
            }
        });
    }

    @Override // X.C20049813Qf, X.C13X4
    public final Map<String, String> LJJJJLL() {
        String str;
        HashMap map = new HashMap();
        if (this.d) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_surfaceview", str);
        return map;
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJII() {
        C13XJ player;
        if (PlayerSettingCenter.isEnableSetSurfaceOptimize() || (player = this.b.getPlayer()) == null) {
            return;
        }
        int intOption = player.getIntOption(43);
        boolean z = this.b.LJJJJL().LJJII;
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBeforeStop. codecName = ");
            sb.append(intOption);
            sb.append(", isConfigNativeWindow = ");
            sb.append(z);
            PlayerLog.LIZIZ("S_RefreshSurfaceHelper", StringBuilderCache.release(sb));
        }
        if (z && intOption != 2) {
            Surface surface = this.c;
            this.c = null;
            if (surface == null) {
                return;
            }
            if (PlayerLog.LIZ) {
                PlayerLog.LIZIZ("S_RefreshSurfaceHelper", "onBeforeStop. do refresh surface");
            }
            if (!(surface instanceof InterfaceC20067813Xd) && PlayerSettingCenter.getTryFixNativeRenderSurfaceViewError() && !PlayerSettingCenter.getTryFixNativeRenderSurfaceViewErrorNew()) {
                SurfaceHolder surfaceHolderLIZIZ = C13XX.LIZIZ(surface);
                InterfaceC20067813Xd interfaceC20067813Xd = C13XX.LIZJ.get(surface);
                if (PlayerLog.LIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onBeforeStop. holder = ");
                    sb2.append(surfaceHolderLIZIZ);
                    sb2.append(", listener = ");
                    sb2.append(interfaceC20067813Xd);
                    PlayerLog.LIZIZ("S_RefreshSurfaceHelper", StringBuilderCache.release(sb2));
                }
                if (surfaceHolderLIZIZ != null && interfaceC20067813Xd != null) {
                    interfaceC20067813Xd.LJJI("EngineRefreshSurfaceHelper: NativeWindow");
                }
            }
        }
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJJJIZL() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C13XJ player;
        Surface surface;
        boolean z;
        Surface surface2;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (PlayerSettingCenter.isEnableSetSurfaceOptimize()) {
            final C13XJ player2 = this.b.getPlayer();
            if (player2 != null && (surface2 = this.c) != null && this.d) {
                C13XY c13xyLIZJ = C13XX.LIZJ(surface2);
                if (c13xyLIZJ != null) {
                    z2 = c13xyLIZJ.LIZ;
                } else {
                    z2 = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                if (player2.getIntOption(1071) == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (PlayerSettingCenter.isEnableRefreshSurfaceDebugBeforeStartPlay()) {
                    boolValueOf = Boolean.TRUE;
                    z3 = false;
                }
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onBeforeStartNew, engine = ");
                    sb.append(player2);
                    sb.append(", curSurface = ");
                    sb.append(C13Y0.LJ(this.c));
                    sb.append(", isLastUseNativeRender = ");
                    sb.append(boolValueOf);
                    sb.append(", isThisTimeUseNativeRender = ");
                    sb.append(z3);
                    PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
                }
                if (boolValueOf.booleanValue()) {
                    if (!z3) {
                        if (PlayerLog.LIZ) {
                            PlayerLog.LIZIZ("SurfaceView", "onBeforeStartNew, will call refreshSurfaceDirectly");
                        }
                        Surface surface3 = this.c;
                        InterfaceC20178913qi interfaceC20178913qi = new InterfaceC20178913qi() { // from class: X.13Xa
                            @Override // X.InterfaceC20178913qi
                            public final void LIZ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                                this.LIZ.LJFF(player2);
                            }
                        };
                        TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
                        QmiHandler.setName2(transmitHandler, "EngineRefreshSurfaceHelper_onBeforeStartNew");
                        TransmitHandler transmitHandler2 = transmitHandler;
                        C13XY c13xyLIZJ2 = C13XX.LIZJ(surface3);
                        if (c13xyLIZJ2 != null) {
                            c13xyLIZJ2.LIZIZ(transmitHandler2, interfaceC20178913qi);
                        }
                        C13XX.LJI(this.c, false);
                        return;
                    }
                    return;
                }
                if (!z3) {
                    return;
                }
                if (PlayerLog.LIZ) {
                    PlayerLog.LIZIZ("SurfaceView", "onBeforeStartNew, set cursurface used nativerender");
                }
                C13XX.LJI(this.c, true);
                return;
            }
            return;
        }
        if (PlayerSettingCenter.getTryFixNativeRenderSurfaceViewErrorNew() && this.d && (player = this.b.getPlayer()) != null && (surface = this.c) != null) {
            Boolean bool = C13XX.LIZIZ.get(surface);
            if (PlayerLog.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onBeforeStart. last use native render = ");
                sb2.append(bool);
                sb2.append(", curSurface = ");
                sb2.append(C13Y0.LJ(this.c));
                PlayerLog.LIZIZ("S_RefreshSurfaceHelper", StringBuilderCache.release(sb2));
            }
            int intOption = player.getIntOption(43);
            if (this.b.LJJJJL().LJJII && intOption != 2) {
                z = true;
            } else {
                z = false;
            }
            if (player.getIntOption(1071) == 1) {
                z4 = true;
            }
            if (bool != null && bool.booleanValue()) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onBeforeStart. this time use native render = ");
                    sb3.append(z);
                    sb3.append(", isThisTimeUseNativeRenderNew = ");
                    sb3.append(z4);
                    PlayerLog.LIZIZ("S_RefreshSurfaceHelper", StringBuilderCache.release(sb3));
                }
                if ((!PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze() && !z) || (PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze() && !z4)) {
                    SurfaceHolder surfaceHolderLIZIZ = C13XX.LIZIZ(this.c);
                    Surface surface4 = this.c;
                    Intrinsics.checkNotNullParameter(surface4, "surface");
                    InterfaceC20067813Xd interfaceC20067813Xd = C13XX.LIZJ.get(surface4);
                    if (surfaceHolderLIZIZ != null && interfaceC20067813Xd != null) {
                        if (PlayerLog.LIZ) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("onBeforeStart. will dorefreshSurface, surface = ");
                            sb4.append(C13Y0.LJ(this.c));
                            PlayerLog.LIZIZ("S_RefreshSurfaceHelper", StringBuilderCache.release(sb4));
                        }
                        this.a.post(new ARunnableS376S0100000_40(interfaceC20067813Xd, 10));
                        C13XX.LJFF(this.c);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze() || !z4) {
                return;
            }
            if (PlayerLog.LIZ) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onBeforeStart， use native render this time, set flag, surface = ");
                sb5.append(C13Y0.LJ(this.c));
                PlayerLog.LIZIZ("S_RefreshSurfaceHelper", StringBuilderCache.release(sb5));
            }
            Surface surface5 = this.c;
            if (surface5 == null) {
                return;
            }
            C13XX.LIZ(surface5, true);
        }
    }

    public C13XZ(InterfaceC20049613Qd interfaceC20049613Qd) {
        super(interfaceC20049613Qd);
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJLIIIJILLIZJL(boolean z) {
        this.c = null;
    }

    public final void LJFF(C13XJ c13xj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        SurfaceHolder surfaceHolderLIZ;
        if (c13xj != null && !c13xj.isReleased()) {
            if (PlayerLog.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setSurfaceHolderAfterRefreshSurface, the surface is recreated, set the surface again, curSurface = ");
                sb.append(C13Y0.LJ(this.c));
                PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
            }
            C13XY c13xyLIZJ = C13XX.LIZJ(this.c);
            if (c13xyLIZJ != null && (surfaceHolderLIZ = c13xyLIZJ.LIZ()) != null) {
                c13xj.setSurfaceHolder(surfaceHolderLIZ);
            }
        }
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJIILJJIL(Surface surface) {
        C13XY c13xyLIZJ;
        this.c = surface;
        if (surface != null) {
            boolean z = false;
            if (!PlayerSettingCenter.isEnableSetSurfaceOptimize() ? C13XX.LIZIZ(surface) != null : !((c13xyLIZJ = C13XX.LIZJ(surface)) == null || c13xyLIZJ.LIZ() == null)) {
                z = true;
            }
            this.d = z;
        }
    }
}
