package X;

import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.NormalVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.ml.video.channel.mob.preload.ItemImgDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686350tsM extends NormalVideoCardHolder implements C1B93 {
    public Aweme A;
    public boolean B;
    public boolean C;
    public boolean D;
    public long E;
    public long F;
    public boolean G;
    public boolean H;
    public final AObjectS170S0100000_33 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS170S0100000_33 f3642J;
    public final C1686370tsO K;

    /* renamed from: t, reason: collision with root package name */
    public final String f3643t;
    public final String u;
    public final View v;
    public final RadiusLayout w;
    public final QUIManager x;
    public C20106213ez y;
    public Aweme z;

    @Override // X.C1B93
    public final boolean LJJIII() {
        return true;
    }

    @Override // X.C1B93
    public final float LJLLLL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final float LJZ() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZI() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        return false;
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        return this.u;
    }

    public final C09DR C2() {
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.x);
        if (interfaceC1684230towLIZIZ != null) {
            return interfaceC1684230towLIZIZ.getPlayer();
        }
        return null;
    }

    @Override // X.C1B93
    public final View LJIJJLI() {
        RadiusLayout radiusLayout = this.w;
        if (radiusLayout == null) {
            return C945360abD.LIZ(this);
        }
        return radiusLayout;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public final void t2() {
        this.E = System.currentTimeMillis();
        this.D = true;
        if (this.C) {
            play();
        }
    }

    public final void pause() {
        C1689490txQ playInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f3643t);
        sb.append(", pause");
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        C09DR c09drC2 = C2();
        if (c09drC2 != null) {
            c09drC2.pause();
        }
        C09DR c09drC22 = C2();
        if (c09drC22 != null && (playInfo = c09drC22.getPlayInfo()) != null) {
            long currentPosition = playInfo.getCurrentPosition();
            C20106213ez c20106213ez = this.y;
            if (c20106213ez != null) {
                c20106213ez.LJJJJL((int) currentPosition);
            }
            MLChannelStaticCardModel mLChannelStaticCardModel = this.l;
            if (mLChannelStaticCardModel != null) {
                mLChannelStaticCardModel.b = (int) currentPosition;
            }
        }
    }

    public final void play() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f3643t);
        sb.append(", play");
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        C2Model mCurrentData = getMCurrentData();
        if (mCurrentData instanceof InterfaceC942300aWH) {
            Lazy lazy = ItemImgDisplayManager.LIZ;
            ItemImgDisplayManager.LJIIIIZZ(((InterfaceC942300aWH) mCurrentData).getAweme());
        }
        C20106213ez c20106213ez = this.y;
        if (c20106213ez != null) {
            c20106213ez.setMute(true);
            C09DR c09drC2 = C2();
            if (c09drC2 != null) {
                c09drC2.LJJLJ(c20106213ez);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.NormalVideoCardHolder, com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void i2() throws JSONException {
        String nickname;
        User author;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        QArchLiveData<Lifecycle.Event> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        this.A = this.z;
        super.i2();
        C1686390tsQ c1686390tsQP2 = p2();
        if (c1686390tsQP2 != null && (qArchLiveData2 = c1686390tsQP2.n) != null) {
            qArchLiveData2.removeObserver(this.f3642J);
        }
        C1686390tsQ c1686390tsQP22 = p2();
        if (c1686390tsQP22 != null && (qArchLiveData = c1686390tsQP22.o) != null) {
            qArchLiveData.removeObserver(this.I);
        }
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.x);
        if (interfaceC1684230towLIZIZ != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZIZ.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LJJIJIIJI(this.K);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f3643t);
        sb.append(", stop by ");
        sb.append("unbind");
        sb.append(", author: ");
        Aweme aweme = this.z;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        C09DR c09drC2 = C2();
        if (c09drC2 != null) {
            c09drC2.stop();
        }
        this.x.unbind(DVideoContainerModule.class);
        this.y = null;
        this.G = false;
        View view = this.v;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final void D2(Aweme aweme) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MLVideoCommonMobExtentionsKt.LJFF(aweme, "homepage_mediumvideo"));
        eventMapBuilderNewBuilder.appendParam("cost_time", this.F);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_client_cover_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.card.holder.DoublePlayVideoCardHolder", "com.ss.android.ugc.aweme.ml.video.channel.card.holder.DoublePlayVideoCardHolder", "mobClientCoverPlay", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f3643t);
        sb.append(", lost focus");
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (this.C) {
            this.C = false;
            pause();
        }
    }

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f3643t);
        sb.append(", gain focus");
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (this.C) {
            return;
        }
        this.C = true;
        if (this.B && this.D) {
            play();
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.NormalVideoCardHolder, com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
    public final void r2(MLChannelStaticCardModel model, View itemView, int i) {
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        Pair<Integer, Integer> pairLIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        QArchLiveData<Lifecycle.Event> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        boolean zLJI;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.r2(model, itemView, i);
        Aweme aweme = model.a;
        if (aweme == null) {
            return;
        }
        this.z = aweme;
        if (!Intrinsics.areEqual(aweme, this.A)) {
            this.F = -1L;
            this.E = -1L;
            this.H = false;
            Aweme aweme2 = this.z;
            if (aweme2 != null) {
                zLJI = C1BCM.LJI(aweme2);
            } else {
                zLJI = true;
            }
            this.B = zLJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("刷新数据后holder复用，恢复播放卡片，cardPlayable: ");
            sb.append(this.B);
            sb.append(",  ownFocus: ");
            sb.append(this.C);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        }
        C1686390tsQ c1686390tsQP2 = p2();
        if (c1686390tsQP2 != null && (qArchLiveData2 = c1686390tsQP2.n) != null) {
            qArchLiveData2.observeForever(this.f3642J);
        }
        C1686390tsQ c1686390tsQP22 = p2();
        if (c1686390tsQP22 != null && (qArchLiveData = c1686390tsQP22.o) != null) {
            qArchLiveData.observeForever(this.I);
        }
        Aweme aweme3 = model.a;
        if (aweme3 != null && (pairLIZLLL = AnonymousClass0976.LIZLLL(aweme3)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.c4__res_0x7f0a186b)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = pairLIZLLL.getSecond().intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
        final Aweme aweme4 = model.a;
        QUIManager qUIManager = this.x;
        C1686280tsF c1686280tsF = new C1686280tsF();
        c1686280tsF.LIZ(aweme4);
        qUIManager.bind(DVideoContainerModule.class, c1686280tsF);
        this.y = InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme4, AFLambdaS391S0000000_33.get$arr$(185));
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.x);
        if (interfaceC1684230towLIZIZ != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZIZ.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LLIIJI(this.K);
        }
        C09DR c09drC2 = C2();
        if (c09drC2 != null) {
            c09drC2.LJLZ(new InterfaceC1689750txq() { // from class: X.0tsN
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
                public final void LJLLLLLL(float f, int i2) {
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
                public final void jr(int i2, long j) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBufferedPercent(String str, long j, int i2) {
                    OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i2);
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
                public final /* synthetic */ void onFrameAboutToBeRendered(int i2, long j, long j2, Map map) {
                    OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i2, j, j2, map);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i2) {
                    OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i2);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                    OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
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
                public final /* synthetic */ void onPlayCompleted(String str, int i2) {
                    OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i2);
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
                public final /* synthetic */ void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
                    OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i2, jSONObject);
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
                public final /* synthetic */ void onSeekStart(String str, int i2, float f) {
                    OnUIPlayListener.CC.$default$onSeekStart(this, str, i2, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSpeedChanged(String str, float f) {
                    OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
                    OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i2);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoSizeChanged(String str, int i2, int i3) {
                    OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i2, i3);
                }

                @Override // X.InterfaceC1689750txq
                public final void onPause() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.a.f3643t);
                    sb2.append(", onPause");
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
                    this.a.G = false;
                }

                @Override // X.InterfaceC1689750txq
                public final void onRenderFirstFrame() {
                    C1686350tsM c1686350tsM = this.a;
                    c1686350tsM.H = true;
                    c1686350tsM.G = true;
                    c1686350tsM.F = System.currentTimeMillis() - this.a.E;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.a.f3643t);
                    sb2.append(", onRenderFirstFrame");
                    C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
                    View view = this.a.v;
                    if (view != null) {
                        view.setVisibility(4);
                    }
                    this.a.D2(aweme4);
                    C0M4N c0m4n = this.a.h;
                    if (c0m4n != null) {
                        c0m4n.Ej0(new C1686380tsP(aweme4), false);
                    }
                }

                @Override // X.InterfaceC1689750txq
                public final void onResume() {
                    C1686350tsM c1686350tsM = this.a;
                    if (!c1686350tsM.G && c1686350tsM.H) {
                        c1686350tsM.G = true;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(this.a.f3643t);
                        sb2.append(", onResume Play");
                        C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
                        View view = this.a.v;
                        if (view != null) {
                            view.setVisibility(4);
                        }
                        this.a.D2(aweme4);
                    }
                    C0M4N c0m4n = this.a.h;
                    if (c0m4n != null) {
                        c0m4n.Ej0(new C1686380tsP(aweme4), false);
                    }
                }

                @Override // X.InterfaceC1689750txq
                public final void Ya(DPlayerState newState) {
                    Intrinsics.checkNotNullParameter(newState, "newState");
                }
            });
        }
        C09DR c09drC22 = C2();
        if (c09drC22 != null) {
            c09drC22.LJJLIIIJLLLLLLLZ(new InterfaceC1685070tqI() { // from class: X.07iI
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
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0tsO] */
    public C1686350tsM(View itemView, Fragment fragment, C0M4N c0m4n, IC2DisplayListener mDisplayListener) {
        super(itemView, fragment, c0m4n, mDisplayListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f3643t = "DoublePlayVideoCardHolder";
        this.u = String.valueOf(hashCode());
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c4j);
        RadiusLayout radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c6f);
        this.w = radiusLayout;
        QUIManager qUIManager = new QUIManager();
        this.x = qUIManager;
        DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.ML_VIDEO_CHANNEL);
        builderDSL.LJFF(AFLambdaS391S0000000_33.get$arr$(186));
        builderDSL.LJIIIIZZ(AFLambdaS391S0000000_33.get$arr$(187));
        builderDSL.LJ(AFLambdaS391S0000000_33.get$arr$(188));
        DClientConfig dClientConfigLIZJ = builderDSL.LIZJ();
        DVideoContainerModule dVideoContainerModule = new DVideoContainerModule(dClientConfigLIZJ, dClientConfigLIZJ.LJ, dClientConfigLIZJ.LJFF);
        this.B = true;
        this.E = -1L;
        this.F = -1L;
        this.I = new AObjectS170S0100000_33(this, 302);
        this.f3642J = new AObjectS170S0100000_33(this, 303);
        this.K = new InterfaceC20176913qO() { // from class: X.0tsO
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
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
            public final void onSurfaceDestroyed() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.f3643t);
                sb.append(", onSurfaceDestroyed");
                C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                View view = this.a.v;
                if (view != null) {
                    view.setVisibility(0);
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }
        };
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(dVideoContainerModule, context);
        if (radiusLayout != null) {
            radiusLayout.addView(qUIManager.rootView());
        }
    }
}
