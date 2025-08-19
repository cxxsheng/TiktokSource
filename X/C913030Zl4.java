package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.content.res.Configuration;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.live.base.abtest.LiveClientABKeys;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.platformplayer.effect.VrEffectDownloader;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdk.utils.RoomMessageParams;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.PaidLiveTypeModifyData;
import com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveTypeModifyMessage;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler;
import com.bytedance.android.livesdkapi.floatview.InnerFloatViewTAG;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.model.LiveFloatWindowStatus;
import com.bytedance.android.livesdkapi.resolution.IResolutionService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfigBuilder;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS21S0200100_3;
import kotlin.jvm.internal.ALambdaS32S0100100_3;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zl4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913030Zl4 extends FrameLayout implements MessageHub, InterfaceC914100Zmn, OnMessageListener, C0H24, FloatFeedViewHandler.IFloatFeedContext {
    public FloatFeedViewHandler A;
    public final Lazy B;
    public final C913040Zl5 C;
    public Map<Integer, View> a;
    public View b;
    public FrameLayout c;
    public RelativeLayout d;
    public FrameLayout e;
    public FrameLayout f;
    public LivePlayerView g;
    public ILivePlayerClient h;
    public long i;
    public boolean j;
    public HSImageView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public RelativeLayout f2684m;
    public TextView n;
    public TextView o;
    public RelativeLayout p;
    public FrameLayout q;
    public final String r;
    public Room s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2685t;
    public boolean u;
    public C0H23 v;
    public C1DHJ w;
    public InterfaceC913090ZlA x;
    public final C913940ZmX y;
    public Disposable z;

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final <T extends IMessage> T LJ(String messageMethod, String str) {
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void addWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public /* bridge */ /* synthetic */ InnerContextEntity getContainContext() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public MessageHub getMessageHub() {
        return this;
    }

    public /* bridge */ /* synthetic */ FrameLayout getVideoContainer() {
        return null;
    }

    @Override // X.C0H24
    public final void onScreenOff() {
    }

    @Override // X.C0H24
    public final void onScreenOn() {
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void removeWRDSListener(IPreviewSyncDataType type, OnWRDSDataUpdateListener listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public void setContainContext(InnerContextEntity context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public C913940ZmX getFloatWindowLogger() {
        return this.y;
    }

    public final LivePlayerView getMLivePlayerView() {
        return this.g;
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public Room getRoom() {
        return this.s;
    }

    @Override // X.InterfaceC914100Zmn
    public final boolean isPaused() {
        return this.u;
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public long getShowDelay() {
        return FloatFeedViewHandler.IFloatFeedContext.DefaultImpls.getShowDelay(this);
    }

    @Override // X.InterfaceC914100Zmn
    public final void onResume() {
        C913940ZmX c913940ZmX = this.y;
        if (c913940ZmX != null) {
            c913940ZmX.LJIILIIL();
        }
    }

    private final C913010Zl2 getFeedSetting() {
        Object value = this.B.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C913010Zl2) value;
    }

    @Override // X.InterfaceC914100Zmn
    public final void LIZIZ() {
        this.u = true;
        LivePlayerView livePlayerView = this.g;
        if (livePlayerView != null) {
            livePlayerView.stop();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public IRenderView getRenderView() {
        LivePlayerView livePlayerView = this.g;
        if (livePlayerView != null) {
            return livePlayerView.getRenderView();
        }
        return null;
    }

    @Override // X.InterfaceC914100Zmn
    public final void onStart() {
        C913940ZmX c913940ZmX = this.y;
        if (c913940ZmX != null) {
            c913940ZmX.LIZ = SystemClock.elapsedRealtime();
        }
    }

    private final View getRootLayout() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d38e8, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // X.C0H24
    public final void LIZ() {
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        if (getVisibility() == 0 && (livePlayerView = this.g) != null && (client = livePlayerView.getClient()) != null && !client.isPlaying()) {
            LIZJ();
        }
    }

    @Override // X.InterfaceC914100Zmn
    public final void LIZJ() {
        LivePlayerView livePlayerView;
        this.u = false;
        Room room = this.s;
        if (room != null && (livePlayerView = this.g) != null) {
            livePlayerView.start(LJFF(room));
        }
    }

    @Override // X.InterfaceC914100Zmn
    public final void onPause() {
        C913940ZmX c913940ZmX = this.y;
        if (c913940ZmX != null && c913940ZmX.LIZ != -1) {
            c913940ZmX.LIZJ = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public ViewGroup getContainer() {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(R.id.i_q_res_0x7f0a3f9a));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i_q_res_0x7f0a3f9a);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(R.id.i_q_res_0x7f0a3f9a), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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

    @Override // X.InterfaceC914100Zmn
    public final void reset() {
        LJII();
        this.s = null;
        this.u = false;
        C913940ZmX c913940ZmX = this.y;
        if (c913940ZmX != null) {
            c913940ZmX.LIZ = -1L;
            c913940ZmX.LIZIZ = -1L;
            c913940ZmX.LIZJ = -1L;
            c913940ZmX.LIZLLL = 0L;
            c913940ZmX.LJIIJ = null;
        }
        Disposable disposable = this.z;
        if (disposable != null) {
            disposable.dispose();
        }
        this.z = null;
        C1DHJ c1dhj = this.w;
        if (c1dhj != null) {
            c1dhj.removeMessageListener(this);
        }
        C1DHJ c1dhj2 = this.w;
        if (c1dhj2 != null) {
            c1dhj2.release();
        }
        this.w = null;
        ALogger.i("VideoWatchingInnerFloatWindowView", "remove message listener");
    }

    @Override // X.InterfaceC914100Zmn
    public final void stop() {
        ALogger.i("VideoWatchingInnerFloatWindowView", "ready to stop");
        if (getFeedSetting().LIZLLL()) {
            FloatFeedViewHandler floatFeedViewHandler = this.A;
            if (floatFeedViewHandler != null) {
                floatFeedViewHandler.hide();
            }
            FloatFeedViewHandler floatFeedViewHandler2 = this.A;
            if (floatFeedViewHandler2 != null) {
                floatFeedViewHandler2.setFeedContext(null);
            }
            this.A = null;
        }
        C913940ZmX c913940ZmX = this.y;
        if (c913940ZmX != null) {
            c913940ZmX.LJFF(this.s, null);
        }
        reset();
        C0H23 c0h23 = this.v;
        if (c0h23 != null) {
            c0h23.LIZ();
        }
        this.v = null;
    }

    public final void LJII() {
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<LiveFloatWindowStatus> interfaceC1162204ZtFo1;
        C903750ZQs config;
        LivePlayerView livePlayerView = this.g;
        if (livePlayerView == null) {
            return;
        }
        livePlayerView.release();
        C0ZP4 c0zp4 = null;
        setMLivePlayerView(null);
        this.h = null;
        ALogger.i("VideoWatchingInnerFloatWindowView", "release player");
        Room room = this.s;
        if (room != null && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, room.getRoomId(), 1)) != null && (interfaceC1162204ZtFo1 = roomContextLIZLLL.fo1()) != null) {
            LiveFloatWindowStatus liveFloatWindowStatus = new LiveFloatWindowStatus();
            liveFloatWindowStatus.setShow(false);
            LivePlayerView livePlayerView2 = this.g;
            if (livePlayerView2 != null && (config = livePlayerView2.getConfig()) != null) {
                c0zp4 = config.LIZ;
            }
            liveFloatWindowStatus.setScene(c0zp4);
            interfaceC1162204ZtFo1.setValue(liveFloatWindowStatus);
        }
    }

    public final void LJIIIIZZ() {
        C913940ZmX c913940ZmX = this.y;
        if (c913940ZmX != null) {
            c913940ZmX.LJI(this.s, null);
        }
        HSImageView hSImageView = this.k;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
        View view = this.l;
        if (view != null) {
            view.setVisibility(0);
        }
        RelativeLayout relativeLayout = this.f2684m;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        LivePlayerView livePlayerView = this.g;
        if (livePlayerView != null) {
            livePlayerView.release();
        }
        Disposable disposableSubscribe = C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).take(6L).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS32S0100100_3(this, 6L, 12), 99));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.z = disposableSubscribe;
    }

    public final void LJIIIZ() {
        Long lValueOf;
        Room currentRoomFromRoomContext = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoomFromRoomContext();
        Long lValueOf2 = null;
        if (currentRoomFromRoomContext != null) {
            lValueOf = Long.valueOf(currentRoomFromRoomContext.getId());
        } else {
            lValueOf = null;
        }
        Room room = this.s;
        if (room != null) {
            lValueOf2 = Long.valueOf(room.getId());
        }
        if (!Intrinsics.areEqual(lValueOf, lValueOf2) && System.currentTimeMillis() - this.i >= 5000) {
            this.i = System.currentTimeMillis();
            Room room2 = this.s;
            if (room2 != null) {
                long awemeUserId = UserIdCompat.Companion.toAwemeUserId(room2.getOwnerUserIdString());
                String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.floatview.inner.VideoWatchingInnerFloatWindowView$checkLiveAlive$requestTag$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                }).second;
                C1713006gX.LIZLLL().getClass();
                ((InterfaceC918970Zue) ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).checkUserLiveStatus(str, room2.getOwnerUserIdString(), ProfileManager.VERSION).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).as(C1634230sWI.LIZJ(this))).LIZJ(new AConsumerS109S0100000_22((Function1) new ALambdaS21S0200100_3(room2, this, awemeUserId, 3), 99), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(113), 99));
            }
        }
    }

    public void setFloatViewListener(InterfaceC913090ZlA interfaceC913090ZlA) {
        this.x = interfaceC913090ZlA;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        InterfaceC913090ZlA interfaceC913090ZlA = this.x;
        if (interfaceC913090ZlA != null) {
            interfaceC913090ZlA.onConfigurationChanged(newConfig);
        }
    }

    public final void setMLivePlayerView(LivePlayerView livePlayerView) {
        IRenderView renderView;
        FloatFeedViewHandler floatFeedViewHandler = this.A;
        if (floatFeedViewHandler != null) {
            if (livePlayerView != null) {
                renderView = livePlayerView.getRenderView();
            } else {
                renderView = null;
            }
            floatFeedViewHandler.setPlayer(renderView);
        }
        this.g = livePlayerView;
    }

    public final void LJI(String str) {
        if (!getFeedSetting().LIZLLL()) {
            return;
        }
        if (this.A == null) {
            FloatFeedViewHandler floatFeedViewHandler = new FloatFeedViewHandler(7);
            this.A = floatFeedViewHandler;
            floatFeedViewHandler.setFeedContext(this);
        }
        FloatFeedViewHandler floatFeedViewHandler2 = this.A;
        if (floatFeedViewHandler2 != null) {
            floatFeedViewHandler2.onSei(str);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.flo2.inn1.VideoWatchingInnerFloatWindowView", "com_bytedance_android_livesdk_floatview_inner_VideoWatchingInnerFloatWindowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final LiveRequest LJFF(Room room) {
        String multiStreamDefaultQualitySdkKey;
        VideoEffectInitConfigBuilder videoEffectInitConfigBuilderLJ;
        VrEffectDownloader vrEffectDownloaderQ;
        C0ZUV windowDefaultResolutionSdkKey;
        IResolutionService iResolutionService = (IResolutionService) ServiceManager.getService(IResolutionService.class);
        if (iResolutionService == null || (windowDefaultResolutionSdkKey = iResolutionService.getWindowDefaultResolutionSdkKey(room, "inner_float_window_resolution")) == null || (multiStreamDefaultQualitySdkKey = windowDefaultResolutionSdkKey.LIZ) == null) {
            multiStreamDefaultQualitySdkKey = room.getMultiStreamDefaultQualitySdkKey();
            Intrinsics.checkNotNullExpressionValue(multiStreamDefaultQualitySdkKey, "getMultiStreamDefaultQualitySdkKey(...)");
        }
        LiveRequest.Builder builder = new LiveRequest.Builder();
        String multiStreamData = room.getMultiStreamData();
        Intrinsics.checkNotNullExpressionValue(multiStreamData, "getMultiStreamData(...)");
        builder.streamData(multiStreamData);
        builder.LIZIZ(multiStreamDefaultQualitySdkKey);
        LiveMode streamType = room.getStreamType();
        Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
        builder.LIZJ(C0ZTC.LIZ(streamType));
        builder.LJI = true;
        builder.mute(true);
        LiveRequest liveRequest = builder.build();
        ILivePlayerClient iLivePlayerClient = this.h;
        Intrinsics.checkNotNullParameter(liveRequest, "liveRequest");
        if (!C0ZLU.LIZ.getValue().booleanValue() && iLivePlayerClient != null) {
            ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
            if (iLivePlatformPlayerService != null && (vrEffectDownloaderQ = iLivePlatformPlayerService.q()) != null) {
                videoEffectInitConfigBuilderLJ = vrEffectDownloaderQ.LJ(iLivePlayerClient);
            } else {
                videoEffectInitConfigBuilderLJ = null;
            }
            liveRequest.LJJIII = videoEffectInitConfigBuilderLJ;
        }
        return liveRequest;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C1621690sC4 c1621690sC4;
        PaidLiveTypeModifyData paidLiveTypeModifyData;
        if (iMessage instanceof ControlMessage) {
            ControlMessage controlMessage = (ControlMessage) iMessage;
            if (controlMessage != null && controlMessage.getAction() == 3) {
                ALogger.i("VideoWatchingInnerFloatWindowView", "receive live end message");
                LJIIIIZZ();
                return;
            }
            return;
        }
        if (iMessage instanceof WebcastPaidLiveTypeModifyMessage) {
            final WebcastPaidLiveTypeModifyMessage webcastPaidLiveTypeModifyMessage = (WebcastPaidLiveTypeModifyMessage) iMessage;
            if (webcastPaidLiveTypeModifyMessage == null || (paidLiveTypeModifyData = webcastPaidLiveTypeModifyMessage.paidLiveModifyData) == null) {
                return;
            }
            if (paidLiveTypeModifyData.c != 2 && paidLiveTypeModifyData.c != 1) {
                return;
            }
            LJIIIIZZ();
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.07WM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2556109tE c2556109tE;
                    InterfaceC913090ZlA interfaceC913090ZlA = this.a.x;
                    if (interfaceC913090ZlA != null) {
                        interfaceC913090ZlA.LIZJ();
                    }
                    PaidLiveTypeModifyData paidLiveTypeModifyData2 = webcastPaidLiveTypeModifyMessage.paidLiveModifyData;
                    if (paidLiveTypeModifyData2 != null && (c2556109tE = paidLiveTypeModifyData2.b) != null && c2556109tE.c == 101) {
                        ToastUtil.centerToast(R.string.__res_0x7f11b172);
                    }
                }
            });
            return;
        }
        if (!(iMessage instanceof C1621690sC4) || (c1621690sC4 = (C1621690sC4) iMessage) == null || c1621690sC4.getAction() != 11) {
            return;
        }
        ALogger.i("VideoWatchingInnerFloatWindowView", "receive kick out message");
        LJIIIIZZ();
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void addMessageListener(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1DHJ c1dhj = this.w;
        if (c1dhj != null) {
            c1dhj.addMessageListener(i, listener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void removeMessageListener(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1DHJ c1dhj = this.w;
        if (c1dhj != null) {
            c1dhj.removeMessageListener(i, listener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void addMessageListener(String method, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1DHJ c1dhj = this.w;
        if (c1dhj != null) {
            c1dhj.addMessageListener(method, listener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.MessageHub
    public final void removeMessageListener(String method, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1DHJ c1dhj = this.w;
        if (c1dhj != null) {
            c1dhj.removeMessageListener(method, listener);
        }
    }

    @Override // X.InterfaceC914100Zmn
    public final void LIZLLL(Room room, boolean z) {
        List<String> urls;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<LiveFloatWindowStatus> interfaceC1162204ZtFo1;
        C903750ZQs config;
        ImageModel avatarThumb;
        ILivePlayerClient client;
        ViewGroup viewGroup;
        IRenderView renderView;
        ViewGroup viewGroup2;
        if (!Room.isValid(room)) {
            ALogger.i("VideoWatchingInnerFloatWindowView", "room is not valid, return");
            return;
        }
        if (room == null) {
            return;
        }
        Room room2 = this.s;
        if (room2 != null && room2.getId() == room.getId()) {
            return;
        }
        ALogger.i("VideoWatchingInnerFloatWindowView", "ready to start");
        this.j = true;
        this.u = false;
        Context contextLJI = C1621630sBy.LJI();
        RoomMessageParams.Builder builder = new RoomMessageParams.Builder();
        builder.setRoomId(room.getId());
        builder.setAnchor(false);
        builder.setMedia(room.isMediaRoom());
        builder.setEpisode(room.isMergeVSRoom());
        String ownerUserIdString = room.getOwnerUserIdString();
        builder.LIZIZ = ownerUserIdString;
        UserIdCompat.CC.toAwemeUserId(ownerUserIdString);
        C1DHJ c1dhjLIZ = C1407680mct.LIZ(contextLJI, builder.build());
        this.w = c1dhjLIZ;
        c1dhjLIZ.addMessageListener(MessageType.CONTROL.getIntType(), this);
        C1DHJ c1dhj = this.w;
        if (c1dhj != null) {
            c1dhj.addMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), this);
        }
        C1DHJ c1dhj2 = this.w;
        if (c1dhj2 != null) {
            c1dhj2.addMessageListener(MessageType.MEMBER.getIntType(), this);
        }
        C1DHJ c1dhj3 = this.w;
        if (c1dhj3 != null) {
            c1dhj3.startMessage();
        }
        ALogger.i("VideoWatchingInnerFloatWindowView", "add message listener");
        if (this.v == null) {
            C0H23 c0h23 = new C0H23(getContext());
            this.v = c0h23;
            c0h23.LIZIZ(this);
        }
        this.s = room;
        this.f2685t = z;
        LJII();
        FrameLayout frameLayout = this.e;
        C0ZP4 c0zp4 = null;
        if (frameLayout != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LivePlayerView livePlayerView = this.g;
            if (livePlayerView != null) {
                livePlayerView.setVisibility(8);
                ViewParent parent = livePlayerView.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, livePlayerView);
                }
            }
            InterfaceC914100Zmn.LLJJI.getClass();
            C0ZP5 c0zp5 = C908360ZdX.LIZLLL;
            String idStr = room.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
            setMLivePlayerView(new LivePlayerView(context, C284040Axz.LIZ(c0zp5, idStr)));
            ALogger.i("VideoWatchingInnerFloatWindowView", "create new LivePlayerView");
            LivePlayerView livePlayerView2 = this.g;
            if (livePlayerView2 != null) {
                client = livePlayerView2.getClient();
            } else {
                client = null;
            }
            this.h = client;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            LivePlayerView livePlayerView3 = this.g;
            if (livePlayerView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView3, layoutParams);
            }
            LivePlayerView livePlayerView4 = this.g;
            if (livePlayerView4 != null && (renderView = livePlayerView4.getRenderView()) != null) {
                renderView.setLayoutParams(layoutParams);
            }
            LivePlayerView livePlayerView5 = this.g;
            if (livePlayerView5 != null) {
                livePlayerView5.setVisibility(0);
            }
            LivePlayerView livePlayerView6 = this.g;
            if (livePlayerView6 != null) {
                livePlayerView6.setScaleType(2);
            }
            if (frameLayout.indexOfChild(this.g) < 0) {
                LivePlayerView livePlayerView7 = this.g;
                if (livePlayerView7 != null) {
                    livePlayerView7.setVisibility(8);
                    ViewParent parent2 = livePlayerView7.getParent();
                    if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, livePlayerView7);
                    }
                }
                LivePlayerView livePlayerView8 = this.g;
                if (livePlayerView8 != null) {
                    livePlayerView8.setVisibility(0);
                }
                frameLayout.addView(this.g);
            }
            LiveRequest liveRequestLJFF = LJFF(room);
            ILivePlayerClient iLivePlayerClient = this.h;
            if (iLivePlayerClient != null) {
                iLivePlayerClient.stream(liveRequestLJFF, new ALambdaS906S0100000_22(this, 225));
            }
            ALogger.i("VideoWatchingInnerFloatWindowView", "start player");
        }
        float screenWidth = UIUtils.getScreenWidth(getContext()) / UIUtils.getScreenHeight(getContext());
        User owner = room.getOwner();
        if (owner != null && (avatarThumb = owner.getAvatarThumb()) != null) {
            urls = avatarThumb.getUrls();
        } else {
            urls = null;
        }
        if (Lists.notEmpty(urls)) {
            ImageLoader.LJIIIZ(this.k, new ImageModel(null, urls), new LiveBlurProcessor(2, screenWidth, null));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("res://");
            sb.append(getContext().getPackageName());
            sb.append('/');
            sb.append(R.drawable.__res_0x7f086a1f);
            LiveImageUtils.LJIILLIIL(this.k, StringBuilderCache.release(sb), new LiveBlurProcessor(5, screenWidth, null));
        }
        Room room3 = this.s;
        if (room3 != null && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, room3.getRoomId(), 1)) != null && (interfaceC1162204ZtFo1 = roomContextLIZLLL.fo1()) != null) {
            LiveFloatWindowStatus liveFloatWindowStatus = new LiveFloatWindowStatus();
            liveFloatWindowStatus.setShow(true);
            LivePlayerView livePlayerView9 = this.g;
            if (livePlayerView9 != null && (config = livePlayerView9.getConfig()) != null) {
                c0zp4 = config.LIZ;
            }
            liveFloatWindowStatus.setScene(c0zp4);
            interfaceC1162204ZtFo1.setValue(liveFloatWindowStatus);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C913030Zl4(Context context, String tag, HashMap mobParams) {
        String str;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.a = new LinkedHashMap();
        this.j = true;
        this.r = InnerFloatViewTAG.TAG_VIDEO_PREVIEW.getTag();
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(493));
        this.C = new C913040Zl5(this);
        this.r = tag;
        View rootLayout = getRootLayout();
        this.b = rootLayout;
        if (rootLayout != null) {
            this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.i_k_res_0x7f0a3f94);
            this.k = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.i_h_res_0x7f0a3f91);
            this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.i_i_res_0x7f0a3f92);
            this.f2684m = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.i_p_res_0x7f0a3f99);
            this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.i_m_res_0x7f0a3f96);
            this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.i_f_res_0x7f0a3f8f);
            this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.i_1_res_0x7f0a3fa5);
            this.d = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.i_e_res_0x7f0a3f8e);
            this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.p8k);
            this.p = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.p8i);
            this.q = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.i_q_res_0x7f0a3f9a);
            RelativeLayout relativeLayout = this.d;
            if (relativeLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS41S0100000_3(this, 182));
            }
        }
        if (Intrinsics.areEqual(tag, InnerFloatViewTAG.TAG_LOTTERY_PREVIEW.getTag())) {
            str = "lottery";
        } else {
            str = "";
        }
        this.y = new C913940ZmX(1, MiPushMessage.KEY_CONTENT, str, mobParams);
    }
}
