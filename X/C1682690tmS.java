package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682690tmS extends AbsFloatWindowPresenter {
    public C20106213ez e;
    public boolean f;

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void V() {
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        pause();
    }

    public final C09DR Y() {
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(getQContext().getUiManager());
        if (interfaceC1684230towLIZIZ != null) {
            return interfaceC1684230towLIZIZ.getPlayer();
        }
        return null;
    }

    public final void Z() {
        getQuery().find(R.id.cw__res_0x7f0a1738).gone();
        getQuery().find(R.id._4hx_res_0x7f0ac5e8).visible();
    }

    public final void pause() {
        if (!this.f) {
            return;
        }
        C09DR c09drY = Y();
        if (c09drY != null) {
            c09drY.pause();
        }
        this.f = false;
        C1682640tmN c1682640tmN = this.a;
        if (c1682640tmN != null && c1682640tmN.LIZIZ) {
            showCover();
        }
    }

    public final void showCover() {
        getQuery().find(R.id.cw__res_0x7f0a1738).visible();
        getQuery().find(R.id._4hx_res_0x7f0ac5e8).gone();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void W() {
        super.W();
        U().c.observe(getQContext().lifecycleOwner(), new C507910JpC(new ALambdaS917S0100000_33(this, 166)));
        U().b.observe(getQContext().lifecycleOwner(), new C507910JpC(new ALambdaS917S0100000_33(this, 167)));
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void X(C1682640tmN awemeInfo) {
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        Intrinsics.checkNotNullParameter(awemeInfo, "awemeInfo");
        if (awemeInfo.LIZIZ) {
            showCover();
            return;
        }
        final Aweme aweme = awemeInfo.LIZ;
        this.e = InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, new ALambdaS917S0100000_33(this, 165));
        C09DR c09drY = Y();
        if (c09drY != null) {
            c09drY.LJJLIIIJLLLLLLLZ(new InterfaceC1685070tqI() { // from class: X.07iH
                @Override // X.InterfaceC1685070tqI
                public final boolean LIZ() {
                    return false;
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC1685070tqI
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC1685070tqI
                public final boolean LJ() {
                    return false;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> onReportVideoPlayEvent() {
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> onReportVideoPlayFinishEvent() {
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> onReportVideoPlayTimeEvent() {
                    return null;
                }

                @Override // X.InterfaceC1685070tqI
                public final Map<String, Object> commonParams() {
                    return MapsKt__MapsKt.emptyMap();
                }
            });
        }
        C09DR c09drY2 = Y();
        if (c09drY2 != null) {
            c09drY2.LJLZ(new InterfaceC1689750txq() { // from class: X.0tmO
                @Override // X.InterfaceC1689750txq
                public final void LJIILL() {
                }

                @Override // X.InterfaceC1689750txq
                public final void LJIJ() {
                }

                @Override // X.InterfaceC1689750txq
                public final void LJJZZIII(boolean z) {
                }

                @Override // X.InterfaceC1689750txq
                public final void LJLLJ(float f) {
                }

                @Override // X.InterfaceC1689750txq
                public final void LJLLLLLL(float f, int i) {
                }

                @Override // X.InterfaceC1689750txq
                public final void LLILZ(long j, long j2) {
                }

                @Override // X.InterfaceC1689750txq
                public final void O0(BarrageMaskData barrageMaskData) {
                }

                @Override // X.InterfaceC1689750txq
                public final void X0() {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                    return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                }

                @Override // X.InterfaceC1689750txq
                public final void j1() {
                }

                @Override // X.InterfaceC1689750txq
                public final void jr(int i, long j) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                    OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                    OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBuffering(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onBuffering(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBuffering(boolean z) {
                    OnUIPlayListener.CC.$default$onBuffering(this, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onDecoderBuffering(boolean z) {
                    OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                    OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                    OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                    OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPause() {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPausePlay(String str) {
                    OnUIPlayListener.CC.$default$onPausePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompleted(String str) {
                    OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompleted(String str, int i) {
                    OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                    OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                    OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                    OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayPause(String str) {
                    OnUIPlayListener.CC.$default$onPlayPause(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayPrepare(String str) {
                    OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayPrepared(String str) {
                    OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayProgressChange(float f) {
                    OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                    OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayRelease(String str) {
                    OnUIPlayListener.CC.$default$onPlayRelease(this, str);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPlayStop() {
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
                public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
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
                public final /* synthetic */ void onPlaying(String str) {
                    OnUIPlayListener.CC.$default$onPlaying(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPreRenderReady(String str) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                    OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPreparePlay(String str) {
                    OnUIPlayListener.CC.$default$onPreparePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPrepared() {
                }

                @Override // X.InterfaceC1689750txq
                public final void onPreparing() {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
                }

                @Override // X.InterfaceC1689750txq
                public final void onReplay() {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onResumePlay(String str) {
                    OnUIPlayListener.CC.$default$onResumePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                    OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                    OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                    OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSpeedChanged(String str, float f) {
                    OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                    OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                }

                @Override // X.InterfaceC1689750txq
                public final void onRenderFirstFrame() {
                    this.a.getQuery().find(R.id.cw__res_0x7f0a1738).gone();
                    this.a.Z();
                }

                @Override // X.InterfaceC1689750txq
                public final void onResume() {
                    this.a.getQuery().find(R.id.cw__res_0x7f0a1738).gone();
                    this.a.Z();
                }

                @Override // X.InterfaceC1689750txq
                public final void onPlayCompleted() {
                    Aweme aweme2 = aweme;
                    C2Scene c2Scene = C2Scene.HOMEPAGE_SQUARE;
                    C1693360u3f.LJIIJ(c2Scene.getValue(), aweme2, null, 0L);
                    C1693360u3f.LJIIIIZZ(c2Scene.getValue(), aweme.getAid());
                    C1682690tmS c1682690tmS = this.a;
                    C1682640tmN c1682640tmN = c1682690tmS.a;
                    if (c1682640tmN != null) {
                        c1682640tmN.LIZIZ = true;
                    }
                    c1682690tmS.f = false;
                    c1682690tmS.U().b.setValue(new C1682660tmP(false, aweme, "reason_play_completed"));
                    this.a.showCover();
                }

                @Override // X.InterfaceC1689750txq
                public final void Ya(DPlayerState newState) {
                    Intrinsics.checkNotNullParameter(newState, "newState");
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayProgressChange(String str, long j, long j2) {
                    Aweme aweme2 = aweme;
                    C2Scene c2Scene = C2Scene.HOMEPAGE_SQUARE;
                    C1693360u3f.LJIIJ(c2Scene.getValue(), aweme2, null, j);
                    C1693360u3f.LJIIIIZZ(c2Scene.getValue(), aweme.getAid());
                }
            });
        }
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(getQContext().getUiManager());
        if (interfaceC1684230towLIZIZ != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZIZ.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LLIIJI(new InterfaceC20176913qO() { // from class: X.0tmT
                @Override // X.InterfaceC20176913qO
                public final /* synthetic */ void onSurfaceAvailable(int i, int i2) {
                }

                @Override // X.InterfaceC20176913qO
                public final /* synthetic */ void onSurfaceDestroyed() {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                }

                @Override // X.InterfaceC20176913qO
                public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                }

                @Override // X.InterfaceC20176913qO
                public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                    Surface surface2;
                    InterfaceC1684120tol interfaceC1684120tolLIZJ2;
                    C09DR c09drY3 = this.a.Y();
                    if (c09drY3 != null) {
                        InterfaceC1684230tow interfaceC1684230towLIZIZ2 = C872460Y4j.LIZIZ(this.a.getQContext().getUiManager());
                        if (interfaceC1684230towLIZIZ2 != null && (interfaceC1684120tolLIZJ2 = interfaceC1684230towLIZIZ2.LIZJ()) != null) {
                            surface2 = interfaceC1684120tolLIZJ2.getSurface();
                        } else {
                            surface2 = null;
                        }
                        c09drY3.LJIIJ(surface2);
                    }
                }
            });
        }
        Z();
    }
}
