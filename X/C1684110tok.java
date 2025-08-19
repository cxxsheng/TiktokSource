package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684110tok extends LandscapeFragmentBasePresenter {
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LJIIIZ();
        }
        super.onUnBind();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1684110tok(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LJLJJI(new ALambdaS917S0100000_33(this, 340));
        }
    }

    public final void LLLIILIL(String msg) {
        String desc;
        C09DR player;
        DPlayerState playerState;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.h != null && this.l != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg(");
            sb.append(msg);
            sb.append(") aweme(");
            LandscapeFeedItem landscapeFeedItem = this.l;
            Integer numValueOf = null;
            if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
                desc = aweme.getDesc();
            } else {
                desc = null;
            }
            sb.append(desc);
            sb.append(") status(");
            InterfaceC1684230tow interfaceC1684230tow = this.h;
            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (playerState = player.getPlayerState()) != null) {
                numValueOf = Integer.valueOf(playerState.getStatus());
            }
            sb.append(numValueOf);
            sb.append(')');
            StringBuilderCache.release(sb);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("msg(");
        sb2.append(msg);
        sb2.append(')');
        StringBuilderCache.release(sb2);
    }

    public final void LLLIL(int i) {
        String aid;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        C09DR player;
        String aid2;
        Aweme aweme;
        Aweme aweme2;
        String strNl1 = LLJZ().nl1();
        LandscapeFeedItem landscapeFeedItem = this.l;
        Aweme aweme3 = null;
        if (landscapeFeedItem != null && (aweme2 = landscapeFeedItem.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(strNl1, aid)) {
            LLLIILIL("isNext = false");
            return;
        }
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow.LIZJ()) != null && interfaceC1684120tolLIZJ.isTextureAvailable()) {
            InterfaceC1684230tow interfaceC1684230tow2 = this.h;
            if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
                LandscapeFeedItem landscapeFeedItem2 = this.l;
                if (landscapeFeedItem2 != null && (aweme = landscapeFeedItem2.getAweme()) != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                if (player.LLIFFJFJJ(aid2)) {
                    return;
                }
            }
            if (i != 1) {
                LandscapeFeedItem landscapeFeedItem3 = this.l;
                if (landscapeFeedItem3 != null) {
                    aweme3 = landscapeFeedItem3.getAweme();
                }
                if (!C1686560tsh.LIZ(aweme3)) {
                    return;
                }
            }
            LLJZIJLIL().p1.setValue(Integer.valueOf(i));
            return;
        }
        LLLIILIL("isTextureAvailable = false");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        C09DR player;
        InterfaceC1684120tol interfaceC1684120tolLIZJ2;
        InterfaceC1684120tol interfaceC1684120tolLIZJ3;
        String aid;
        Video video;
        VideoUrlModel playAddr;
        String originUri;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            LLJLLL().H.observe(getQContext().lifecycleOwner(), new C509920JsR(new ALambdaS917S0100000_33(this, 341)));
            InterfaceC1684230tow interfaceC1684230tow = this.h;
            if (interfaceC1684230tow != null && (interfaceC1684120tolLIZJ3 = interfaceC1684230tow.LIZJ()) != null) {
                Aweme aweme = landscapeFeedItem.getAweme();
                String str = "";
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                Aweme aweme2 = landscapeFeedItem.getAweme();
                if (aweme2 != null && (video = aweme2.getVideo()) != null && (playAddr = video.getPlayAddr()) != null && (originUri = playAddr.getOriginUri()) != null) {
                    str = originUri;
                }
                interfaceC1684120tolLIZJ3.LJIIIIZZ(new C1120240f9H(aid, str, C21629519e6.LJJJJL(landscapeFeedItem.getAweme())));
            }
            LLJLLL().c.observe(getQContext().lifecycleOwner(), new C509920JsR(new ALambdaS917S0100000_33(this, 342)));
            InterfaceC1684230tow interfaceC1684230tow2 = this.h;
            if (interfaceC1684230tow2 != null && (interfaceC1684120tolLIZJ2 = interfaceC1684230tow2.LIZJ()) != null) {
                interfaceC1684120tolLIZJ2.LLIIJI(new InterfaceC20176913qO() { // from class: X.0tom
                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceDestroyed() {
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
                    public final void onSurfaceAvailable(int i, int i2) {
                        C09DR player2;
                        Surface surface;
                        InterfaceC1684120tol interfaceC1684120tolLIZJ4;
                        InterfaceC1684230tow interfaceC1684230tow3 = this.a.h;
                        if (interfaceC1684230tow3 != null && (player2 = interfaceC1684230tow3.getPlayer()) != null) {
                            InterfaceC1684230tow interfaceC1684230tow4 = this.a.h;
                            if (interfaceC1684230tow4 != null && (interfaceC1684120tolLIZJ4 = interfaceC1684230tow4.LIZJ()) != null) {
                                surface = interfaceC1684120tolLIZJ4.getSurface();
                            } else {
                                surface = null;
                            }
                            player2.setSurface(surface);
                        }
                        this.a.LLLIL(6);
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                        onSurfaceAvailable(i, i2);
                    }
                });
            }
            LLJLLL().I.observe(getQContext().lifecycleOwner(), new C509920JsR(new ALambdaS917S0100000_33(this, 343)));
            InterfaceC1684230tow interfaceC1684230tow3 = this.h;
            if (interfaceC1684230tow3 != null && (player = interfaceC1684230tow3.getPlayer()) != null) {
                player.LJLZ(new InterfaceC1689750txq() { // from class: X.0Xwr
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
                    public final /* synthetic */ void onBufferedPercent(String str2, long j, int i) {
                        OnUIPlayListener.CC.$default$onBufferedPercent(this, str2, j, i);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBufferedTimeMs(String str2, long j) {
                        OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str2, j);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBuffering(String str2, boolean z) {
                        OnUIPlayListener.CC.$default$onBuffering(this, str2, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBuffering(String str2, boolean z, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onBuffering(this, str2, z, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBuffering(boolean z) {
                        OnUIPlayListener.CC.$default$onBuffering(this, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onCompleteLoaded(String str2, boolean z) {
                        OnUIPlayListener.CC.$default$onCompleteLoaded(this, str2, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onDecoderBuffering(String str2, boolean z) {
                        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onDecoderBuffering(String str2, boolean z, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z, playerEvent);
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
                    public final /* synthetic */ void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i) {
                        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str2, manualResolution, i);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onMaskInfoCallback(String str2, BarrageMaskData barrageMaskData) {
                        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str2, barrageMaskData);
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onPause() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPausePlay(String str2) {
                        OnUIPlayListener.CC.$default$onPausePlay(this, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPausePlay(String str2, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPausePlay(this, str2, playerEvent);
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onPlayCompleted() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayCompleted(String str2) {
                        OnUIPlayListener.CC.$default$onPlayCompleted(this, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayCompleted(String str2, int i) {
                        OnUIPlayListener.CC.$default$onPlayCompleted(this, str2, i);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayCompletedFirstTime(String str2) {
                        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayCompletedFirstTime(String str2, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                        OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError) {
                        OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayPause(String str2) {
                        OnUIPlayListener.CC.$default$onPlayPause(this, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayPrepare(String str2) {
                        OnUIPlayListener.CC.$default$onPlayPrepare(this, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayPrepared(String str2) {
                        OnUIPlayListener.CC.$default$onPlayPrepared(this, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayProgressChange(float f) {
                        OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayProgressChange(String str2, long j, long j2) {
                        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str2, j, j2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayProgressChange(String str2, long j, long j2, boolean z) {
                        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str2, j, j2, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayRelease(String str2) {
                        OnUIPlayListener.CC.$default$onPlayRelease(this, str2);
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onPlayStop() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayStop(String str2) {
                        OnUIPlayListener.CC.$default$onPlayStop(this, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject) {
                        OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayStop(String str2, boolean z) {
                        OnUIPlayListener.CC.$default$onPlayStop(this, str2, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayerInternalEvent(String str2, int i, JSONObject jSONObject) {
                        OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str2, i, jSONObject);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlaying(String str2) {
                        OnUIPlayListener.CC.$default$onPlaying(this, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlaying(String str2, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlaying(this, str2, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPreRenderSessionMissed(String str2) {
                        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPreparePlay(String str2) {
                        OnUIPlayListener.CC.$default$onPreparePlay(this, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPreparePlay(String str2, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPreparePlay(this, str2, playerEvent);
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onPrepared() {
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onPreparing() {
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onRenderFirstFrame() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRenderFirstFrame(String str2, PlayerFirstFrameEvent playerFirstFrameEvent) {
                        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str2, playerFirstFrameEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRenderFirstFrameFromResume(String str2) {
                        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onReplay() {
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onResume() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onResumePlay(String str2) {
                        OnUIPlayListener.CC.$default$onResumePlay(this, str2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onResumePlay(String str2, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onResumePlay(this, str2, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                        OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError) {
                        OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onSeekEnd(String str2, boolean z) {
                        OnUIPlayListener.CC.$default$onSeekEnd(this, str2, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onSeekStart(String str2, int i, float f) {
                        OnUIPlayListener.CC.$default$onSeekStart(this, str2, i, f);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onSpeedChanged(String str2, float f) {
                        OnUIPlayListener.CC.$default$onSpeedChanged(this, str2, f);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onVideoBitrateChanged(String str2, IResolution iResolution, int i) {
                        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str2, iResolution, i);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onVideoSizeChanged(String str2, int i, int i2) {
                        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str2, i, i2);
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void Ya(DPlayerState newState) {
                        Intrinsics.checkNotNullParameter(newState, "newState");
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onPreRenderReady(String str2) {
                        this.a.LLLIILIL("onPreRenderReady = true");
                    }
                });
            }
            InterfaceC1684230tow interfaceC1684230tow4 = this.h;
            if (interfaceC1684230tow4 != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow4.LIZJ()) != null) {
                interfaceC1684120tolLIZJ.LJLJJI(new ALambdaS917S0100000_33(this, 340));
            }
        }
    }
}
