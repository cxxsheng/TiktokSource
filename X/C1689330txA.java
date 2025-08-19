package X;

import Y.AObjectS170S0100000_33;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.android.ug.Log;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0txA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689330txA extends C09J5 implements InterfaceC1689750txq {
    public final C1689230tx0 e;
    public Bitmap f;
    public final String g;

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
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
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

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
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

    @Override // X.InterfaceC1689750txq
    public final void onResume() {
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

    public final ImageView V() {
        return (ImageView) getQuery().find(R.id.p_7_res_0x7f0a6be6).viewNullable();
    }

    public final ImageView W() {
        return (ImageView) getQuery().find(R.id.ndb).viewNullable();
    }

    public final DuxTextView X() {
        return (DuxTextView) getQuery().find(R.id._2zr_res_0x7f0abc1a).viewNullable();
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C09DR player;
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(getQContext().getUiManager());
        if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            player.LLJIJIL(this);
        }
        this.f = null;
    }

    public final void Y() {
        Log.i(this.g, "hideBlockView");
        ImageView imageViewW = W();
        if (imageViewW != null) {
            ViewExtensionsKt.makeGone(imageViewW);
        }
        DuxTextView duxTextViewX = X();
        if (duxTextViewX != null) {
            ViewExtensionsKt.makeGone(duxTextViewX);
        }
        ImageView imageViewV = V();
        if (imageViewV != null) {
            ViewExtensionsKt.makeGone(imageViewV);
        }
        this.f = null;
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayCompleted() {
        Aweme aweme;
        EntItemStruct entItemStruct;
        if (!Z(this.d)) {
            C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
            C09K8 c09k8 = this.c;
            if (c09k8 != null && (entItemStruct = c09k8.a) != null) {
                aweme = entItemStruct.getAweme();
            } else {
                aweme = null;
            }
            if (!c1697760uAl.LJIIIZ(aweme)) {
                ImageView imageViewW = W();
                if (imageViewW != null) {
                    ViewExtensionsKt.LJIIIIZZ(imageViewW);
                }
                DuxTextView duxTextViewX = X();
                if (duxTextViewX != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextViewX);
                    return;
                }
                return;
            }
        }
        Y();
    }

    @Override // X.C09J5
    public final void U() {
        String aid;
        EntItemStruct entItemStruct;
        Aweme aweme;
        C09DR player;
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(getQContext().getUiManager());
        if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
            player.LJLZ(this);
        }
        T(this.b.e, new AObjectS170S0100000_33(this, 266));
        T(this.e.r, new AObjectS170S0100000_33(this, 262));
        T(this.e.n, new AObjectS170S0100000_33(this, 263));
        T(this.e.o, new AObjectS170S0100000_33(this, 264));
        T(this.e.p, new AObjectS170S0100000_33(this, 265));
        IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
        if (iPaymentServiceLJIILJJIL != null) {
            C09K8 c09k8 = this.c;
            if (c09k8 != null && (entItemStruct = c09k8.a) != null && (aweme = entItemStruct.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            InterfaceC1685090tqK interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid, this.e.f3648m);
            if (interfaceC1685090tqKLJI != null) {
                interfaceC1685090tqKLJI.LJIL(V());
            }
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Z(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 != 0) goto L4
            return r3
        L4:
            java.lang.String r2 = X.C1695730u7U.LJIIZILJ(r5)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L12
            java.lang.String r2 = r5.getSeriesId()
        L12:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L36
            X.0u4p r1 = X.C1694080u4p.LIZIZ
            boolean r0 = r1.LJ(r5)
            if (r0 != 0) goto L3e
            boolean r0 = r1.LIZJ(r2)
            if (r0 != 0) goto L3e
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r5.lvideoBrief
            if (r0 == 0) goto L40
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L40
            java.lang.String r0 = r0.albumId
        L30:
            boolean r0 = r1.LIZJ(r0)
            if (r0 != 0) goto L3e
        L36:
            X.0uAl r0 = X.C1697760uAl.LIZIZ
            boolean r0 = r0.LIZIZ(r5)
            if (r0 != 0) goto L3f
        L3e:
            r3 = 1
        L3f:
            return r3
        L40:
            r0 = 0
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1689330txA.Z(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1689330txA(LVTPlayerViewModel playerVM, C1689230tx0 bannerVM) {
        super(playerVM);
        Intrinsics.checkNotNullParameter(playerVM, "playerVM");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        this.e = bannerVM;
        this.g = "CenterPaymentMaskPresenterV2";
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
        long j3;
        Aweme aweme;
        EntItemStruct entItemStruct;
        Aweme aweme2;
        C09K8 c09k8;
        EntItemStruct entItemStruct2;
        Aweme aweme3;
        EntItemStruct entItemStruct3;
        EntItemStruct entItemStruct4;
        PreviewConfig previewConfigLIZIZ;
        Aweme aweme4 = this.d;
        if (aweme4 != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme4)) != null) {
            j3 = previewConfigLIZIZ.endTime;
        } else {
            j3 = 0;
        }
        long j4 = j3 - j;
        C09K8 c09k82 = this.c;
        Aweme aweme5 = null;
        if (c09k82 != null && (entItemStruct4 = c09k82.a) != null) {
            aweme = entItemStruct4.getAweme();
        } else {
            aweme = null;
        }
        if (!Z(aweme)) {
            C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
            C09K8 c09k83 = this.c;
            if (c09k83 != null && (entItemStruct3 = c09k83.a) != null) {
                aweme5 = entItemStruct3.getAweme();
            }
            if (!c1697760uAl.LJIIIZ(aweme5) && j4 <= 0 && ((c09k8 = this.c) == null || (entItemStruct2 = c09k8.a) == null || (aweme3 = entItemStruct2.getAweme()) == null || !C1693080u3D.LJIIJ(aweme3))) {
                ImageView imageViewW = W();
                if (imageViewW != null) {
                    ViewExtensionsKt.LJIIIIZZ(imageViewW);
                }
                DuxTextView duxTextViewX = X();
                if (duxTextViewX == null) {
                    return;
                }
                ViewExtensionsKt.LJIIIIZZ(duxTextViewX);
                return;
            }
        }
        C09K8 c09k84 = this.c;
        if (c09k84 != null && (entItemStruct = c09k84.a) != null && (aweme2 = entItemStruct.getAweme()) != null && C1693080u3D.LJIIJ(aweme2)) {
            return;
        }
        Y();
    }
}
