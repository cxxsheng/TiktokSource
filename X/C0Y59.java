package X;

import Y.ACListenerS58S0100000_21;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.vr.detail.VRDetailActivity;
import com.ss.android.ugc.aweme.feed.vr.detail.VRDetailFragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0Y59, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y59 extends OBasePlayerPresenter {
    public final VRDetailFragment b;

    public C0Y59(VRDetailFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1399320mPP c1399320mPP;
        final Aweme aweme;
        C09DR player;
        C09DR player2;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        super.onBind(qModel);
        final String str = null;
        if ((qModel instanceof C1399320mPP) && (c1399320mPP = (C1399320mPP) qModel) != null && (aweme = c1399320mPP.a) != null) {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            View view = this.b.f10133m;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS58S0100000_21(this, 60));
            }
            InterfaceC1684230tow interfaceC1684230tow = this.a;
            if (interfaceC1684230tow != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow.LIZJ()) != null) {
                interfaceC1684120tolLIZJ.LLIIJI(new InterfaceC20176913qO() { // from class: X.0tpT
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

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
                    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
                    /* JADX WARN: Removed duplicated region for block: B:96:0x0162  */
                    /* JADX WARN: Type inference failed for: r0v25, types: [X.0LvC] */
                    @Override // X.InterfaceC20176913qO
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onSurfaceAvailable(int r9, int r10) {
                        /*
                            Method dump skipped, instructions count: 361
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1684560tpT.onSurfaceAvailable(int, int):void");
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                        onSurfaceAvailable(i, i2);
                    }
                });
            }
            InterfaceC1684230tow interfaceC1684230tow2 = this.a;
            if (interfaceC1684230tow2 != null && (player2 = interfaceC1684230tow2.getPlayer()) != null) {
                player2.LJLZ(new InterfaceC1689750txq() { // from class: X.0Y2E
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

                    @Override // X.InterfaceC1689750txq
                    public final void onPreRenderReady(String str2) {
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
                    public final void onPause() {
                        View view2 = this.a.b.f10133m;
                        if (view2 != null) {
                            view2.setSelected(false);
                        }
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onRenderFirstFrame() {
                        View view2 = this.a.b.f10133m;
                        if (view2 != null) {
                            view2.setSelected(true);
                        }
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onResume() {
                        View view2 = this.a.b.f10133m;
                        if (view2 != null) {
                            view2.setSelected(true);
                        }
                        Ref.BooleanRef booleanRef2 = booleanRef;
                        if (booleanRef2.element) {
                            booleanRef2.element = false;
                        }
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onPlayStop() {
                        View view2 = this.a.b.f10133m;
                        if (view2 != null) {
                            view2.setSelected(false);
                        }
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void Ya(DPlayerState newState) {
                        Intrinsics.checkNotNullParameter(newState, "newState");
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void LLILZ(long j, long j2) {
                        C0LZ1 c0lz1UV = this.a.b.uV();
                        if (c0lz1UV != null) {
                            c0lz1UV.LIZLLL = j / j2;
                        }
                    }
                });
            }
            InterfaceC1684230tow interfaceC1684230tow3 = this.a;
            if (interfaceC1684230tow3 != null && (player = interfaceC1684230tow3.getPlayer()) != null) {
                C0LZ1 c0lz1UV = this.b.uV();
                if (c0lz1UV != null) {
                    str = c0lz1UV.LIZIZ;
                }
                player.LJJLIIIJLLLLLLLZ(new InterfaceC1685070tqI(aweme, str) { // from class: X.07hf
                    public final Aweme LIZ;
                    public final String LIZIZ;

                    @Override // X.InterfaceC1685070tqI
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final boolean LIZIZ() {
                        return true;
                    }

                    @Override // X.InterfaceC1685070tqI
                    public final boolean LIZJ() {
                        return true;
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
                        String aid;
                        String authorUid;
                        Pair[] pairArr = new Pair[6];
                        Aweme aweme2 = this.LIZ;
                        Integer numValueOf = null;
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        pairArr[0] = TuplesKt.to("group_id", aid);
                        Aweme aweme3 = this.LIZ;
                        if (aweme3 != null) {
                            authorUid = aweme3.getAuthorUid();
                        } else {
                            authorUid = null;
                        }
                        pairArr[1] = TuplesKt.to("author_id", authorUid);
                        Aweme aweme4 = this.LIZ;
                        if (aweme4 != null) {
                            numValueOf = Integer.valueOf(aweme4.getAwemeType());
                        }
                        pairArr[2] = TuplesKt.to("aweme_type", numValueOf);
                        pairArr[3] = TuplesKt.to("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(this.LIZ)));
                        pairArr[4] = TuplesKt.to("enter_from", this.LIZIZ);
                        pairArr[5] = TuplesKt.to("is_vr", ProfileManager.VERSION);
                        return MapsKt__MapsKt.mutableMapOf(pairArr);
                    }

                    {
                        this.LIZ = aweme;
                        this.LIZIZ = str;
                    }
                });
            }
            this.b.p = new C0LZ2() { // from class: X.0Y5A
                @Override // X.C0LZ2
                public final void onPause() {
                    VRDetailActivity vRDetailActivity;
                    C09DR player3;
                    C0LZ8 c0lz8LJI;
                    FragmentActivity activity = this.LIZ.b.getActivity();
                    if (activity instanceof VRDetailActivity) {
                        vRDetailActivity = (VRDetailActivity) activity;
                    } else {
                        vRDetailActivity = null;
                    }
                    if (vRDetailActivity != null && vRDetailActivity.a) {
                        this.LIZ.getClass();
                        return;
                    }
                    C0Y59 c0y59 = this.LIZ;
                    InterfaceC1684230tow interfaceC1684230tow4 = c0y59.a;
                    if (interfaceC1684230tow4 != null && (c0lz8LJI = interfaceC1684230tow4.LJI()) != null) {
                        c0lz8LJI.LJJLI(true);
                    }
                    InterfaceC1684230tow interfaceC1684230tow5 = c0y59.a;
                    if (interfaceC1684230tow5 == null || (player3 = interfaceC1684230tow5.getPlayer()) == null) {
                        return;
                    }
                    player3.pause();
                }

                @Override // X.C0LZ2
                public final void onResume() {
                    Comparable comparableValueOf;
                    InterfaceC1684230tow interfaceC1684230tow4;
                    C09DR player3;
                    C09DR player4;
                    DPlayerState playerState;
                    C0LZ8 c0lz8LJI;
                    InterfaceC1684230tow interfaceC1684230tow5 = this.LIZ.a;
                    if (interfaceC1684230tow5 != null && (c0lz8LJI = interfaceC1684230tow5.LJI()) != null) {
                        c0lz8LJI.LJJLI(false);
                    }
                    InterfaceC1684230tow interfaceC1684230tow6 = this.LIZ.a;
                    if (interfaceC1684230tow6 != null && (player4 = interfaceC1684230tow6.getPlayer()) != null && (playerState = player4.getPlayerState()) != null) {
                        comparableValueOf = Integer.valueOf(playerState.getStatus());
                    } else {
                        comparableValueOf = DPlayerState.STATE_ERROR;
                    }
                    if (comparableValueOf != DPlayerState.STATE_PLAYING && (interfaceC1684230tow4 = this.LIZ.a) != null && (player3 = interfaceC1684230tow4.getPlayer()) != null) {
                        player3.resume();
                    }
                }
            };
        }
    }
}
