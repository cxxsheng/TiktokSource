package com.bytedance.android.livesdk.floatview;

import X.C04YG;
import X.C0H23;
import X.C0H24;
import X.C0QEX;
import X.C0XNL;
import X.C0ZP4;
import X.C1133404Or;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1634230sWI;
import X.C1713006gX;
import X.C902770ZMy;
import X.C903750ZQs;
import X.C908370ZdY;
import X.C913010Zl2;
import X.C913060Zl7;
import X.C913070Zl8;
import X.C913080Zl9;
import X.C913120ZlD;
import X.C913940ZmX;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1702406ep;
import X.InterfaceC913090ZlA;
import X.InterfaceC914100Zmn;
import X.InterfaceC918970Zue;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS59S0100000_22;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS160S0100000_22;
import Y.AObjectS78S0200000_22;
import android.animation.Animator;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.customview.widget.ViewDragHelper;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.live.base.abtest.LiveClientABKeys;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.ui.AudioWaveView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowView;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerFrameLayout;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.model.ListenLiveStatus;
import com.bytedance.android.livesdkapi.model.LiveFloatWindowStatus;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.IBizAbilityHandler;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.LiveBizWindowAbilityCenter;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS21S0200100_3;
import kotlin.jvm.internal.ALambdaS49S0100100_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class VideoFloatWindowView extends FrameLayout implements InterfaceC914100Zmn, C0H24, FloatFeedViewHandler.IFloatFeedContext, IBizAbilityHandler {
    public LiveBizWindowAbilityCenter A;
    public View B;
    public FrameLayout.LayoutParams C;
    public FrameLayout.LayoutParams D;
    public boolean E;
    public C913080Zl9 F;
    public final C913060Zl7 G;
    public final AObjectS160S0100000_22 H;
    public Map<Integer, View> a;
    public InterfaceC913090ZlA b;
    public Disposable c;
    public Disposable d;
    public Disposable e;
    public int f;
    public final boolean g;
    public Room h;
    public LivePlayerView i;
    public int j;
    public int k;
    public InnerContextEntity l;

    /* renamed from: m, reason: collision with root package name */
    public final int f6447m;
    public C913940ZmX n;
    public C0H23 o;
    public long p;
    public final long q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6448t;
    public Boolean u;
    public String v;
    public final Lazy w;
    public final List<String> x;
    public final Lazy y;
    public FloatFeedViewHandler z;

    public final int getFloatContentRootViewRadius() {
        return 8;
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public MessageHub getMessageHub() {
        return null;
    }

    @Override // X.C0H24
    public final void onScreenOn() {
    }

    @Override // X.InterfaceC914100Zmn
    public final void onStart() {
    }

    @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.IBizAbilityHandler
    public LiveBizWindowAbilityCenter getBizAbilityCenter() {
        return this.A;
    }

    public InnerContextEntity getContainContext() {
        return this.l;
    }

    public final Room getCurRoomData() {
        return this.h;
    }

    public C913940ZmX getFloatWindowLogger() {
        return this.n;
    }

    public final LivePlayerView getMLivePlayerView$livesdk_release() {
        return this.i;
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public Room getRoom() {
        return this.h;
    }

    @Override // X.InterfaceC914100Zmn
    public final boolean isPaused() {
        return this.s;
    }

    public final View getCloseView() {
        return LJ(R.id.i_d_res_0x7f0a3f8d);
    }

    public final View getMuteView() {
        return LJ(R.id.i_u_res_0x7f0a3f9e);
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public long getShowDelay() {
        return FloatFeedViewHandler.IFloatFeedContext.DefaultImpls.getShowDelay(this);
    }

    @Override // X.InterfaceC914100Zmn
    public final void onResume() {
        C913940ZmX c913940ZmX = this.n;
        if (c913940ZmX != null) {
            c913940ZmX.LJIILIIL();
        }
    }

    @Override // X.InterfaceC914100Zmn
    public final void reset() {
        this.h = null;
        this.r = true;
    }

    private final C913010Zl2 getFeedSetting() {
        Object value = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C913010Zl2) value;
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public ViewGroup getContainer() {
        return (ViewGroup) LJ(R.id.i_q_res_0x7f0a3f9a);
    }

    public final DragRelativeLayout getDragLayoutView() {
        return (DragRelativeLayout) LJ(R.id.i_j_res_0x7f0a3f93);
    }

    public final RoundCornerFrameLayout getFloatContentRootView() {
        return (RoundCornerFrameLayout) LJ(R.id.i_g_res_0x7f0a3f90);
    }

    public final FrameLayout getFloatEdge() {
        return (FrameLayout) LJ(R.id.i_b_res_0x7f0a3f38);
    }

    public final int getOptimizeConfig() {
        return ((Number) this.w.getValue()).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public IRenderView getRenderView() {
        LivePlayerView livePlayerView = this.i;
        if (livePlayerView != null) {
            return livePlayerView.getRenderView();
        }
        return null;
    }

    public FrameLayout getVideoContainer() {
        return (FrameLayout) LJ(R.id.i_f_res_0x7f0a3f8f);
    }

    @Override // X.InterfaceC914100Zmn
    public final void LIZIZ() {
        this.s = true;
        LivePlayerView livePlayerView = this.i;
        if (livePlayerView != null) {
            livePlayerView.stop();
        }
        ALogger.i("VideoFloatWindowView", "pausePullStream");
    }

    @Override // X.InterfaceC914100Zmn
    public final void LIZJ() {
        LiveRequest liveRequestLJII;
        LivePlayerView livePlayerView;
        this.s = false;
        if (this.h != null && (liveRequestLJII = LJII()) != null && (livePlayerView = this.i) != null) {
            livePlayerView.start(liveRequestLJII);
        }
        ALogger.i("VideoFloatWindowView", "resumePullStream");
    }

    public final void LJIIL() {
        if (LJI() || System.currentTimeMillis() - this.p < this.q) {
            return;
        }
        this.p = System.currentTimeMillis();
        LJFF();
    }

    public final DataCenter getMDataCenter() {
        InterfaceC1702406ep<DataCenter> interfaceC1702406epZl1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1702406epZl1 = roomContextLIZLLL.zl1()) == null) {
            return null;
        }
        return interfaceC1702406epZl1.getValue();
    }

    @Override // X.InterfaceC914100Zmn
    public final void onPause() {
        C913940ZmX c913940ZmX = this.n;
        if (c913940ZmX != null && c913940ZmX.LIZ != -1) {
            c913940ZmX.LIZJ = SystemClock.elapsedRealtime();
        }
    }

    @Override // X.C0H24
    public final void onScreenOff() throws NumberFormatException {
        C913940ZmX c913940ZmX = this.n;
        if (c913940ZmX != null && c913940ZmX.LIZ != -1) {
            c913940ZmX.LIZJ = SystemClock.elapsedRealtime();
        }
        AudienceVideoResolutionManager.LJIILJJIL(true, true, this.i);
    }

    @Override // X.C0H24
    public final void LIZ() throws NumberFormatException {
        ILivePlayerClient client;
        C913940ZmX c913940ZmX = this.n;
        if (c913940ZmX != null) {
            c913940ZmX.LJIILIIL();
        }
        LivePlayerView livePlayerView = this.i;
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null && !client.isPlaying()) {
            LIZJ();
        }
        AudienceVideoResolutionManager.LJIILJJIL(false, true, this.i);
    }

    public final boolean LJI() {
        Long lValueOf;
        Room currentRoomFromRoomContext = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoomFromRoomContext();
        Long lValueOf2 = null;
        if (currentRoomFromRoomContext != null) {
            lValueOf = Long.valueOf(currentRoomFromRoomContext.getId());
        } else {
            lValueOf = null;
        }
        Room room = this.h;
        if (room != null) {
            lValueOf2 = Long.valueOf(room.getId());
        }
        return Intrinsics.areEqual(lValueOf, lValueOf2);
    }

    public final void LJIIJJI() {
        ((AudioWaveView) LJ(R.id.i_7)).onDataReceived(new short[]{100, 500, 5000, -5000, -500, -100, 0});
        ((AudioWaveView) LJ(R.id.i_7)).startAnimation();
        LJ(R.id.i_7).setClickable(false);
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public final boolean isFeedEnable() {
        if (!getFeedSetting().LIZJ()) {
            ClientABTestKey<Boolean> LIVE_REV_LINK_FEED_MINI_ENABLE = LiveClientABKeys.LIVE_REV_LINK_FEED_MINI_ENABLE;
            Intrinsics.checkNotNullExpressionValue(LIVE_REV_LINK_FEED_MINI_ENABLE, "LIVE_REV_LINK_FEED_MINI_ENABLE");
            if (!((Boolean) C0QEX.LIZ(LIVE_REV_LINK_FEED_MINI_ENABLE)).booleanValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void LJFF() {
        Room room;
        if (LJI() || (room = this.h) == null) {
            return;
        }
        long awemeUserId = UserIdCompat.Companion.toAwemeUserId(room.getOwnerUserIdString());
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.floatview.VideoFloatWindowView$checkLiveAlive$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        C1713006gX.LIZLLL().getClass();
        ((InterfaceC918970Zue) ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).checkUserLiveStatus(str, room.getOwnerUserIdString(), ProfileManager.VERSION).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).as(C1634230sWI.LIZJ(this))).LIZJ(new AConsumerS109S0100000_22((Function1) new ALambdaS21S0200100_3(room, this, awemeUserId, 2), 97), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(111), 97));
    }

    public final void LJIIIZ() {
        InterfaceC1162204Zt<LiveFloatWindowStatus> interfaceC1162204ZtFo1;
        C903750ZQs config;
        Room room = this.h;
        if (room != null) {
            C0ZP4 c0zp4 = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, room.getRoomId(), 1);
            if (roomContextLIZLLL != null && (interfaceC1162204ZtFo1 = roomContextLIZLLL.fo1()) != null) {
                LiveFloatWindowStatus liveFloatWindowStatus = new LiveFloatWindowStatus();
                liveFloatWindowStatus.setShow(false);
                LivePlayerView livePlayerView = this.i;
                if (livePlayerView != null && (config = livePlayerView.getConfig()) != null) {
                    c0zp4 = config.LIZ;
                }
                liveFloatWindowStatus.setScene(c0zp4);
                interfaceC1162204ZtFo1.setValue(liveFloatWindowStatus);
            }
        }
        if (this.f6447m == 1) {
            AudienceVideoResolutionManager.LJJ(this.v);
        }
        this.v = "";
        LivePlayerView livePlayerView2 = this.i;
        if (livePlayerView2 != null) {
            livePlayerView2.release();
        }
        ALogger.i("VideoFloatWindowView", "release player");
    }

    public final boolean LJIILJJIL() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        ListenLiveStatus listenLiveStatus;
        InnerContextEntity.InnerFloatExtra innerFloatExtra;
        Room room = this.h;
        if (room != null && room.isCompoundScene()) {
            return false;
        }
        if (this.f6447m == 0 && C908370ZdY.LIZ.getValue().booleanValue()) {
            return false;
        }
        InnerContextEntity innerContextEntity = this.l;
        if (innerContextEntity != null && (innerFloatExtra = innerContextEntity.LJFF) != null && innerFloatExtra.getForceNotSharedLiveClient()) {
            return false;
        }
        Room room2 = this.h;
        if (room2 != null) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, room2.getRoomId(), 1);
            if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.M9.LIZ(roomContextLIZLLL, RoomContext.S9[60])) != null && (listenLiveStatus = (ListenLiveStatus) interfaceC1162304Zu.getValue()) != null && listenLiveStatus.isOpen()) {
                return false;
            }
        }
        return C913120ZlD.LIZ.getValue().LIZIZ();
    }

    @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.IBizAbilityHandler
    public final void resumeIconLayout() {
        AbsLiveBizWindowLayoutAbility curLayoutAbility;
        String bizTag;
        if (this.f6447m != 1) {
            return;
        }
        if (!this.E) {
            ALogger.i("VideoFloatWindowView", "biz window platform: icon layout not changed, no need resume");
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJ(R.id.i_d_res_0x7f0a3f8d), this.D);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJ(R.id.i_u_res_0x7f0a3f9e), this.C);
        LiveBizWindowAbilityCenter liveBizWindowAbilityCenter = this.A;
        if (liveBizWindowAbilityCenter != null && (curLayoutAbility = liveBizWindowAbilityCenter.getCurLayoutAbility()) != null && (bizTag = curLayoutAbility.getBizTag()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("biz window platform: {");
            sb.append(bizTag);
            sb.append("}} icon layout resumed");
            ALogger.i("VideoFloatWindowView", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdkapi.roomplayer.LiveRequest LJII() {
        /*
            r7 = this;
            com.bytedance.android.livesdkapi.model.InnerContextEntity r0 = r7.l
            r4 = 0
            r3 = 1
            if (r0 == 0) goto Lc0
            com.bytedance.android.livesdkapi.model.InnerContextEntity$InnerFloatExtra r0 = r0.LJFF
            if (r0 == 0) goto Lc0
            boolean r0 = r0.getMute()
            if (r0 != r3) goto Lc0
            r2 = 1
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r7.u = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "enterExtra.mute is "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "VideoFloatWindowView"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            com.bytedance.android.livesdkapi.model.InnerContextEntity r0 = r7.l
            r5 = 0
            if (r0 == 0) goto Lbe
            com.bytedance.android.livesdkapi.model.InnerContextEntity$InnerFloatExtra r0 = r0.LJFF
            if (r0 == 0) goto Lbe
            java.lang.String r5 = r0.getResolution()
            if (r5 == 0) goto Lbe
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 != 0) goto Lbe
            r0 = 0
        L42:
            java.lang.String r6 = ""
            if (r0 == 0) goto L64
            com.bytedance.android.livesdkapi.depend.model.live.Room r5 = r7.h
            if (r5 == 0) goto Lbc
            int r0 = r7.f6447m
            if (r0 != r3) goto Lb9
            java.lang.String r1 = "inner_float_window_resolution"
        L50:
            java.lang.Class<com.bytedance.android.livesdkapi.resolution.IResolutionService> r0 = com.bytedance.android.livesdkapi.resolution.IResolutionService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdkapi.resolution.IResolutionService r0 = (com.bytedance.android.livesdkapi.resolution.IResolutionService) r0
            if (r0 == 0) goto Lbc
            X.0ZUV r0 = r0.getWindowDefaultResolutionSdkKey(r5, r1)
            if (r0 == 0) goto Lbc
            java.lang.String r5 = r0.LIZ
            if (r5 == 0) goto Lbc
        L64:
            com.bytedance.android.livesdkapi.roomplayer.LiveRequest$Builder r1 = new com.bytedance.android.livesdkapi.roomplayer.LiveRequest$Builder
            r1.<init>()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.h
            if (r0 == 0) goto L74
            java.lang.String r0 = r0.getMultiStreamData()
            if (r0 == 0) goto L74
            r6 = r0
        L74:
            r1.streamData(r6)
            r1.LIZIZ(r5)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.h
            if (r0 == 0) goto L84
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = r0.getStreamType()
            if (r0 != 0) goto L86
        L84:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
        L86:
            com.bytedance.android.livesdkapi.model.LiveStreamType r0 = X.C0ZTC.LIZ(r0)
            r1.LIZJ(r0)
            com.bytedance.android.livesdkapi.model.InnerContextEntity r0 = r7.l
            if (r0 == 0) goto L9c
            com.bytedance.android.livesdkapi.model.InnerContextEntity$InnerFloatExtra r0 = r0.LJFF
            if (r0 == 0) goto L9c
            boolean r0 = r0.getInBackGroud()
            if (r0 != r3) goto L9c
            r4 = 1
        L9c:
            r1.LJIIIIZZ = r4
            r1.LJI = r3
            r1.mute(r2)
            com.bytedance.android.livesdk.config.LIVE_ADAPTIVE_GRADING_CONFIG r0 = com.bytedance.android.livesdk.config.LIVE_ADAPTIVE_GRADING_CONFIG.INSTANCE
            java.lang.Object r0 = r0.getValue()
            X.0ZUm r0 = (X.C904730ZUm) r0
            boolean r0 = r0.LIZJ()
            r1.LJIJJ = r0
            com.bytedance.android.livesdk.performance.AddAdaptiveGradingParamKt.addAdaptiveGradingParam(r1)
            com.bytedance.android.livesdkapi.roomplayer.LiveRequest r0 = r1.build()
            return r0
        Lb9:
            java.lang.String r1 = "float_window_resolution"
            goto L50
        Lbc:
            r5 = r6
            goto L64
        Lbe:
            r0 = 1
            goto L42
        Lc0:
            r2 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.floatview.VideoFloatWindowView.LJII():com.bytedance.android.livesdkapi.roomplayer.LiveRequest");
    }

    @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.IBizAbilityHandler
    public final void adjustIconLayout() {
        AbsLiveBizWindowLayoutAbility curLayoutAbility;
        if (this.f6447m != 1) {
            return;
        }
        this.D = (FrameLayout.LayoutParams) LJ(R.id.i_d_res_0x7f0a3f8d).getLayoutParams();
        this.C = (FrameLayout.LayoutParams) LJ(R.id.i_u_res_0x7f0a3f9e).getLayoutParams();
        LiveBizWindowAbilityCenter liveBizWindowAbilityCenter = this.A;
        if (liveBizWindowAbilityCenter != null && (curLayoutAbility = liveBizWindowAbilityCenter.getCurLayoutAbility()) != null) {
            FrameLayout.LayoutParams closeBtnLayoutParams = curLayoutAbility.getCloseBtnLayoutParams(this.D);
            if (closeBtnLayoutParams != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJ(R.id.i_d_res_0x7f0a3f8d), closeBtnLayoutParams);
                this.E = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("biz window platform: {");
                sb.append(curLayoutAbility.getBizTag());
                sb.append("} close icon layout changed");
                ALogger.i("VideoFloatWindowView", StringBuilderCache.release(sb));
            }
            FrameLayout.LayoutParams muteBtnLayoutParams = curLayoutAbility.getMuteBtnLayoutParams(this.C);
            if (muteBtnLayoutParams != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJ(R.id.i_u_res_0x7f0a3f9e), muteBtnLayoutParams);
                this.E = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("biz window platform: {");
                sb2.append(curLayoutAbility.getBizTag());
                sb2.append("} mute icon layout changed");
                ALogger.i("VideoFloatWindowView", StringBuilderCache.release(sb2));
            }
        }
    }

    public final void LJIIJ() {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        RelativeLayout.LayoutParams layoutParams3;
        RelativeLayout.LayoutParams layoutParams4;
        RelativeLayout.LayoutParams layoutParams5;
        C913940ZmX c913940ZmX = this.n;
        if (c913940ZmX != null) {
            c913940ZmX.LJI(this.h, getContainContext());
        }
        ViewGroup.LayoutParams layoutParams6 = LJ(R.id.i_o_res_0x7f0a3f98).getLayoutParams();
        ViewGroup.LayoutParams layoutParams7 = LJ(R.id.i_l_res_0x7f0a3f95).getLayoutParams();
        LiveMode streamType = null;
        if (LJ(R.id.i_f_res_0x7f0a3f8f).getLayoutParams().width >= LJ(R.id.i_f_res_0x7f0a3f8f).getLayoutParams().height) {
            if ((layoutParams6 instanceof RelativeLayout.LayoutParams) && (layoutParams5 = (RelativeLayout.LayoutParams) layoutParams6) != null) {
                layoutParams5.topMargin = (int) UIUtils.dip2Px(getContext(), 20.0f);
            }
            Room room = this.h;
            if (room != null) {
                streamType = room.getStreamType();
            }
            if (streamType == LiveMode.AUDIO) {
                layoutParams7.width = (int) UIUtils.dip2Px(getContext(), 86.0f);
                if ((layoutParams7 instanceof RelativeLayout.LayoutParams) && (layoutParams4 = (RelativeLayout.LayoutParams) layoutParams7) != null) {
                    layoutParams4.bottomMargin = (int) UIUtils.dip2Px(getContext(), 12.0f);
                }
            } else {
                layoutParams7.width = (int) UIUtils.dip2Px(getContext(), 100.0f);
                if ((layoutParams7 instanceof RelativeLayout.LayoutParams) && (layoutParams3 = (RelativeLayout.LayoutParams) layoutParams7) != null) {
                    layoutParams3.bottomMargin = (int) UIUtils.dip2Px(getContext(), 17.0f);
                }
            }
        } else {
            if ((layoutParams7 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams7) != null) {
                layoutParams2.bottomMargin = (int) UIUtils.dip2Px(getContext(), 16.0f);
            }
            layoutParams7.width = (int) UIUtils.dip2Px(getContext(), 93.0f);
            if ((layoutParams6 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams6) != null) {
                layoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), 73.0f);
            }
        }
        if (this.f6447m == 1) {
            ((TextView) LJ(R.id.i_l_res_0x7f0a3f95)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11971d));
        } else {
            ((TextView) LJ(R.id.i_l_res_0x7f0a3f95)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11971b));
        }
        if (C1133404Or.LIZ(this.h)) {
            LJ(R.id.i_l_res_0x7f0a3f95).setVisibility(8);
        } else {
            LJ(R.id.i_l_res_0x7f0a3f95).setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJ(R.id.i_o_res_0x7f0a3f98), layoutParams6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJ(R.id.i_l_res_0x7f0a3f95), layoutParams7);
        LJ(R.id.i_p_res_0x7f0a3f99).setVisibility(0);
        ((ImageView) LJ(R.id.i_8)).setVisibility(0);
        LJ(R.id.i_6_res_0x7f0a3faa).setVisibility(8);
        LJ(R.id.i_7).setVisibility(8);
        LJ(R.id.i_6).setVisibility(8);
        LJ(R.id.i_u_res_0x7f0a3f9e).setVisibility(8);
        Disposable disposableSubscribe = C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).take(6L).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS49S0100100_22(this, 6L, 3), 97));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.c = disposableSubscribe;
        this.v = "";
        LJIIIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, android.widget.RelativeLayout$LayoutParams] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.floatview.VideoFloatWindowView.LJIILIIL():void");
    }

    @Override // X.InterfaceC914100Zmn
    public final void stop() {
        Boolean boolValueOf;
        Object objCreateFailure;
        AbsLiveBizWindowWidgetAbility curWidgetAbility;
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> backgroundHandlerRunning;
        ViewParent parent;
        ViewGroup viewGroup;
        InnerContextEntity.InnerFloatExtra innerFloatExtra;
        String str;
        InnerContextEntity innerContextEntity;
        InnerContextEntity.InnerFloatExtra innerFloatExtra2;
        InnerContextEntity.InnerFloatExtra innerFloatExtra3;
        HashMap<String, String> extParams;
        ILivePlayerClient client2;
        RoundCornerFrameLayout floatContentRootView;
        Animator animator;
        ALogger.i("LinkService", "--------- VideoFloatWindowView#stop");
        ALogger.i("VideoFloatWindowView", "stop");
        C913080Zl9 c913080Zl9 = this.F;
        if (c913080Zl9 != null) {
            Animator animator2 = c913080Zl9.LJFF;
            if (animator2 != null && animator2.isRunning() && (animator = c913080Zl9.LJFF) != null) {
                animator.cancel();
            }
            C913070Zl8 c913070Zl8 = c913080Zl9.LIZLLL;
            if (c913070Zl8 != null) {
                LayoutParamExtensionsKt.LJIIL(c913080Zl9.LIZIZ, c913070Zl8.LIZ);
                LayoutParamExtensionsKt.LJIILJJIL(c913070Zl8.LIZIZ, c913080Zl9.LIZIZ);
                LayoutParamExtensionsKt.LJIILIIL(c913080Zl9.LIZIZ, c913070Zl8.LIZJ);
                LayoutParamExtensionsKt.LJIIJJI(c913080Zl9.LIZIZ, c913070Zl8.LIZLLL);
            }
            c913080Zl9.LIZLLL = null;
            C913070Zl8 c913070Zl82 = c913080Zl9.LJ;
            if (c913070Zl82 != null && (floatContentRootView = c913080Zl9.LIZ.getFloatContentRootView()) != null) {
                LayoutParamExtensionsKt.LJIIL(floatContentRootView, c913070Zl82.LIZ);
                LayoutParamExtensionsKt.LJIILJJIL(c913070Zl82.LIZIZ, floatContentRootView);
                LayoutParamExtensionsKt.LJIILIIL(floatContentRootView, c913070Zl82.LIZJ);
                LayoutParamExtensionsKt.LJIIJJI(floatContentRootView, c913070Zl82.LIZLLL);
                int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(c913080Zl9.LIZ.getFloatContentRootViewRadius());
                floatContentRootView.updateRadius(iLJIIJ, iLJIIJ, iLJIIJ, iLJIIJ);
            }
            c913080Zl9.LJ = null;
            c913080Zl9.LJFF = null;
            FrameLayout floatEdge = c913080Zl9.LIZ.getFloatEdge();
            if (floatEdge != null) {
                floatEdge.setVisibility(0);
            }
            View closeView = c913080Zl9.LIZ.getCloseView();
            if (closeView != null) {
                closeView.setVisibility(0);
            }
            View muteView = c913080Zl9.LIZ.getMuteView();
            if (muteView != null) {
                muteView.setVisibility(0);
            }
        }
        this.F = null;
        if (getFeedSetting().LIZLLL()) {
            FloatFeedViewHandler floatFeedViewHandler = this.z;
            if (floatFeedViewHandler != null) {
                floatFeedViewHandler.hide();
            }
            FloatFeedViewHandler floatFeedViewHandler2 = this.z;
            if (floatFeedViewHandler2 != null) {
                floatFeedViewHandler2.setFeedContext(null);
            }
            this.z = null;
        }
        LivePlayerView livePlayerView = this.i;
        if (livePlayerView != null && (client2 = livePlayerView.getClient()) != null) {
            boolValueOf = Boolean.valueOf(client2.isMute());
        } else {
            boolValueOf = null;
        }
        this.u = boolValueOf;
        InnerContextEntity innerContextEntity2 = this.l;
        if (innerContextEntity2 != null && (innerFloatExtra = innerContextEntity2.LJFF) != null && innerFloatExtra.getEnableExtParams()) {
            InnerContextEntity innerContextEntity3 = this.l;
            if (innerContextEntity3 != null && (innerFloatExtra3 = innerContextEntity3.LJFF) != null && (extParams = innerFloatExtra3.getExtParams()) != null) {
                str = extParams.get("next_show_use_default_mute_config_scene");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "more_live") && (innerContextEntity = this.l) != null && (innerFloatExtra2 = innerContextEntity.LJFF) != null) {
                innerFloatExtra2.setMute(true);
            }
        }
        this.f6448t = false;
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = null;
        Disposable disposable2 = this.d;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.d = null;
        try {
            C0H23 c0h23 = this.o;
            if (c0h23 != null) {
                c0h23.LIZ();
            }
            this.o = null;
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.flo2.vid220", "sto", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            ALogger.i("VideoFloatWindowView", "Current window type:" + this.f6447m);
        }
        Disposable disposable3 = this.e;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        this.e = null;
        LJIIIZ();
        LivePlayerView livePlayerView2 = this.i;
        if (livePlayerView2 != null) {
            livePlayerView2.setVisibility(8);
            LivePlayerView livePlayerView3 = this.i;
            if (livePlayerView3 != null) {
                parent = livePlayerView3.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.i);
            }
        }
        LivePlayerView livePlayerView4 = this.i;
        if (livePlayerView4 != null && (client = livePlayerView4.getClient()) != null && (eventHub = client.getEventHub()) != null && (backgroundHandlerRunning = eventHub.getBackgroundHandlerRunning()) != null) {
            backgroundHandlerRunning.removeObserver(this.H);
        }
        setMLivePlayerView$livesdk_release(null);
        this.s = false;
        LJ(R.id.i_6).setVisibility(8);
        LJ(R.id.i_6_res_0x7f0a3faa).setVisibility(0);
        LJ(R.id.i_7).setVisibility(8);
        LJ(R.id.i_p_res_0x7f0a3f99).setVisibility(8);
        LJ(R.id.i_u_res_0x7f0a3f9e).setVisibility(0);
        LJ(R.id.i_u_res_0x7f0a3f9e).setSelected(false);
        LJ(R.id.i_b_res_0x7f0a3f38).setVisibility(8);
        ((AudioWaveView) LJ(R.id.i_7)).stopAnimation();
        C913940ZmX c913940ZmX = this.n;
        if (c913940ZmX != null) {
            c913940ZmX.LJFF(this.h, getContainContext());
        }
        C913940ZmX c913940ZmX2 = this.n;
        if (c913940ZmX2 != null) {
            c913940ZmX2.LJII(this.h, getContainContext());
        }
        C913940ZmX c913940ZmX3 = this.n;
        if (c913940ZmX3 != null) {
            c913940ZmX3.LIZ = -1L;
            c913940ZmX3.LIZIZ = -1L;
            c913940ZmX3.LIZJ = -1L;
            c913940ZmX3.LIZLLL = 0L;
            c913940ZmX3.LJIIJ = null;
        }
        if (this.f6447m == 1 && this.B != null && (((ViewGroup) LJ(R.id.i___res_0x7f0a3f88)).getChildCount() <= 0 || Intrinsics.areEqual(((ViewGroup) LJ(R.id.i___res_0x7f0a3f88)).getChildAt(0), this.B))) {
            LiveBizWindowAbilityCenter liveBizWindowAbilityCenter = this.A;
            if (liveBizWindowAbilityCenter != null && (curWidgetAbility = liveBizWindowAbilityCenter.getCurWidgetAbility()) != null) {
                curWidgetAbility.onDetach();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("biz window platform: {");
                sb.append(curWidgetAbility.getBizTag());
                sb.append("} interaction view detach");
                ALogger.i("VideoFloatWindowView", StringBuilderCache.release(sb));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) LJ(R.id.i___res_0x7f0a3f88), this.B);
            this.B = null;
        }
        resumeIconLayout();
        this.k = 0;
        this.j = 0;
        this.h = null;
        this.r = true;
    }

    public void setFloatViewListener(InterfaceC913090ZlA interfaceC913090ZlA) {
        this.b = interfaceC913090ZlA;
    }

    @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.IBizAbilityHandler
    public void setBizAbilityCenter(LiveBizWindowAbilityCenter abilityCenter) {
        Intrinsics.checkNotNullParameter(abilityCenter, "abilityCenter");
        this.A = abilityCenter;
        C913940ZmX c913940ZmX = this.n;
        if (c913940ZmX != null) {
            c913940ZmX.LJI = abilityCenter.getCurLogAbility();
        }
    }

    public void setContainContext(InnerContextEntity context) {
        String value;
        FloatWindowBusinessLine businessLine;
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = context;
        C913940ZmX c913940ZmX = this.n;
        if (c913940ZmX != null) {
            InnerContextEntity.InnerFloatExtra innerFloatExtra = context.LJFF;
            if (innerFloatExtra == null || (businessLine = innerFloatExtra.getBusinessLine()) == null || (value = businessLine.getValue()) == null) {
                value = "";
            }
            c913940ZmX.LJIIIZ = value;
        }
    }

    public final void setMLivePlayerView$livesdk_release(LivePlayerView livePlayerView) {
        IRenderView renderView;
        FloatFeedViewHandler floatFeedViewHandler = this.z;
        if (floatFeedViewHandler != null) {
            if (livePlayerView != null) {
                renderView = livePlayerView.getRenderView();
            } else {
                renderView = null;
            }
            floatFeedViewHandler.setPlayer(renderView);
        }
        this.i = livePlayerView;
    }

    public final View LJ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJIIIIZZ(String str) {
        if (!getFeedSetting().LIZLLL()) {
            return;
        }
        if (this.z == null) {
            FloatFeedViewHandler floatFeedViewHandler = new FloatFeedViewHandler(7);
            this.z = floatFeedViewHandler;
            floatFeedViewHandler.setFeedContext(this);
        }
        FloatFeedViewHandler floatFeedViewHandler2 = this.z;
        if (floatFeedViewHandler2 != null) {
            floatFeedViewHandler2.onSei(str);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration newConfig) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        InterfaceC913090ZlA interfaceC913090ZlA = this.b;
        if (interfaceC913090ZlA != null) {
            interfaceC913090ZlA.onConfigurationChanged(newConfig);
        }
        if (this.g && this.f != FoldScreenUtils.LIZ()) {
            this.f = FoldScreenUtils.LIZ();
            LJIILIIL();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.flo2.vid220", "com_bytedance_android_livesdk_floatview_VideoFloatWindowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void onLiveEvent(LiveEvent liveEvent) {
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        Long lValueOf4 = null;
        if (liveEvent.getAction() == 7) {
            IRoom room = liveEvent.getRoom();
            if (room != null) {
                lValueOf2 = Long.valueOf(room.getId());
            } else {
                lValueOf2 = null;
            }
            Room room2 = this.h;
            if (room2 != null) {
                lValueOf3 = Long.valueOf(room2.getId());
            } else {
                lValueOf3 = null;
            }
            if (Intrinsics.areEqual(lValueOf2, lValueOf3)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on receive show end dialog event, type: ");
                sb.append(this.f6447m);
                ALogger.i("VideoFloatWindowView", StringBuilderCache.release(sb));
                this.G.onRoomFinish();
            }
        }
        if (liveEvent.getAction() == 66) {
            IRoom room3 = liveEvent.getRoom();
            if (room3 != null) {
                lValueOf = Long.valueOf(room3.getId());
            } else {
                lValueOf = null;
            }
            Room room4 = this.h;
            if (room4 != null) {
                lValueOf4 = Long.valueOf(room4.getId());
            }
            if (Intrinsics.areEqual(lValueOf, lValueOf4)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("on action change to paid room, type: ");
                sb2.append(this.f6447m);
                ALogger.i("VideoFloatWindowView", StringBuilderCache.release(sb2));
                this.G.onRoomFinish();
                if (liveEvent.getRoom().isPaidSubscribeRoom()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11b172);
                }
            }
        }
        if ((liveEvent.getAction() == 20 || liveEvent.getAction() == 45) && this.f6447m == 0) {
            ALogger.i("VideoFloatWindowView", "on kick out, show end view");
            LivePlayerView livePlayerView = this.i;
            if (livePlayerView != null) {
                livePlayerView.stop();
            }
            LJIIJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFloatWindowView(Context context, int i) {
        boolean z;
        String str;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.f = FoldScreenUtils.LIZ();
        this.g = FoldScreenUtils.LJFF();
        this.f6447m = 1;
        UIUtils.dip2Px(getContext(), 13.0f);
        this.q = 5000L;
        this.r = true;
        this.u = Boolean.FALSE;
        this.v = "";
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(491));
        this.x = CollectionsKt__CollectionsKt.mutableListOf("ecom_product_detail", "gamecp_game_detail", "store_page", "com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailDialogFragment");
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(490));
        this.G = new C913060Zl7(this);
        this.H = new AObjectS160S0100000_22(this, 97);
        this.f6447m = i;
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3b75, this);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse("https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/big_party_radio_effect.webp"));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        ((DraweeView) LJ(R.id.i_x_res_0x7f0a3fa1)).setController(abstractDraweeControllerBuild);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJ(R.id.i_d_res_0x7f0a3f8d), new ACListenerS59S0100000_22(this, 18));
        LJ(R.id.i_d_res_0x7f0a3f8d).setContentDescription("关闭，按钮");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJ(R.id.i_u_res_0x7f0a3f9e), new ACListenerS59S0100000_22(this, 19));
        LJ(R.id.i_u_res_0x7f0a3f9e).setContentDescription("静音/取消静音,按钮");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJ(R.id.i_l_res_0x7f0a3f95), new ACListenerS41S0100000_3(this, 183));
        if (i == 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJ(R.id.i_f_res_0x7f0a3f8f), new ACListenerS59S0100000_22(this, 20));
        }
        DragRelativeLayout dragRelativeLayout = (DragRelativeLayout) LJ(R.id.i_j_res_0x7f0a3f93);
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        dragRelativeLayout.d = z;
        if (i == 1) {
            str = "business";
        } else {
            str = MiPushMessage.KEY_CONTENT;
        }
        this.n = new C913940ZmX(i, str, "", null);
        DragRelativeLayout dragRelativeLayout2 = (DragRelativeLayout) LJ(R.id.i_j_res_0x7f0a3f93);
        ViewDragHelper.Callback callback = new ViewDragHelper.Callback() { // from class: X.0ZlC
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i2) {
                Intrinsics.checkNotNullParameter(view, "view");
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                InterfaceC913090ZlA interfaceC913090ZlA = this.LIZ.b;
                if (interfaceC913090ZlA != null) {
                    interfaceC913090ZlA.LIZLLL(releasedChild);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View changedView, int i2, int i3, int i4, int i5) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                InterfaceC913090ZlA interfaceC913090ZlA = this.LIZ.b;
                if (interfaceC913090ZlA != null) {
                    interfaceC913090ZlA.LJ(changedView);
                }
            }
        };
        dragRelativeLayout2.getClass();
        dragRelativeLayout2.e = callback;
    }

    @Override // X.InterfaceC914100Zmn
    public final void LIZLLL(Room room, boolean z) {
        Object obj;
        boolean z2;
        LiveMode streamType;
        List<String> urls;
        User owner;
        ImageModel avatarThumb;
        boolean z3;
        ImageModel avatarThumb2;
        String nickName;
        User owner2;
        User owner3;
        String idString;
        IUser iUserAuthor;
        InnerContextEntity.InnerFloatExtra innerFloatExtra;
        LiveBizWindowAbilityCenter liveBizWindowAbilityCenter;
        AbsLiveBizWindowWidgetAbility curWidgetAbility;
        View bizInteractView;
        LiveData factor$default;
        Map map;
        if (!Room.isValid(room)) {
            ALogger.i("VideoFloatWindowView", "room is not valid, return");
            return;
        }
        Room room2 = this.h;
        if (room2 != null && room != null && room2.getId() == room.getId()) {
            if (room2.getStreamType() == LiveMode.AUDIO && room2.isWithLinkMic()) {
                LJIIJJI();
                return;
            }
            return;
        }
        ALogger.i("VideoFloatWindowView", "ready to start");
        this.h = room;
        this.r = true;
        this.s = false;
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 223), 97));
        if (this.f6447m == 0 && this.o == null) {
            C0H23 c0h23 = new C0H23(getContext());
            this.o = c0h23;
            c0h23.LIZIZ(this);
        }
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "lock_screen_resolution_data", new LinkedHashMap(), false, false, 12, null)) != null && (map = (Map) factor$default.getValue()) != null) {
            obj = map.get("inner_enable");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, ProfileManager.VERSION) && this.f6447m == 1 && this.o == null) {
            C0H23 c0h232 = new C0H23(getContext());
            this.o = c0h232;
            c0h232.LIZIZ(this);
        }
        if (this.f6447m == 1 && this.d == null) {
            this.d = C1631590sS2.LIZLLL(2000L, TimeUnit.MILLISECONDS).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 224), 97), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(112), 97));
        }
        RxBus.LIZJ().LIZ(new LiveEvent(32));
        ALogger.i("LinkService", "--------- VideoFloatWindowView#startPlayer");
        ViewGroup.LayoutParams layoutParams = LJ(R.id.i_f_res_0x7f0a3f8f).getLayoutParams();
        layoutParams.width = 1;
        layoutParams.height = 1;
        TimonTransmit.android_view_View_post(LJ(R.id.i_f_res_0x7f0a3f8f), new Runnable() { // from class: X.0ZdW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0ZP5 c0zp5;
                String string;
                ViewGroup.LayoutParams layoutParams2;
                InterfaceC1162204Zt<LiveFloatWindowStatus> interfaceC1162204ZtFo1;
                C903750ZQs config;
                LivePlayerView mLivePlayerView$livesdk_release;
                ILivePlayerClient client;
                ILivePlayerClient client2;
                LifecycleOwner lifecycleOwner;
                LivePlayerView livePlayerView;
                ILivePlayerClient client3;
                ILivePlayerClient client4;
                C903530ZPw c903530ZPwContext;
                String currentResolution;
                int optShareOuterFloatWindowResolutionStrategy;
                ILivePlayerClient client5;
                LivePlayerView mLivePlayerView$livesdk_release2;
                ILivePlayerClient client6;
                String currentResolution2;
                ILivePlayerClient client7;
                ILivePlayerClient client8;
                LivePlayerView mLivePlayerView$livesdk_release3;
                ViewGroup.LayoutParams layoutParams3;
                LivePlayerView mLivePlayerView$livesdk_release4;
                ViewGroup.LayoutParams layoutParams4;
                ILivePlayerClient client9;
                String str;
                int i;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtMn1;
                C0ZP4 c0zp4 = null;
                if (this.a.getMLivePlayerView$livesdk_release() != null) {
                    this.a.LJIIIZ();
                    this.a.setMLivePlayerView$livesdk_release(null);
                    ALogger.i("VideoFloatWindowView", "make LivePlayerView null");
                }
                if (this.a.f6447m == 0) {
                    InterfaceC914100Zmn.LLJJI.getClass();
                    c0zp5 = C908360ZdX.LIZJ;
                } else {
                    InterfaceC914100Zmn.LLJJI.getClass();
                    c0zp5 = C908360ZdX.LIZIZ;
                }
                Room room3 = this.a.h;
                if (room3 == null || (string = Long.valueOf(room3.getId()).toString()) == null) {
                    string = "";
                }
                C903750ZQs c903750ZQsLIZIZ = C284040Axz.LIZIZ(c0zp5, string, this.a.LJIILJJIL(), this.a.LJIILJJIL());
                VideoFloatWindowView videoFloatWindowView = this.a;
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                videoFloatWindowView.setMLivePlayerView$livesdk_release(new LivePlayerView(context, c903750ZQsLIZIZ));
                ALogger.i("VideoFloatWindowView", "create new LivePlayerView");
                LivePlayerView mLivePlayerView$livesdk_release5 = this.a.getMLivePlayerView$livesdk_release();
                if (mLivePlayerView$livesdk_release5 != null && (client9 = mLivePlayerView$livesdk_release5.getClient()) != null) {
                    VideoFloatWindowView videoFloatWindowView2 = this.a;
                    C0ZP4 c0zp42 = client9.context().LIZIZ;
                    C0ZP4 c0zp43 = client9.context().LIZJ;
                    boolean zLJIILJJIL = videoFloatWindowView2.LJIILJJIL();
                    if (VrUtils.LJIJI(videoFloatWindowView2.getMDataCenter())) {
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                        if (VrUtils.LJJIFFI(null) && roomContextLIZLLL != null && (interfaceC1162204ZtMn1 = roomContextLIZLLL.mn1()) != null && interfaceC1162204ZtMn1.getValue().booleanValue()) {
                            i = 0;
                        } else {
                            i = 1;
                        }
                        client9.setGyroStatusInitial(i);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isSharePlayer: ");
                    sb.append(zLJIILJJIL ? 1 : 0);
                    sb.append(", creatScene: ");
                    sb.append(c0zp42);
                    sb.append(", useScene: ");
                    sb.append(c0zp43);
                    ALogger.i("VideoFloatWindowView", StringBuilderCache.release(sb));
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("isSharePlayer", String.valueOf(zLJIILJJIL ? 1 : 0));
                    linkedHashMap.put("creatScene", c0zp42.LIZ());
                    linkedHashMap.put("useScene", c0zp43.LIZ());
                    if (C908370ZdY.LIZ.getValue().booleanValue()) {
                        str = "true";
                    } else {
                        str = "false";
                    }
                    linkedHashMap.put("cancel_share_type_out", str);
                    iLiveLoggerLIZLLL.sendLog("livesdk_test_share_player", linkedHashMap, new Object[0]);
                    client9.getEventHub().getBackgroundHandlerRunning().observeForever(videoFloatWindowView2.H);
                }
                VideoFloatWindowView videoFloatWindowView3 = this.a;
                Room room4 = videoFloatWindowView3.h;
                if (room4 != null) {
                    LivePlayerView mLivePlayerView$livesdk_release6 = videoFloatWindowView3.getMLivePlayerView$livesdk_release();
                    if (mLivePlayerView$livesdk_release6 != null) {
                        layoutParams2 = mLivePlayerView$livesdk_release6.getLayoutParams();
                    } else {
                        layoutParams2 = null;
                    }
                    if (layoutParams2 == null || (mLivePlayerView$livesdk_release3 = videoFloatWindowView3.getMLivePlayerView$livesdk_release()) == null || (layoutParams3 = mLivePlayerView$livesdk_release3.getLayoutParams()) == null || layoutParams3.width != -1 || (mLivePlayerView$livesdk_release4 = videoFloatWindowView3.getMLivePlayerView$livesdk_release()) == null || (layoutParams4 = mLivePlayerView$livesdk_release4.getLayoutParams()) == null || layoutParams4.height != -1) {
                        ViewGroup.LayoutParams layoutParams5 = new ViewGroup.LayoutParams(-1, -1);
                        LivePlayerView mLivePlayerView$livesdk_release7 = videoFloatWindowView3.getMLivePlayerView$livesdk_release();
                        if (mLivePlayerView$livesdk_release7 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mLivePlayerView$livesdk_release7, layoutParams5);
                        }
                    }
                    LivePlayerView mLivePlayerView$livesdk_release8 = videoFloatWindowView3.getMLivePlayerView$livesdk_release();
                    if (mLivePlayerView$livesdk_release8 != null) {
                        mLivePlayerView$livesdk_release8.setVisibility(0);
                    }
                    LivePlayerView mLivePlayerView$livesdk_release9 = videoFloatWindowView3.getMLivePlayerView$livesdk_release();
                    if (mLivePlayerView$livesdk_release9 != null) {
                        mLivePlayerView$livesdk_release9.setScaleType(2);
                    }
                    if (((ViewGroup) videoFloatWindowView3.LJ(R.id.i_6_res_0x7f0a3faa)).indexOfChild(videoFloatWindowView3.getMLivePlayerView$livesdk_release()) < 0) {
                        ((ViewGroup) videoFloatWindowView3.LJ(R.id.i_6_res_0x7f0a3faa)).addView(videoFloatWindowView3.getMLivePlayerView$livesdk_release());
                    }
                    LiveRequest liveRequestLJII = videoFloatWindowView3.LJII();
                    LivePlayerView mLivePlayerView$livesdk_release10 = videoFloatWindowView3.getMLivePlayerView$livesdk_release();
                    if (mLivePlayerView$livesdk_release10 != null && (client4 = mLivePlayerView$livesdk_release10.getClient()) != null && (c903530ZPwContext = client4.context()) != null && c903530ZPwContext.LIZ()) {
                        LivePlayerView mLivePlayerView$livesdk_release11 = videoFloatWindowView3.getMLivePlayerView$livesdk_release();
                        if (mLivePlayerView$livesdk_release11 != null && (client8 = mLivePlayerView$livesdk_release11.getClient()) != null) {
                            currentResolution = client8.getCurrentResolution();
                        } else {
                            currentResolution = null;
                        }
                        if (!Intrinsics.areEqual(currentResolution, liveRequestLJII.LIZIZ)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("share player resolution need change to ");
                            sb2.append(liveRequestLJII.LIZIZ);
                            ALogger.i("VideoFloatWindowView", StringBuilderCache.release(sb2));
                            if (videoFloatWindowView3.f6447m == 1) {
                                LivePlayerView mLivePlayerView$livesdk_release12 = videoFloatWindowView3.getMLivePlayerView$livesdk_release();
                                if (mLivePlayerView$livesdk_release12 == null || (client7 = mLivePlayerView$livesdk_release12.getClient()) == null || (currentResolution2 = client7.getCurrentResolution()) == null) {
                                    currentResolution2 = liveRequestLJII.LIZIZ;
                                }
                                videoFloatWindowView3.v = currentResolution2;
                            }
                            if (videoFloatWindowView3.f6447m == 1 && videoFloatWindowView3.getOptimizeConfig() >= 0) {
                                optShareOuterFloatWindowResolutionStrategy = videoFloatWindowView3.getOptimizeConfig();
                            } else {
                                optShareOuterFloatWindowResolutionStrategy = C1135404Pl.LIZ.getValue().getOptShareOuterFloatWindowResolutionStrategy();
                            }
                            if (optShareOuterFloatWindowResolutionStrategy != 0) {
                                if (optShareOuterFloatWindowResolutionStrategy == 1 && (mLivePlayerView$livesdk_release2 = videoFloatWindowView3.getMLivePlayerView$livesdk_release()) != null && (client6 = mLivePlayerView$livesdk_release2.getClient()) != null) {
                                    client6.smoothSwitchResolution(liveRequestLJII.LIZIZ, 2, true);
                                }
                            } else {
                                LivePlayerView mLivePlayerView$livesdk_release13 = videoFloatWindowView3.getMLivePlayerView$livesdk_release();
                                if (mLivePlayerView$livesdk_release13 != null && (client5 = mLivePlayerView$livesdk_release13.getClient()) != null) {
                                    client5.switchResolution(liveRequestLJII.LIZIZ, "share_outer_float_window_start", null);
                                }
                            }
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("current resolution is same to ");
                            sb3.append(liveRequestLJII.LIZIZ);
                            ALogger.i("VideoFloatWindowView", StringBuilderCache.release(sb3));
                        }
                    }
                    LivePlayerView mLivePlayerView$livesdk_release14 = videoFloatWindowView3.getMLivePlayerView$livesdk_release();
                    if (mLivePlayerView$livesdk_release14 != null) {
                        mLivePlayerView$livesdk_release14.start(liveRequestLJII);
                    }
                    ALogger.i("VideoFloatWindowView", "start player");
                    LivePlayerView mLivePlayerView$livesdk_release15 = videoFloatWindowView3.getMLivePlayerView$livesdk_release();
                    if (mLivePlayerView$livesdk_release15 != null && (client2 = mLivePlayerView$livesdk_release15.getClient()) != null && (lifecycleOwner = client2.getLifecycleOwner()) != null && (livePlayerView = videoFloatWindowView3.i) != null && (client3 = livePlayerView.getClient()) != null) {
                        IRoomEventHub eventHub = client3.getEventHub();
                        eventHub.getSeiUpdate().observe(lifecycleOwner, new AObjectS160S0100000_22(videoFloatWindowView3, 105));
                        eventHub.getFirstFrame().observe(lifecycleOwner, new AObjectS160S0100000_22(videoFloatWindowView3, 106));
                        eventHub.getPlaying().observe(lifecycleOwner, new AObjectS78S0200000_22(videoFloatWindowView3, client3, 4));
                        eventHub.getSeiUpdate().observe(lifecycleOwner, new AObjectS160S0100000_22(videoFloatWindowView3, 107));
                        eventHub.getVideoSizeChanged().observe(lifecycleOwner, new AObjectS160S0100000_22(videoFloatWindowView3, 108));
                        eventHub.getPlayerMute().observe(lifecycleOwner, new AObjectS160S0100000_22(videoFloatWindowView3, 109));
                        eventHub.getPlayerMediaError().observe(lifecycleOwner, new AObjectS160S0100000_22(videoFloatWindowView3, 98));
                        eventHub.getPlayComplete().observe(lifecycleOwner, new AObjectS160S0100000_22(videoFloatWindowView3, 99));
                        if (videoFloatWindowView3.LJIILJJIL() && Intrinsics.areEqual(eventHub.getFirstFrame().getValue(), Boolean.TRUE)) {
                            videoFloatWindowView3.G.onPlayDisplayed();
                            Pair<Integer, Integer> value = eventHub.getVideoSizeChanged().getValue();
                            if (value != null) {
                                videoFloatWindowView3.G.onVideoSizeChanged(value.getFirst().intValue(), value.getSecond().intValue());
                            }
                        }
                    }
                    if (videoFloatWindowView3.LJ(R.id.i_u_res_0x7f0a3f9e).isSelected() && (mLivePlayerView$livesdk_release = videoFloatWindowView3.getMLivePlayerView$livesdk_release()) != null && (client = mLivePlayerView$livesdk_release.getClient()) != null) {
                        client.mute("VideoFloatWindowView.float_mute");
                    }
                    RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, room4.getRoomId(), 1);
                    if (roomContextLIZLLL2 != null && (interfaceC1162204ZtFo1 = roomContextLIZLLL2.fo1()) != null) {
                        LiveFloatWindowStatus liveFloatWindowStatus = new LiveFloatWindowStatus();
                        liveFloatWindowStatus.setShow(true);
                        LivePlayerView mLivePlayerView$livesdk_release16 = videoFloatWindowView3.getMLivePlayerView$livesdk_release();
                        if (mLivePlayerView$livesdk_release16 != null && (config = mLivePlayerView$livesdk_release16.getConfig()) != null) {
                            c0zp4 = config.LIZ;
                        }
                        liveFloatWindowStatus.setScene(c0zp4);
                        interfaceC1162204ZtFo1.setValue(liveFloatWindowStatus);
                    }
                }
            }
        });
        LJFF();
        adjustIconLayout();
        if (this.f6447m == 1 && (liveBizWindowAbilityCenter = this.A) != null && (curWidgetAbility = liveBizWindowAbilityCenter.getCurWidgetAbility()) != null && (bizInteractView = curWidgetAbility.getBizInteractView(getContext(), LJ(R.id.i_g_res_0x7f0a3f90).getWidth(), LJ(R.id.i_g_res_0x7f0a3f90).getHeight())) != null && ((ViewGroup) LJ(R.id.i___res_0x7f0a3f88)).indexOfChild(bizInteractView) < 0) {
            this.B = bizInteractView;
            ((ViewGroup) LJ(R.id.i___res_0x7f0a3f88)).addView(bizInteractView);
            curWidgetAbility.onAttach();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("biz window platform: {");
            sb.append(curWidgetAbility.getBizTag());
            sb.append("} interaction view attach");
            ALogger.i("VideoFloatWindowView", StringBuilderCache.release(sb));
        }
        View viewLJ = LJ(R.id.i_u_res_0x7f0a3f9e);
        InnerContextEntity innerContextEntity = this.l;
        if (innerContextEntity != null && (innerFloatExtra = innerContextEntity.LJFF) != null && innerFloatExtra.getMute()) {
            z2 = true;
        } else {
            z2 = false;
        }
        viewLJ.setSelected(z2);
        Room room3 = this.h;
        if (room3 != null) {
            streamType = room3.getStreamType();
        } else {
            streamType = null;
        }
        if (streamType == LiveMode.AUDIO) {
            ((ImageView) LJ(R.id.i_8)).setVisibility(0);
            Room room4 = this.h;
            if (room4 != null && room4.isWithLinkMic()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                LJ(R.id.i_6).setVisibility(8);
                LJ(R.id.i_7).setVisibility(0);
                LJIIJJI();
            } else {
                LJ(R.id.i_6).setVisibility(0);
                LJ(R.id.i_7).setVisibility(8);
                ImageView imageView = (ImageView) LJ(R.id.i_4);
                if (room != null && (owner3 = room.getOwner()) != null) {
                    avatarThumb2 = owner3.getAvatarThumb();
                } else {
                    avatarThumb2 = null;
                }
                LiveImageUtils.LJIJJLI(imageView, avatarThumb2, R.drawable.__res_0x7f086941);
                TextView textView = (TextView) LJ(R.id.i_5);
                if (room != null && (owner2 = room.getOwner()) != null) {
                    nickName = owner2.getNickName();
                } else {
                    nickName = null;
                }
                textView.setText(nickName);
            }
            HSImageView hSImageView = (HSImageView) LJ(R.id.i_8);
            LiveAudioBgConfig value = C902770ZMy.LIZ.getValue();
            Room room5 = this.h;
            if (room5 == null || (iUserAuthor = room5.author()) == null || (idString = iUserAuthor.getIdString()) == null) {
                idString = "0";
            }
            ImageLoader.LJIIJ(hSImageView, LiveAudioBgConfig.getBackgroundByUserId(value, idString));
        } else {
            ((ImageView) LJ(R.id.i_8)).setVisibility(8);
            float screenWidth = UIUtils.getScreenWidth(getContext()) / UIUtils.getScreenHeight(getContext());
            if (room != null && (owner = room.getOwner()) != null && (avatarThumb = owner.getAvatarThumb()) != null) {
                urls = avatarThumb.getUrls();
            } else {
                urls = null;
            }
            if (Lists.notEmpty(urls)) {
                ImageLoader.LJIIIZ((HSImageView) LJ(R.id.i_8), new ImageModel(null, urls), new LiveBlurProcessor(2, screenWidth, null));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("res://");
                sb2.append(getContext().getPackageName());
                sb2.append('/');
                sb2.append(R.drawable.__res_0x7f086a1f);
                LiveImageUtils.LJIILLIIL((HSImageView) LJ(R.id.i_8), StringBuilderCache.release(sb2), new LiveBlurProcessor(5, screenWidth, null));
            }
            LJ(R.id.i_7).setVisibility(8);
        }
        InterfaceC913090ZlA interfaceC913090ZlA = this.b;
        if (interfaceC913090ZlA != null) {
            interfaceC913090ZlA.onShow();
        }
        this.f6448t = true;
        C913940ZmX c913940ZmX = this.n;
        if (c913940ZmX != null) {
            c913940ZmX.LIZ = SystemClock.elapsedRealtime();
        }
        C913940ZmX c913940ZmX2 = this.n;
        if (c913940ZmX2 != null) {
            InnerContextEntity containContext = getContainContext();
            Room room6 = this.h;
            if (C1133404Or.LIZ(room6)) {
                c913940ZmX2.LJ("live_show", containContext, room6, null);
            }
        }
    }
}
