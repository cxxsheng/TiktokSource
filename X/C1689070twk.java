package X;

import Y.ACListenerS32S0300000_33;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0twk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689070twk extends LandscapeFragmentBasePresenter implements C1CZ5 {
    public volatile boolean A;
    public final C870300XyL B;
    public LandscapeFeedItem u;
    public View v;
    public DuxTextView w;
    public DuxTextView x;
    public InterfaceC1685090tqK y;
    public InterfaceC1684530tpQ z;

    @Override // X.C1CZ5
    public final void LJI(Long l) {
    }

    @Override // X.C1CZ5
    public final void LJIJI() {
    }

    @Override // X.C1CZ5
    public final void LJLJJI(C1670160tSF params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJJL() {
        super.LLJJL();
        InterfaceC1685090tqK interfaceC1685090tqK = this.y;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onShow();
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJL() {
        super.LLJL();
        this.A = false;
        View view = this.v;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        InterfaceC1685090tqK interfaceC1685090tqK = this.y;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onHide();
        }
        LLJZIJLIL().p2.setValue(Boolean.FALSE);
    }

    public final String LLLILZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LLJZ().p1);
        sb.append("_land");
        return StringBuilderCache.release(sb);
    }

    public final void LLLIZZ() {
        if (Intrinsics.areEqual(LLJZIJLIL().p2.getValue(), Boolean.TRUE)) {
            LLJZIJLIL().v2.setValue(2);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        C09DR player;
        super.onUnBind();
        InterfaceC1684530tpQ interfaceC1684530tpQ = this.z;
        if (interfaceC1684530tpQ != null) {
            interfaceC1684530tpQ.reset();
        }
        InterfaceC1685090tqK interfaceC1685090tqK = this.y;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.onHide();
        }
        InterfaceC1685090tqK interfaceC1685090tqK2 = this.y;
        if (interfaceC1685090tqK2 != null) {
            interfaceC1685090tqK2.release();
        }
        this.z = null;
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LLJIJIL(this.B);
        }
        InterfaceC1685090tqK interfaceC1685090tqK3 = this.y;
        if (interfaceC1685090tqK3 != null) {
            interfaceC1685090tqK3.LJJII(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLILZJ() {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1689070twk.LLLILZJ():void");
    }

    @Override // X.C1CZ5
    public final void LJFF(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJII(C960790b06 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJIILJJIL(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
    }

    @Override // X.C1CZ5
    public final void LJJ(C1694230u54 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJI(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJJLZIJ(C964790b6Y params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0XyL] */
    public C1689070twk(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.B = new InterfaceC1689750txq() { // from class: X.0XyL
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

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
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

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
                InterfaceC1685090tqK interfaceC1685090tqK = this.a.y;
                if (interfaceC1685090tqK != null) {
                    interfaceC1685090tqK.LJIIIZ(j / j2, j);
                }
            }
        };
    }

    @Override // X.C1CZ5
    public final void LJIILIIL(C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        View view = this.v;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        LLJZIJLIL().u2.setValue(Boolean.FALSE);
    }

    public final String LLLIL(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    @Override // X.C1CZ5
    public final void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LLLILZJ();
        String string = getQContext().context().getString(R.string.__res_0x7f115573, LLLIILIL(((int) params.LIZ) / 1000));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DuxTextView duxTextView = this.w;
        if (duxTextView != null) {
            duxTextView.setText(string);
        }
        View view = this.v;
        if (view != null && !ViewExtensionsKt.isVisibile(view)) {
            View view2 = this.v;
            if (view2 != null) {
                ViewExtensionsKt.LJIIIIZZ(view2);
            }
            LLJZIJLIL().u2.setValue(Boolean.TRUE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPreviewing");
        sb.append(params.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1689070twk.class.getSimpleName());
        sb2.append(' ');
        sb2.append(strRelease);
        ALog.d("LandscapeAdsPaymentTipPresenterV2", StringBuilderCache.release(sb2));
    }

    public final String LLLIILIL(int i) {
        if (i == 0) {
            return "00:00";
        }
        if (i < 3600) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LLLIL(i / 60));
            sb.append(':');
            sb.append(LLLIL(i % 60));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LLLIL(i / 3600));
        sb2.append(':');
        sb2.append(LLLIILIL(i % 3600));
        return StringBuilderCache.release(sb2);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        InterfaceC1685090tqK interfaceC1685090tqKLJI;
        float fFloatValue;
        long j;
        String string;
        InterfaceC1685090tqK interfaceC1685090tqKLJI2;
        C09DR player;
        Aweme aweme;
        InterfaceC1685090tqK interfaceC1685090tqKLJIILIIL;
        String aid;
        Aweme aweme2;
        Aweme aweme3;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        Aweme aweme4;
        PreviewConfig previewConfigLJIJI;
        String aid2;
        Aweme aweme5;
        Intrinsics.checkNotNullParameter(view, "view");
        PaymentStatusMonitorHelper paymentStatusMonitorHelperLJIIL = null;
        Activity activity = null;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.u = landscapeFeedItem;
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL != null) {
                LandscapeFeedItem landscapeFeedItem2 = this.u;
                if (landscapeFeedItem2 != null && (aweme5 = landscapeFeedItem2.getAweme()) != null) {
                    aid2 = aweme5.getAid();
                } else {
                    aid2 = null;
                }
                interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid2, LLLILZ());
            } else {
                interfaceC1685090tqKLJI = null;
            }
            this.y = interfaceC1685090tqKLJI;
            TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: X.03qj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams = this.a.getView().getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.getView(), marginLayoutParams);
                }
            });
            DuxTextView duxTextView = (DuxTextView) getQuery().find(R.id._8g_res_0x7f0a05b7).view();
            Float value = LLJZIJLIL().y2.getValue();
            if (value != null) {
                fFloatValue = value.floatValue();
            } else {
                fFloatValue = Float.MAX_VALUE;
            }
            LandscapeFeedItem landscapeFeedItem3 = this.u;
            if (landscapeFeedItem3 != null && (aweme4 = landscapeFeedItem3.getAweme()) != null && (previewConfigLJIJI = C1693080u3D.LJIJI(aweme4)) != null) {
                j = previewConfigLJIJI.endTime;
            } else {
                j = 0;
            }
            float f = j - fFloatValue;
            if (f > 0.0f) {
                string = getQContext().context().getString(R.string.__res_0x7f115573, LLLIILIL((int) (f / 1000)));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = "";
            }
            duxTextView.setText(string);
            this.w = duxTextView;
            this.x = (DuxTextView) getQuery().find(R.id._8e_res_0x7f0a05b5).view();
            LandscapeFeedItem landscapeFeedItem4 = this.u;
            if (landscapeFeedItem4 != null && (aweme3 = landscapeFeedItem4.getAweme()) != null && (entertainmentUIConfig = aweme3.entertainmentUiConfig) != null && (list = entertainmentUIConfig.landscapePreviewButtons) != null && (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.first((List) list)) != null) {
                View view2 = getQuery().view();
                ViewExtensionsKt.makeGone(view2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS32S0300000_33(view2, entertainmentButtonInfo, this, 1));
                this.v = view2;
                DuxTextView duxTextView2 = this.x;
                if (duxTextView2 != null) {
                    duxTextView2.setText(entertainmentButtonInfo.text);
                }
            }
            IPaymentService iPaymentServiceLJIILJJIL2 = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL2 != null) {
                LandscapeFeedItem landscapeFeedItem5 = this.u;
                if (landscapeFeedItem5 != null && (aweme2 = landscapeFeedItem5.getAweme()) != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                interfaceC1685090tqKLJI2 = iPaymentServiceLJIILJJIL2.LJI(aid, LLLILZ());
            } else {
                interfaceC1685090tqKLJI2 = null;
            }
            this.y = interfaceC1685090tqKLJI2;
            LandscapeFeedItem landscapeFeedItem6 = this.u;
            if (landscapeFeedItem6 != null && (aweme = landscapeFeedItem6.getAweme()) != null) {
                C1695330u6q c1695330u6qLIZLLL = C1693430u3m.LIZIZ.LIZLLL(aweme);
                Map<String, String> mapLIZ = C778570UZg.LIZIZ.LIZ(aweme, LLJZ().g1, LLJZ().k4, LLJZ().P3, LLJZ().G2, true);
                if (this.y == null) {
                    if (c1695330u6qLIZLLL != null) {
                        IPaymentService iPaymentServiceLJIILJJIL3 = PaymentService.LJIILJJIL();
                        if (iPaymentServiceLJIILJJIL3 != null) {
                            C1693280u3X c1693280u3X = new C1693280u3X(c1695330u6qLIZLLL, LLLILZ());
                            c1693280u3X.LIZJ = getQContext().context();
                            c1693280u3X.LJ = mapLIZ;
                            interfaceC1685090tqKLJIILIIL = iPaymentServiceLJIILJJIL3.LJIILIIL(c1693280u3X.LIZ());
                        } else {
                            interfaceC1685090tqKLJIILIIL = null;
                        }
                        this.y = interfaceC1685090tqKLJIILIIL;
                    }
                    InterfaceC1685090tqK interfaceC1685090tqK = this.y;
                    if (interfaceC1685090tqK != null) {
                        interfaceC1685090tqK.LJIIJJI();
                    }
                }
                IPaymentService iPaymentServiceLJIILJJIL4 = PaymentService.LJIILJJIL();
                if (iPaymentServiceLJIILJJIL4 != null) {
                    String strLLLILZ = LLLILZ();
                    Context context = getQContext().context();
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    }
                    paymentStatusMonitorHelperLJIIL = iPaymentServiceLJIILJJIL4.LJIIL(activity, c1695330u6qLIZLLL, strLLLILZ, mapLIZ);
                }
                this.z = paymentStatusMonitorHelperLJIIL;
            }
            if (this.b) {
                InterfaceC1685090tqK interfaceC1685090tqK2 = this.y;
                if (interfaceC1685090tqK2 != null) {
                    interfaceC1685090tqK2.onShow();
                }
                InterfaceC1684530tpQ interfaceC1684530tpQ = this.z;
                if (interfaceC1684530tpQ != null) {
                    interfaceC1684530tpQ.LIZ();
                }
            }
            LLJZIJLIL().Z.observe(getQContext().lifecycleOwner(), new C1011903qk(new ALambdaS888S0100000_4(this, 327)));
            LLJZIJLIL().v2.observe(getQContext().lifecycleOwner(), new C1011903qk(new ALambdaS917S0100000_33(this, 331)));
            LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C1011903qk(new ALambdaS888S0100000_4(this, 328)));
            LLJZ().V0.observe(getQContext().lifecycleOwner(), new C1011903qk(new ALambdaS888S0100000_4(this, 329)), true);
            InterfaceC1684230tow interfaceC1684230tow = this.h;
            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                player.LJLZ(this.B);
            }
            InterfaceC1685090tqK interfaceC1685090tqK3 = this.y;
            if (interfaceC1685090tqK3 != null) {
                interfaceC1685090tqK3.LIZLLL(this);
            }
        }
    }
}
