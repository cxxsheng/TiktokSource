package X;

import android.hardware.HardwareBuffer;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.PlayerEventHub;
import com.bytedance.android.livesdk.player.PlayerLoggerNextLiveData;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlRenderManager;
import com.bytedance.android.livesdk.player.surfacecontrol.SyncSurfaceControlRender;
import com.bytedance.android.livesdkapi.player.ISetSurfaceInterceptor;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ZXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905640ZXz extends C0ZY6 {
    public SyncSurfaceControlRender LIZ;
    public volatile SyncSurfaceControlRender LIZIZ;
    public final /* synthetic */ SurfaceControlRenderManager LIZJ;

    @Override // X.C0ZY6
    public final void LJFF() {
    }

    @Override // X.C0ZY6
    public final boolean LIZIZ() {
        if (this.LIZIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0ZY6
    public final SurfaceControl LIZ() {
        SyncSurfaceControlRender syncSurfaceControlRender = this.LIZ;
        if (syncSurfaceControlRender != null) {
            return syncSurfaceControlRender.LIZLLL();
        }
        return null;
    }

    @Override // X.C0ZY6
    public final void LIZJ() {
        SurfaceControlRenderManager surfaceControlRenderManager = this.LIZJ;
        synchronized (this) {
            if (this.LIZ == null) {
                SyncSurfaceControlRender syncSurfaceControlRenderLIZ = C0ZY8.LIZ(1, 1, "live-player-layer");
                if (syncSurfaceControlRenderLIZ != null) {
                    syncSurfaceControlRenderLIZ.LJ = 1;
                } else {
                    syncSurfaceControlRenderLIZ = null;
                }
                this.LIZ = syncSurfaceControlRenderLIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryCreate:");
                sb.append(this.LIZ);
                surfaceControlRenderManager.LJIILJJIL(StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.C0ZY6
    public final void LJ() {
        if (this.LIZ != null) {
            SurfaceControlRenderManager surfaceControlRenderManager = this.LIZJ;
            synchronized (this) {
                SyncSurfaceControlRender syncSurfaceControlRender = this.LIZ;
                if (syncSurfaceControlRender != null) {
                    syncSurfaceControlRender.LJI();
                }
                this.LIZ = null;
                SyncSurfaceControlRender syncSurfaceControlRender2 = this.LIZIZ;
                if (syncSurfaceControlRender2 != null) {
                    syncSurfaceControlRender2.LJFF();
                }
                this.LIZIZ = null;
                surfaceControlRenderManager.LJIILJJIL("tryRelease:");
            }
        }
    }

    @Override // X.C0ZY6
    public final boolean LJI() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        SurfaceControl surfaceControlLIZLLL;
        IRenderView iRenderViewLIZ;
        SyncSurfaceControlRender syncSurfaceControlRender;
        Object objLIZ;
        Surface surfaceLIZJ;
        Surface actualPlayerSurface;
        C905480ZXj playerContext;
        C905480ZXj playerContext2;
        ITTLivePlayer iTTLivePlayer;
        C905480ZXj playerContext3;
        Object objLIZ2;
        C905480ZXj playerContext4;
        IRenderView iRenderViewLIZ2;
        View selfView;
        C905480ZXj playerContext5;
        ITTLivePlayer iTTLivePlayer2;
        C905480ZXj playerContext6;
        C905480ZXj playerContext7;
        SyncSurfaceControlRender syncSurfaceControlRender2 = this.LIZ;
        Object objLIZ3 = null;
        Surface surfaceLIZJ2 = null;
        objLIZ3 = null;
        if (syncSurfaceControlRender2 != null) {
            surfaceControlLIZLLL = syncSurfaceControlRender2.LIZLLL();
        } else {
            surfaceControlLIZLLL = null;
        }
        if (surfaceControlLIZLLL != null) {
            LivePlayerClient livePlayerClient = this.LIZJ.a.get();
            if (livePlayerClient != null && (playerContext7 = livePlayerClient.getPlayerContext()) != null) {
                iRenderViewLIZ = playerContext7.LIZ();
            } else {
                iRenderViewLIZ = null;
            }
            if ((iRenderViewLIZ instanceof SurfaceView) && (syncSurfaceControlRender = this.LIZ) != null) {
                final SurfaceControlRenderManager surfaceControlRenderManager = this.LIZJ;
                if (this.LIZIZ != null) {
                    LivePlayerClient livePlayerClient2 = surfaceControlRenderManager.a.get();
                    if (livePlayerClient2 != null && (playerContext6 = livePlayerClient2.getPlayerContext()) != null) {
                        objLIZ2 = playerContext6.LIZ();
                    } else {
                        objLIZ2 = null;
                    }
                    Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type android.view.SurfaceView");
                    syncSurfaceControlRender.LJIIIIZZ((SurfaceView) objLIZ2);
                    LivePlayerClient livePlayerClient3 = surfaceControlRenderManager.a.get();
                    if (livePlayerClient3 != null && (playerContext5 = livePlayerClient3.getPlayerContext()) != null && (iTTLivePlayer2 = playerContext5.f2671m) != null) {
                        SyncSurfaceControlRender syncSurfaceControlRender3 = this.LIZ;
                        if (syncSurfaceControlRender3 != null) {
                            surfaceLIZJ2 = syncSurfaceControlRender3.LIZJ();
                        }
                        iTTLivePlayer2.setSurfaceDisplay(surfaceLIZJ2);
                    }
                    LivePlayerClient livePlayerClient4 = surfaceControlRenderManager.a.get();
                    if (livePlayerClient4 != null && (playerContext4 = livePlayerClient4.getPlayerContext()) != null && (iRenderViewLIZ2 = playerContext4.LIZ()) != null && (selfView = iRenderViewLIZ2.getSelfView()) != null) {
                        TimonTransmit.android_view_View_post(selfView, new Runnable() { // from class: X.0ZY1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C905480ZXj playerContext8;
                                ITTLivePlayer iTTLivePlayer3;
                                SyncSurfaceControlRender syncSurfaceControlRender4 = this.a.LIZIZ;
                                if (syncSurfaceControlRender4 != null) {
                                    syncSurfaceControlRender4.LJFF();
                                }
                                this.a.LIZIZ = null;
                                LivePlayerClient livePlayerClient5 = surfaceControlRenderManager.a.get();
                                if (livePlayerClient5 != null && (playerContext8 = livePlayerClient5.getPlayerContext()) != null && (iTTLivePlayer3 = playerContext8.f2671m) != null) {
                                    iTTLivePlayer3.a0(0);
                                }
                            }
                        });
                    }
                    surfaceControlRenderManager.LJIILJJIL("resetSurface1:");
                    return true;
                }
                LivePlayerClient livePlayerClient5 = surfaceControlRenderManager.a.get();
                if (livePlayerClient5 != null && (playerContext3 = livePlayerClient5.getPlayerContext()) != null) {
                    objLIZ = playerContext3.LIZ();
                } else {
                    objLIZ = null;
                }
                Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.view.SurfaceRenderView");
                if (Intrinsics.areEqual(LJIIIZ(syncSurfaceControlRender, (SurfaceView) objLIZ), Boolean.TRUE)) {
                    SyncSurfaceControlRender syncSurfaceControlRender4 = this.LIZ;
                    if (syncSurfaceControlRender4 != null && (surfaceLIZJ = syncSurfaceControlRender4.LIZJ()) != null) {
                        LivePlayerClient livePlayerClient6 = surfaceControlRenderManager.a.get();
                        if (livePlayerClient6 != null) {
                            actualPlayerSurface = livePlayerClient6.getActualPlayerSurface();
                        } else {
                            actualPlayerSurface = null;
                        }
                        if (!Intrinsics.areEqual(actualPlayerSurface, surfaceLIZJ)) {
                            LivePlayerClient livePlayerClient7 = surfaceControlRenderManager.a.get();
                            if (livePlayerClient7 != null && (playerContext2 = livePlayerClient7.getPlayerContext()) != null && (iTTLivePlayer = playerContext2.f2671m) != null) {
                                iTTLivePlayer.resetSurface(surfaceLIZJ);
                            }
                            LivePlayerClient livePlayerClient8 = surfaceControlRenderManager.a.get();
                            if (livePlayerClient8 != null && (playerContext = livePlayerClient8.getPlayerContext()) != null) {
                                objLIZ3 = playerContext.LIZ();
                            }
                            Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type android.view.SurfaceView");
                            syncSurfaceControlRender.LJIIIIZZ((SurfaceView) objLIZ3);
                        }
                    }
                    surfaceControlRenderManager.LJIILJJIL("resetSurface2:");
                    return true;
                }
            }
        }
        this.LIZJ.LJIILJJIL("resetSurfaceIgnore:");
        return false;
    }

    public C905640ZXz(SurfaceControlRenderManager surfaceControlRenderManager) {
        this.LIZJ = surfaceControlRenderManager;
    }

    @Override // X.C0ZY6
    public final boolean LJIIIIZZ(SurfaceHolder surfaceHolder) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        SurfaceControl surfaceControlLIZLLL;
        C905480ZXj playerContext;
        SyncSurfaceControlRender syncSurfaceControlRender = this.LIZ;
        IRenderView iRenderViewLIZ = null;
        if (syncSurfaceControlRender != null) {
            surfaceControlLIZLLL = syncSurfaceControlRender.LIZLLL();
        } else {
            surfaceControlLIZLLL = null;
        }
        if (surfaceControlLIZLLL != null && surfaceHolder != null) {
            if (surfaceHolder instanceof SurfaceHolderC452100HhN) {
                LJIIJ(surfaceHolder, null);
                return true;
            }
            LivePlayerClient livePlayerClient = this.LIZJ.a.get();
            if (livePlayerClient != null && (playerContext = livePlayerClient.getPlayerContext()) != null) {
                iRenderViewLIZ = playerContext.LIZ();
            }
            Intrinsics.checkNotNull(iRenderViewLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.view.SurfaceRenderView");
            LJIIJ(surfaceHolder, (SurfaceRenderView) iRenderViewLIZ);
            return true;
        }
        this.LIZJ.LJIILJJIL("setDisplayIgnore:");
        return false;
    }

    public static Boolean LJIIIZ(SyncSurfaceControlRender syncSurfaceControlRender, SurfaceView surfaceView) {
        boolean z;
        if (syncSurfaceControlRender == null) {
            return null;
        }
        if (syncSurfaceControlRender.LIZLLL() != null && !Intrinsics.areEqual(syncSurfaceControlRender.LIZIZ(), surfaceView.getSurfaceControl())) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // X.C0ZY6
    public final void LJII(int i, int i2) {
        if (this.LIZ != null) {
            synchronized (this) {
                SyncSurfaceControlRender syncSurfaceControlRender = this.LIZ;
                if (syncSurfaceControlRender != null) {
                    syncSurfaceControlRender.LJII(i, i2);
                }
            }
        }
    }

    public final void LJIIJ(SurfaceHolder surfaceHolder, SurfaceRenderView surfaceRenderView) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ITTLivePlayer iTTLivePlayer;
        ISetSurfaceInterceptor.MODE modeLIZ;
        Surface surfaceLIZJ;
        Surface actualPlayerSurface;
        LivePlayerClient livePlayerClient;
        C905480ZXj playerContext;
        ITTLivePlayer iTTLivePlayer2;
        LivePlayerClient livePlayerClient2;
        LivePlayerClient livePlayerClient3;
        LivePlayerClient livePlayerClient4;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        LivePlayerClient livePlayerClient5;
        C0ZOY c0zoyGameExtraRenderController;
        LivePlayerClient livePlayerClient6;
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        Pair<Integer, Integer> videoSize;
        Pair<Integer, Integer> videoSize2;
        Pair<Integer, Integer> videoSize3;
        Pair<Integer, Integer> videoSize4;
        C905480ZXj playerContext2;
        ITTLivePlayer iTTLivePlayer3;
        ISetSurfaceInterceptor iSetSurfaceInterceptorW;
        C905480ZXj playerContext3;
        LivePlayerClient livePlayerClient7 = this.LIZJ.a.get();
        Surface surfaceLIZJ2 = null;
        SyncSurfaceControlRender syncSurfaceControlRender = null;
        if (livePlayerClient7 != null && (playerContext3 = livePlayerClient7.getPlayerContext()) != null) {
            iTTLivePlayer = playerContext3.f2671m;
        } else {
            iTTLivePlayer = null;
        }
        LivePlayerClient livePlayerClient8 = this.LIZJ.a.get();
        if (livePlayerClient8 != null && (playerContext2 = livePlayerClient8.getPlayerContext()) != null && (iTTLivePlayer3 = playerContext2.f2671m) != null && (iSetSurfaceInterceptorW = iTTLivePlayer3.W()) != null) {
            LivePlayerClient livePlayerClient9 = this.LIZJ.a.get();
            Intrinsics.checkNotNull(livePlayerClient9);
            modeLIZ = iSetSurfaceInterceptorW.LIZ(livePlayerClient9);
        } else {
            modeLIZ = null;
        }
        if (modeLIZ == ISetSurfaceInterceptor.MODE.ADD) {
            SurfaceControlRenderManager surfaceControlRenderManager = this.LIZJ;
            if (surfaceControlRenderManager.c && (livePlayerClient2 = surfaceControlRenderManager.a.get()) != null && !livePlayerClient2.isTextureRender() && (livePlayerClient3 = this.LIZJ.a.get()) != null && !livePlayerClient3.isVrLive() && (livePlayerClient4 = this.LIZJ.a.get()) != null && (iLivePlayerExtraRenderControllerExtraRenderController = livePlayerClient4.extraRenderController()) != null && !iLivePlayerExtraRenderControllerExtraRenderController.isEnable() && (livePlayerClient5 = this.LIZJ.a.get()) != null && (c0zoyGameExtraRenderController = livePlayerClient5.gameExtraRenderController()) != null && !c0zoyGameExtraRenderController.isEnable() && (livePlayerClient6 = this.LIZJ.a.get()) != null && (interfaceC903120ZOhMultiRenderController = livePlayerClient6.multiRenderController()) != null && !interfaceC903120ZOhMultiRenderController.isEnable()) {
                if (this.LIZIZ == null) {
                    LivePlayerClient livePlayerClient10 = this.LIZJ.a.get();
                    if (livePlayerClient10 != null && (videoSize4 = livePlayerClient10.getVideoSize()) != null) {
                        iIntValue = videoSize4.getFirst().intValue();
                    } else {
                        iIntValue = 1;
                    }
                    LivePlayerClient livePlayerClient11 = this.LIZJ.a.get();
                    if (livePlayerClient11 != null && (videoSize3 = livePlayerClient11.getVideoSize()) != null) {
                        iIntValue2 = videoSize3.getSecond().intValue();
                    } else {
                        iIntValue2 = 1;
                    }
                    SyncSurfaceControlRender syncSurfaceControlRenderLIZ = C0ZY8.LIZ(iIntValue, iIntValue2, "live-double-layer");
                    if (syncSurfaceControlRenderLIZ != null) {
                        SurfaceControlRenderManager surfaceControlRenderManager2 = this.LIZJ;
                        syncSurfaceControlRenderLIZ.LJ = 2;
                        LivePlayerClient livePlayerClient12 = surfaceControlRenderManager2.a.get();
                        if (livePlayerClient12 != null && (videoSize2 = livePlayerClient12.getVideoSize()) != null) {
                            iIntValue3 = videoSize2.getFirst().intValue();
                        } else {
                            iIntValue3 = 1;
                        }
                        LivePlayerClient livePlayerClient13 = surfaceControlRenderManager2.a.get();
                        if (livePlayerClient13 != null && (videoSize = livePlayerClient13.getVideoSize()) != null) {
                            iIntValue4 = videoSize.getSecond().intValue();
                        } else {
                            iIntValue4 = 1;
                        }
                        syncSurfaceControlRenderLIZ.LJII(iIntValue3, iIntValue4);
                        syncSurfaceControlRenderLIZ.LJIIIIZZ(surfaceRenderView);
                        syncSurfaceControlRender = syncSurfaceControlRenderLIZ;
                    }
                    this.LIZIZ = syncSurfaceControlRender;
                    this.LIZJ.LJIILL();
                    LivePlayerClient livePlayerClient14 = this.LIZJ.a.get();
                    if (livePlayerClient14 != null) {
                        livePlayerClient14.registerPlayerFeature(IPlayerFeature.LIZ.featureIntValue("use_hwb_dbr", 1, 1));
                    }
                    this.LIZJ.LJIILJJIL("updateRenderView doubleRender:");
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(LJIIIZ(this.LIZ, surfaceRenderView), Boolean.TRUE)) {
                if (iTTLivePlayer != null) {
                    SyncSurfaceControlRender syncSurfaceControlRender2 = this.LIZ;
                    if (syncSurfaceControlRender2 != null) {
                        surfaceLIZJ2 = syncSurfaceControlRender2.LIZJ();
                    }
                    iTTLivePlayer.setSurfaceDisplay(surfaceLIZJ2);
                }
                SyncSurfaceControlRender syncSurfaceControlRender3 = this.LIZ;
                if (syncSurfaceControlRender3 != null) {
                    syncSurfaceControlRender3.LJIIIIZZ(surfaceRenderView);
                }
                this.LIZJ.LJIILJJIL("updateRenderView setDisplay 0");
                return;
            }
            LivePlayerClient livePlayerClient15 = this.LIZJ.a.get();
            if (livePlayerClient15 != null && !livePlayerClient15.isTextureRender() && (livePlayerClient = this.LIZJ.a.get()) != null && (playerContext = livePlayerClient.getPlayerContext()) != null && (iTTLivePlayer2 = playerContext.f2671m) != null) {
                iTTLivePlayer2.setSetSurfaceInterceptor(null);
            }
            if (iTTLivePlayer != null) {
                iTTLivePlayer.o0(surfaceHolder, false);
            }
            this.LIZJ.LJIILJJIL("updateRenderView setDisplay 1");
            return;
        }
        if (Intrinsics.areEqual(LJIIIZ(this.LIZ, surfaceRenderView), Boolean.TRUE)) {
            SyncSurfaceControlRender syncSurfaceControlRender4 = this.LIZ;
            if (syncSurfaceControlRender4 != null) {
                surfaceLIZJ = syncSurfaceControlRender4.LIZJ();
            } else {
                surfaceLIZJ = null;
            }
            LivePlayerClient livePlayerClient16 = this.LIZJ.a.get();
            if (livePlayerClient16 != null) {
                actualPlayerSurface = livePlayerClient16.getActualPlayerSurface();
            } else {
                actualPlayerSurface = null;
            }
            if (!Intrinsics.areEqual(actualPlayerSurface, surfaceLIZJ) && iTTLivePlayer != null) {
                iTTLivePlayer.o0(null, false);
                iTTLivePlayer.setSurfaceDisplay(surfaceLIZJ);
            }
            SyncSurfaceControlRender syncSurfaceControlRender5 = this.LIZ;
            if (syncSurfaceControlRender5 != null) {
                syncSurfaceControlRender5.LJIIIIZZ(surfaceRenderView);
            }
            this.LIZJ.LJIILJJIL("updateRenderView mainShow:");
            return;
        }
        if (iTTLivePlayer != null) {
            iTTLivePlayer.o0(surfaceHolder, false);
        }
        this.LIZJ.LJIILJJIL("updateRenderView setDisplay2:");
    }

    @Override // X.C0ZY6
    public final boolean LIZLLL(HardwareBuffer hardwareBuffer, int[] roi, int i) {
        LivePlayerClient livePlayerClient;
        C905480ZXj playerContext;
        IRenderView iRenderViewLIZ;
        View selfView;
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        Intrinsics.checkNotNullParameter(roi, "roi");
        if (roi.length >= 4) {
            SurfaceControlRenderManager surfaceControlRenderManager = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHWBDrawFrame: ");
            sb.append(hardwareBuffer);
            sb.append(' ');
            sb.append(i);
            surfaceControlRenderManager.LJIILJJIL(StringBuilderCache.release(sb));
            SyncSurfaceControlRender syncSurfaceControlRender = this.LIZIZ;
            if (syncSurfaceControlRender != null) {
                syncSurfaceControlRender.LJIIIZ(hardwareBuffer, roi[2], roi[3], i);
            }
            SyncSurfaceControlRender syncSurfaceControlRender2 = this.LIZIZ;
            if (syncSurfaceControlRender2 != null && syncSurfaceControlRender2.LJIIIZ == 2 && (livePlayerClient = this.LIZJ.a.get()) != null && (playerContext = livePlayerClient.getPlayerContext()) != null && (iRenderViewLIZ = playerContext.LIZ()) != null && (selfView = iRenderViewLIZ.getSelfView()) != null) {
                final SurfaceControlRenderManager surfaceControlRenderManager2 = this.LIZJ;
                TimonTransmit.android_view_View_post(selfView, new Runnable() { // from class: X.0ZY3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C905480ZXj playerContext2;
                        PlayerEventHub playerEventHub;
                        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData;
                        LivePlayerClient livePlayerClient2 = surfaceControlRenderManager2.a.get();
                        if (livePlayerClient2 != null && (playerContext2 = livePlayerClient2.getPlayerContext()) != null && (playerEventHub = playerContext2.f) != null && (playerLoggerNextLiveData = playerEventHub.LJIIZILJ) != null) {
                            playerLoggerNextLiveData.LIZ(Boolean.TRUE, "SurfaceControlRenderManager");
                        }
                    }
                });
            }
        }
        if (this.LIZIZ != null) {
            return true;
        }
        return false;
    }
}
