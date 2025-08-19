package X;

import android.R;
import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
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
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0twq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689130twq extends LandscapeFragmentBasePresenter {
    public InterfaceC1685090tqK A;
    public final C1689140twr B;
    public final C869580XxB C;
    public String u;
    public List<Integer> v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLI() {
        this.k = false;
        LLLILZ(true, false);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLII() {
        this.k = true;
        LLLIL();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJL() {
        super.LLJL();
        InterfaceC1685090tqK interfaceC1685090tqK = this.A;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.LJJII(this.B);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        C09DR player;
        super.onUnBind();
        InterfaceC1685090tqK interfaceC1685090tqK = this.A;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.LJJII(this.B);
        }
        InterfaceC1685090tqK interfaceC1685090tqK2 = this.A;
        if (interfaceC1685090tqK2 != null) {
            interfaceC1685090tqK2.release();
        }
        this.A = null;
        LLLILZ(true, false);
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LLJIJIL(this.C);
        }
    }

    public final void LLLIL() {
        InterfaceC1684230tow interfaceC1684230tow;
        C09DR player;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("need start timer=");
        sb.append(this.w);
        sb.append(", is preview end=");
        sb.append(this.y);
        ALog.i("LandscapePlayletLuckyTaskPresenter", StringBuilderCache.release(sb));
        if (this.w) {
            LuckyDogSDK.showTimerTaskPendant(this.u, LLLIILIL(getQContext().activity()), null, -1);
            if (!this.x && !this.y) {
                if (this.z || ((interfaceC1684230tow = this.h) != null && (player = interfaceC1684230tow.getPlayer()) != null && player.isPlaying())) {
                    LuckyDogSDK.startTaskTimer(this.u);
                    this.x = true;
                    C2124808Dz.LIZ.put(String.valueOf(hashCode()), Boolean.TRUE);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJL() {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1689130twq.LLJJL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0twr] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0XxB] */
    public C1689130twq(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = "";
        this.v = CollectionsKt__CollectionsKt.emptyList();
        this.B = new C1CZ5() { // from class: X.0twr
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

            @Override // X.C1CZ5
            public final void LJIIJ(C960800b07 params) {
                Aweme aweme;
                Aweme aweme2;
                Intrinsics.checkNotNullParameter(params, "params");
                C1692520u2J c1692520u2J = C1692520u2J.LIZIZ;
                LandscapeFeedItem landscapeFeedItem = this.a.l;
                Aweme aweme3 = null;
                if (landscapeFeedItem != null) {
                    aweme = landscapeFeedItem.getAweme();
                } else {
                    aweme = null;
                }
                if (c1692520u2J.LIZLLL(aweme)) {
                    LandscapeFeedItem landscapeFeedItem2 = this.a.l;
                    if (landscapeFeedItem2 != null) {
                        aweme3 = landscapeFeedItem2.getAweme();
                    }
                    if (!c1692520u2J.LJII(aweme3)) {
                        LandscapeFeedItem landscapeFeedItem3 = this.a.l;
                        if (landscapeFeedItem3 != null && (aweme2 = landscapeFeedItem3.getAweme()) != null && C1693080u3D.LJIIIZ(aweme2)) {
                            return;
                        }
                        C1689130twq c1689130twq = this.a;
                        c1689130twq.y = false;
                        c1689130twq.LLLIL();
                    }
                }
            }

            @Override // X.C1CZ5
            public final void LJIILIIL(C1684710tpi params) {
                Aweme aweme;
                Aweme aweme2;
                Intrinsics.checkNotNullParameter(params, "params");
                C1692520u2J c1692520u2J = C1692520u2J.LIZIZ;
                LandscapeFeedItem landscapeFeedItem = this.a.l;
                Aweme aweme3 = null;
                if (landscapeFeedItem != null) {
                    aweme = landscapeFeedItem.getAweme();
                } else {
                    aweme = null;
                }
                if (c1692520u2J.LIZLLL(aweme)) {
                    LandscapeFeedItem landscapeFeedItem2 = this.a.l;
                    if (landscapeFeedItem2 != null) {
                        aweme3 = landscapeFeedItem2.getAweme();
                    }
                    if (!c1692520u2J.LJII(aweme3)) {
                        LandscapeFeedItem landscapeFeedItem3 = this.a.l;
                        if (landscapeFeedItem3 != null && (aweme2 = landscapeFeedItem3.getAweme()) != null && C1693080u3D.LJIIIZ(aweme2)) {
                            return;
                        }
                        C1689130twq c1689130twq = this.a;
                        c1689130twq.y = true;
                        c1689130twq.LLLILZ(false, true);
                    }
                }
            }
        };
        this.C = new InterfaceC1689750txq() { // from class: X.0XxB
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

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPause(String str) {
                C1689130twq c1689130twq = this.a;
                c1689130twq.z = false;
                c1689130twq.LLLILZ(false, false);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
                C1689130twq c1689130twq = this.a;
                c1689130twq.z = true;
                c1689130twq.LLLIL();
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                C1689130twq c1689130twq = this.a;
                c1689130twq.z = true;
                c1689130twq.LLLIL();
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str) {
                C1689130twq c1689130twq = this.a;
                c1689130twq.z = false;
                c1689130twq.LLLILZ(false, false);
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
                this.a.getClass();
            }
        };
    }

    public final FrameLayout LLLIILIL(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), R.id.content);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.opr.lan25", "gacroo", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LLLILZ(boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop task timer, needHide=");
        sb.append(z);
        ALog.i("LandscapePlayletLuckyTaskPresenter", StringBuilderCache.release(sb));
        Map<String, Boolean> map = C2124808Dz.LIZ;
        map.remove(String.valueOf(hashCode()));
        if (map.isEmpty()) {
            LuckyDogSDK.stopTaskTimer(this.u);
            if (z) {
                LuckyDogSDK.hideTimerTaskPendant(this.u, LLLIILIL(getQContext().activity()));
            }
        }
        this.x = false;
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (z2) {
            String str = C2124808Dz.LIZIZ;
            if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(str, 1).getBoolean(curUserId, false)) {
                ToastUtil.centerToast(com.ss.android.ugc.aweme.R.string.__res_0x7f116809, 1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(str, 1).storeBoolean(curUserId, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Aweme aweme;
        String str;
        String strLIZIZ;
        List<Integer> listEmptyList;
        InterfaceC1685090tqK interfaceC1685090tqKLJI;
        C09DR player;
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme2;
        String aid;
        Aweme aweme3;
        Aweme aweme4;
        Aweme aweme5;
        PreviewConfig previewConfigLJIJI;
        Aweme aweme6;
        Aweme aweme7;
        Intrinsics.checkNotNullParameter(view, "view");
        C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
        LandscapeFeedItem landscapeFeedItem2 = this.l;
        InterfaceC1685090tqK interfaceC1685090tqKLJIILIIL = null;
        if (landscapeFeedItem2 != null) {
            aweme = landscapeFeedItem2.getAweme();
        } else {
            aweme = null;
        }
        if (!c1694520u5X.LJFF(aweme)) {
            C1691500u0f c1691500u0f = C1691500u0f.LIZIZ;
            LandscapeFeedItem landscapeFeedItem3 = this.l;
            if (landscapeFeedItem3 != null) {
                aweme6 = landscapeFeedItem3.getAweme();
            } else {
                aweme6 = null;
            }
            if (!c1691500u0f.LIZ(aweme6)) {
                C1692490u2G c1692490u2G = C1692490u2G.LIZIZ;
                LandscapeFeedItem landscapeFeedItem4 = this.l;
                if (landscapeFeedItem4 != null) {
                    aweme7 = landscapeFeedItem4.getAweme();
                } else {
                    aweme7 = null;
                }
                c1692490u2G.LIZJ(aweme7);
            }
        }
        LandscapeFeedItem landscapeFeedItem5 = this.l;
        if (landscapeFeedItem5 != null && (aweme5 = landscapeFeedItem5.getAweme()) != null && (previewConfigLJIJI = C1693080u3D.LJIJI(aweme5)) != null) {
            Math.max(previewConfigLJIJI.startTime - 150, 0L);
        }
        LandscapeFeedItem landscapeFeedItem6 = this.l;
        if (landscapeFeedItem6 != null && (aweme4 = landscapeFeedItem6.getAweme()) != null) {
            C1693080u3D.LJIJI(aweme4);
        }
        this.y = false;
        this.z = false;
        LandscapeActivityVM landscapeActivityVMLLJZ = LLJZ();
        if (landscapeActivityVMLLJZ != null) {
            str = landscapeActivityVMLLJZ.u2;
        } else {
            str = null;
        }
        C2046107tA c2046107tALIZ = C2124808Dz.LIZ(str);
        if (c2046107tALIZ == null || (strLIZIZ = c2046107tALIZ.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        this.u = strLIZIZ;
        if (c2046107tALIZ == null || (listEmptyList = c2046107tALIZ.LIZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.v = listEmptyList;
        IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
        if (iPaymentServiceLJIILJJIL != null) {
            LandscapeFeedItem landscapeFeedItem7 = this.l;
            if (landscapeFeedItem7 != null && (aweme3 = landscapeFeedItem7.getAweme()) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LLJZ().p1);
            sb.append("_land");
            interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aid, StringBuilderCache.release(sb));
        } else {
            interfaceC1685090tqKLJI = null;
        }
        this.A = interfaceC1685090tqKLJI;
        if (interfaceC1685090tqKLJI == null && (landscapeFeedItem = this.l) != null && (aweme2 = landscapeFeedItem.getAweme()) != null) {
            C1695330u6q c1695330u6qLIZLLL = C1693430u3m.LIZIZ.LIZLLL(aweme2);
            if (c1695330u6qLIZLLL != null) {
                IPaymentService iPaymentServiceLJIILJJIL2 = PaymentService.LJIILJJIL();
                if (iPaymentServiceLJIILJJIL2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(LLJZ().p1);
                    sb2.append("_land");
                    C1693280u3X c1693280u3X = new C1693280u3X(c1695330u6qLIZLLL, StringBuilderCache.release(sb2));
                    c1693280u3X.LIZJ = getQContext().context();
                    c1693280u3X.LJ = C778570UZg.LIZIZ.LIZ(aweme2, LLJZ().g1, LLJZ().k4, LLJZ().P3, LLJZ().G2, true);
                    interfaceC1685090tqKLJIILIIL = iPaymentServiceLJIILJJIL2.LJIILIIL(c1693280u3X.LIZ());
                }
                this.A = interfaceC1685090tqKLJIILIIL;
            }
            InterfaceC1685090tqK interfaceC1685090tqK = this.A;
            if (interfaceC1685090tqK != null) {
                interfaceC1685090tqK.LJIIJJI();
            }
        }
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LJLZ(this.C);
        }
    }
}
