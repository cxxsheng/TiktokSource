package com.bytedance.android.livesdk.castscreen.views.bytecast;

import X.AbstractC1679706bA;
import X.C04YG;
import X.C06HH;
import X.C1481430oXq;
import X.C1564205xd;
import X.C1621630sBy;
import X.C1633706Lc;
import X.C1641006Nx;
import X.C1756906nc;
import X.C1768106pQ;
import X.C1784306s2;
import X.C1784506s4;
import X.C1784706s6;
import X.C1785906sI;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC1784806s7;
import X.InterfaceC1785006s9;
import X.InterfaceC1876707Go;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.livepullstream.api.ICastScreenStreamService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastLiveScreenMode;
import com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIEventHelper;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.eventbus.VSJumpCameraEvent;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class GameCastScreenLiveConnectWidgetForByteCast extends AbstractC1679706bA implements Observer<KVData>, InterfaceC1785006s9, OnMessageListener {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(81));
    public int c = 1;
    public Room d;
    public ILivePlayerClient e;
    public IRoomEventHub f;
    public CompositeDisposable g;
    public final TransmitHandler h;
    public View i;
    public C1784306s2 j;
    public IMessageManager k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS143S0100000_3 f6243m;
    public final AObjectS143S0100000_3 n;
    public final Lazy o;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e1c;
    }

    @Override // X.AbstractC1679706bA, X.AbstractC1679606b9, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1785006s9
    public final void A0() {
        IPerformanceManager iPerformanceManager;
        this.a.LIZJ();
        if (Ig() && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
            iPerformanceManager.onModuleStop("audience_cast");
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        if (Ig()) {
            if (LiveByteCastUIManager.LJIILLIIL()) {
                vh();
                return;
            }
            ILivePlayerClient iLivePlayerClient = this.e;
            if (iLivePlayerClient == null) {
                return;
            }
            iLivePlayerClient.mute("GameCastScreenLiveConnectWidgetForByteCast.playerMute");
        }
    }

    public final boolean th() {
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        Room room = this.d;
        if (room == null || (roomSpecificSceneTypeInfo = room.sceneTypeInfo) == null || !roomSpecificSceneTypeInfo.isCommentaryRoom() || LivePlatformPlayerManager.INSTANCE.isVideoHorizontal()) {
            return true;
        }
        return false;
    }

    public final void vh() {
        ILivePlayerClient iLivePlayerClient = this.e;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.mute("GameCastScreenLiveConnectWidgetForByteCast.playerStop");
        }
        ILivePlayerClient iLivePlayerClient2 = this.e;
        if (iLivePlayerClient2 != null) {
            iLivePlayerClient2.stop();
        }
    }

    public final void Ah() {
        View view;
        ViewGroup.LayoutParams layoutParams;
        int i;
        if (PadConfigUtils.LIZJ()) {
            View view2 = this.contentView;
            Object parent = null;
            if (view2 != null) {
                parent = view2.getParent();
            }
            if ((parent instanceof FrameLayout) && (view = (View) parent) != null && (layoutParams = view.getLayoutParams()) != null) {
                int i2 = -1;
                if (OrientationUtils.LJIIL()) {
                    i = -1;
                } else {
                    i = 0;
                }
                layoutParams.width = i;
                if (!OrientationUtils.LJIIL()) {
                    i2 = 0;
                }
                layoutParams.height = i2;
            }
        }
    }

    public final void Lg() {
        Room room = this.d;
        if (room != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject = new JSONObject(room.getMultiStreamData());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cas1.vie3.byt1.gam95", "chacasstr1i", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            ((ICastScreenStreamService) ServiceManager.LJIIJ(ICastScreenStreamService.class)).getLiveStreamWrapper(jSONObject);
            room.getStreamUrl();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IPerformanceManager iPerformanceManager;
        super.onDestroy();
        if (Ig() && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
            iPerformanceManager.onModuleStop("audience_cast");
        }
        String str = LiveByteCastUIManager.LIZ;
        LiveByteCastUIManager.LIZIZ.remove(this);
        this.j = null;
        QmiHandler.removeCallbacksAndMessages2(this.h, null);
    }

    public final LiveCastLiveScreenMode uh() {
        Resources resources;
        Configuration configuration;
        Lazy lazy = LiveByteCastUIHelper.LIZ;
        if (!PadConfigUtils.LIZJ()) {
            if (isScreenPortrait()) {
                return LiveCastLiveScreenMode.LANDSCAPE_SCREEN;
            }
            return LiveCastLiveScreenMode.FULL_SCREEN;
        }
        Context context = this.context;
        if (context != null && (resources = context.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation != 1) {
            return LiveCastLiveScreenMode.FULL_SCREEN;
        }
        return LiveCastLiveScreenMode.LANDSCAPE_SCREEN;
    }

    public final void xh() {
        ViewGroup viewGroup;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("live_cast_screen_connect_status_bg_change", 0);
        }
        View view = this.i;
        if (view != null) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
        this.i = null;
        UIUtils.setViewVisibility(this.containerView, 8);
    }

    public GameCastScreenLiveConnectWidgetForByteCast() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GameCastScreenLiveConnectWidgetForByteCast_<init>_mainHandler");
        this.h = transmitHandler;
        this.f6243m = new AObjectS143S0100000_3(this, 21);
        this.n = new AObjectS143S0100000_3(this, 20);
        this.o = LazyKt__LazyJVMKt.lazy((GameCastScreenLiveConnectWidgetForByteCast$interactionToolbarObserver$2) new Function0<Observer<Boolean>>() { // from class: com.bytedance.android.livesdk.castscreen.views.bytecast.GameCastScreenLiveConnectWidgetForByteCast$interactionToolbarObserver$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Observer<Boolean> invoke() {
                return new Observer() { // from class: X.01WX
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        Boolean bool = (Boolean) obj;
                        if (bool != null) {
                            bool.booleanValue();
                            bool.booleanValue();
                        }
                    }
                };
            }
        });
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerExtraRenderController.EventHub eventHubLIZLLL;
        MutableLiveData<Boolean> mutableLiveDataLIZ;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController2;
        ILivePlayerExtraRenderController.EventHub eventHubLIZLLL2;
        MutableLiveData<Boolean> mutableLiveDataLJ;
        C1633706Lc.LIZLLL(this);
        xh();
        CompositeDisposable compositeDisposable = this.g;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        IMessageManager iMessageManager = this.k;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        C1784506s4.LIZIZ(this.context);
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (iLivePlayerExtraRenderControllerExtraRenderController2 = currentClient.extraRenderController()) != null && (eventHubLIZLLL2 = iLivePlayerExtraRenderControllerExtraRenderController2.LIZLLL()) != null && (mutableLiveDataLJ = eventHubLIZLLL2.LJ()) != null) {
            mutableLiveDataLJ.removeObserver(this.f6243m);
        }
        ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient2 != null && (iLivePlayerExtraRenderControllerExtraRenderController = currentClient2.extraRenderController()) != null && (eventHubLIZLLL = iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL()) != null && (mutableLiveDataLIZ = eventHubLIZLLL.LIZ()) != null) {
            mutableLiveDataLIZ.removeObserver(this.n);
        }
        this.f = null;
        this.e = null;
        LiveByteCastManager.LJFF();
    }

    public final void wh() {
        Room room;
        VSCameraInfo vSCameraInfoLJIILLIIL;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL == null) {
            return;
        }
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI != null && interfaceC1876707GoLJIIJJI.LIZ(this.dataCenter)) {
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI2 != null && (vSCameraInfoLJIILLIIL = interfaceC1876707GoLJIIJJI2.LJIILLIIL(this.dataCenter)) != null) {
                Room room2 = new Room();
                room2.setStreamUrl((StreamUrl) ModelUtilsKt.LIZ(StreamUrl.class, vSCameraInfoLJIILLIIL.streamUrl));
                room2.episodeExtra = roomContextLIZLLL.getRoom().getValue().episodeExtra;
                room2.roomInteractData = roomContextLIZLLL.getRoom().getValue().roomInteractData;
                room2.init();
                this.d = room2;
                Lg();
                return;
            }
            return;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        this.d = room;
        Lg();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zh() {
        /*
            r7 = this;
            android.view.View r6 = r7.contentView
            boolean r0 = r6 instanceof android.view.ViewGroup
            r5 = 0
            if (r0 == 0) goto L85
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            if (r6 == 0) goto L85
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r7.dataCenter
            r3 = 1
            if (r2 == 0) goto L19
            java.lang.String r1 = "live_cast_screen_connect_status_bg_change"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.lambda$put$1(r1, r0)
        L19:
            int r0 = r6.getChildCount()
            r4 = 0
            if (r0 >= r3) goto L74
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZ()
            if (r0 == 0) goto L93
            android.content.Context r0 = r7.context
            if (r0 == 0) goto L98
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L98
            android.content.res.Configuration r0 = r0.getConfiguration()
            if (r0 == 0) goto L98
            int r0 = r0.orientation
            if (r0 != r3) goto L98
        L3a:
            r1 = 1
        L3b:
            java.lang.String r0 = com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager.LIZ
            android.content.Context r2 = r7.context
            if (r2 == 0) goto L72
            if (r1 == 0) goto L86
            com.bytedance.android.livehostapi.business.IHostLiveByteCast r1 = com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager.LJIIIIZZ()
            if (r1 == 0) goto L72
            com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveCastSourceUIDepend r0 = com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager.LIZLLL
            android.view.View r2 = r1.getCastHalfControlView(r2, r0)
        L4f:
            if (r2 == 0) goto L72
            r2.setClickable(r4)
            r6.addView(r2)
            android.view.ViewGroup r1 = r7.containerView
            X.04Xn r0 = new X.04Xn
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            boolean r0 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r0 == 0) goto L71
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r1 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r1
            if (r1 == 0) goto L71
            r1.topToTop = r4
            r1.bottomToBottom = r4
        L71:
            r5 = r2
        L72:
            r7.i = r5
        L74:
            android.view.ViewGroup r0 = r7.containerView
            com.bytedance.common.utility.UIUtils.setViewVisibility(r0, r4)
            com.bytedance.android.livesdk.rxbus.RxBus r1 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            X.05xd r0 = new X.05xd
            r0.<init>(r3)
            r1.LIZ(r0)
        L85:
            return
        L86:
            com.bytedance.android.livehostapi.business.IHostLiveByteCast r1 = com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager.LJIIIIZZ()
            if (r1 == 0) goto L72
            com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveCastSourceUIDepend r0 = com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager.LIZLLL
            android.view.View r2 = r1.getCastLandscapeControlView(r2, r0)
            goto L4f
        L93:
            int r0 = r7.c
            if (r0 != r3) goto L98
            goto L3a
        L98:
            r1 = 0
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.castscreen.views.bytecast.GameCastScreenLiveConnectWidgetForByteCast.zh():void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        String str = LiveByteCastUIManager.LIZ;
        Intrinsics.checkNotNullParameter(this, "listener");
        LiveByteCastUIManager.LIZIZ.add(this);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (PadConfigUtils.LIZJ()) {
            if (Ig()) {
                xh();
                zh();
            }
            Ah();
        }
        super.onConfigurationChanged(newConfig);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null && (iMessage instanceof C1481430oXq)) {
            C1481430oXq c1481430oXq = (C1481430oXq) iMessage;
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("live_cast_screen_remind_notice_type", Integer.valueOf(c1481430oXq.b));
            }
            if (c1481430oXq.b == 2) {
                if (Ig()) {
                    IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ();
                    if (iHostLiveByteCastLJIIIIZZ != null) {
                        iHostLiveByteCastLJIIIIZZ.exitCasting();
                        return;
                    }
                    return;
                }
                LiveByteCastUIManager.LIZJ();
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl12;
        InterfaceC1162204Zt<String> interfaceC1162204ZtAl1;
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtAl12;
        IBaseLiveActionHandler iBaseLiveActionHandler;
        String str;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo2;
        KVData kVData = (KVData) obj;
        if (th()) {
            Room room = this.d;
            if (room != null && (roomSpecificSceneTypeInfo2 = room.sceneTypeInfo) != null && roomSpecificSceneTypeInfo2.isCommentaryRoom()) {
                if (this.j == null) {
                    this.j = new C1784306s2(this);
                }
                String str2 = LiveByteCastUIManager.LIZ;
                LiveByteCastUIManager.LJIILL(this.dataCenter, this.j);
            }
            if (kVData == null || (key = kVData.getKey()) == null) {
                return;
            }
            switch (key.hashCode()) {
                case -2060948586:
                    if (key.equals("live_cast_screen_connecting_pannel_change")) {
                        Room room2 = this.d;
                        if (room2 == null || (roomSpecificSceneTypeInfo = room2.sceneTypeInfo) == null || !roomSpecificSceneTypeInfo.isCommentaryRoom() || LivePlatformPlayerManager.INSTANCE.isVideoHorizontal()) {
                            if (Ig()) {
                                ToastUtil.centerToast(R.string.__res_0x7f119d51);
                                Lazy lazy = LiveByteCastUIEventHelper.LIZ;
                                LiveByteCastUIEventHelper.LIZLLL(this.dataCenter, "is_casting");
                                break;
                            } else {
                                if (uh() == LiveCastLiveScreenMode.FULL_SCREEN) {
                                    str = "click_cast_landscape_control";
                                } else {
                                    str = "click_cast_portrait_more";
                                }
                                String str3 = LiveByteCastUIManager.LIZ;
                                LiveByteCastUIManager.LJIJ(this.context, this.dataCenter, str, false);
                                break;
                            }
                        }
                    }
                    break;
                case -1836833765:
                    if (key.equals("cmd_widget_loaded") && !this.l) {
                        this.l = true;
                        C1641006Nx.h.getClass();
                        C1641006Nx c1641006NxLIZ = C06HH.LIZ();
                        if (c1641006NxLIZ != null && (interfaceC1162204ZtAl1 = c1641006NxLIZ.al1()) != null && (value = interfaceC1162204ZtAl1.getValue()) != null && value.length() > 0) {
                            Lazy lazy2 = LiveByteCastUIHelper.LIZ;
                            Context context = this.context;
                            if (context != null && (iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class)) != null) {
                                iBaseLiveActionHandler.handle(context, value);
                            }
                            C1641006Nx c1641006NxLIZ2 = C06HH.LIZ();
                            if (c1641006NxLIZ2 != null && (interfaceC1162204ZtAl12 = c1641006NxLIZ2.al1()) != null) {
                                interfaceC1162204ZtAl12.setValue("");
                            }
                        }
                        C1641006Nx c1641006NxLIZ3 = C06HH.LIZ();
                        if (c1641006NxLIZ3 != null && (interfaceC1162204ZtCl1 = c1641006NxLIZ3.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
                            C1641006Nx c1641006NxLIZ4 = C06HH.LIZ();
                            if (c1641006NxLIZ4 != null && (interfaceC1162204ZtCl12 = c1641006NxLIZ4.cl1()) != null) {
                                interfaceC1162204ZtCl12.setValue(Boolean.FALSE);
                            }
                            View view = this.contentView;
                            if (view != null) {
                                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.06j7
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ;
                                        LiveByteCastUIManager.LIZJ();
                                        Context context2 = this.a.context;
                                        if (context2 != null && (iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ()) != null) {
                                            iHostLiveByteCastLJIIIIZZ.startCastSearchActivity(context2, LiveByteCastUIManager.LIZLLL);
                                        }
                                    }
                                });
                                break;
                            }
                        } else {
                            C1641006Nx c1641006NxLIZ5 = C06HH.LIZ();
                            if (c1641006NxLIZ5 != null && (interfaceC1162204ZtBl1 = c1641006NxLIZ5.bl1()) != null && interfaceC1162204ZtBl1.getValue().booleanValue()) {
                                C1641006Nx c1641006NxLIZ6 = C06HH.LIZ();
                                if (c1641006NxLIZ6 != null && (interfaceC1162204ZtBl12 = c1641006NxLIZ6.bl1()) != null) {
                                    interfaceC1162204ZtBl12.setValue(Boolean.FALSE);
                                }
                                LiveByteCastUIManager.LIZJ();
                                Context context2 = this.context;
                                Intrinsics.checkNotNullExpressionValue(context2, "context");
                                IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ();
                                if (iHostLiveByteCastLJIIIIZZ != null) {
                                    iHostLiveByteCastLJIIIIZZ.startCastGuideDialog(context2, LiveByteCastUIManager.LIZLLL);
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case -170252752:
                    if (key.equals("cmd_on_live_end_fragment_show")) {
                        if (Ig()) {
                            String str4 = LiveByteCastUIManager.LIZ;
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1192d7);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                            LiveByteCastUIManager.LJIJI(strLJJIII);
                            IHostLiveByteCast iHostLiveByteCastLJIIIIZZ2 = LiveByteCastUIManager.LJIIIIZZ();
                            if (iHostLiveByteCastLJIIIIZZ2 != null) {
                                iHostLiveByteCastLJIIIIZZ2.exitCasting();
                                break;
                            }
                        } else {
                            LiveByteCastUIManager.LIZJ();
                            break;
                        }
                    }
                    break;
                case 1207005751:
                    if (key.equals("live_cast_screen_sjb_show_search_dialog")) {
                        if (Ig()) {
                            ToastUtil.centerToast(R.string.__res_0x7f119d51);
                            Lazy lazy3 = LiveByteCastUIEventHelper.LIZ;
                            LiveByteCastUIEventHelper.LIZLLL(this.dataCenter, "is_casting");
                            break;
                        } else {
                            String str5 = LiveByteCastUIManager.LIZ;
                            LiveByteCastUIManager.LJIJ(this.context, this.dataCenter, "ug_cast", false);
                            break;
                        }
                    }
                    break;
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        int iIntValue;
        IRoomEventHub eventHub;
        IMessageManager iMessageManager;
        long roomId;
        long jLongValue;
        EpisodeExtraInfo episodeComponentData;
        long jLongValue2;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerExtraRenderController.EventHub eventHubLIZLLL;
        MutableLiveData<Boolean> mutableLiveDataLIZ;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController2;
        ILivePlayerExtraRenderController.EventHub eventHubLIZLLL2;
        MutableLiveData<Boolean> mutableLiveDataLJ;
        InterfaceC1784806s7 interfaceC1784806s7;
        InterfaceC1616790s4A<Object> interfaceC1616790s4ABE;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epEm1;
        EpisodeExtraInfo episodeComponentData2;
        List<VSCameraInfo> list;
        InterfaceC1162204Zt<Long> cameraId;
        EpisodeExtraInfo episodeComponentData3;
        List<VSCameraInfo> list2;
        InterfaceC1162204Zt<Long> cameraId2;
        MutableLiveData<Boolean> playing;
        IRoomEventHub iRoomEventHub;
        MutableLiveData<Boolean> playerMute;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe2;
        Integer num;
        ViewGroup viewGroup;
        Room room;
        C1633706Lc.LIZJ(this);
        if (!th()) {
            LiveByteCastUIManager.LIZLLL();
        }
        this.l = false;
        this.a.LIZ(this.dataCenter);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        Object obj = null;
        if (roomContextLIZLLL != null) {
            if (!roomContextLIZLLL.LLFZ()) {
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    room = DataCenterExtensionsKt.room(dataCenter);
                } else {
                    room = null;
                }
                this.d = room;
                Lg();
            } else {
                ((InterfaceC918970Zue) roomContextLIZLLL.getCameraId().onValueChanged().as(autoDispose())).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 182), 93));
                wh();
            }
        }
        this.a.LIZ(this.dataCenter);
        View view = this.contentView;
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        this.e = LivePlatformPlayerManager.getCurrentClient();
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (num = (Integer) dataCenter2.get("data_screen_orientation", (String) 1)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        this.c = iIntValue;
        ILivePlayerClient iLivePlayerClient = this.e;
        if (iLivePlayerClient != null) {
            eventHub = iLivePlayerClient.getEventHub();
        } else {
            eventHub = null;
        }
        if (!(eventHub instanceof IRoomEventHub)) {
            eventHub = null;
        }
        this.f = eventHub;
        this.g = new CompositeDisposable();
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observe("live_cast_screen_connecting_pannel_change", this);
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.observe("live_cast_screen_sjb_show_search_dialog", this);
        }
        UIUtils.setViewVisibility(this.containerView, 8);
        if (!VSMediaUIConfigHelper.LIZJ(this.dataCenter)) {
            RxBus.LIZJ().LIZ(new C1564205xd(true));
        }
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZ = C06HH.LIZ();
        if (c1641006NxLIZ != null && (interfaceC1162204ZtZk1 = c1641006NxLIZ.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 183), 93))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.g);
        }
        if (!LiveByteCastUIManager.LJIILLIIL() && (iRoomEventHub = this.f) != null && (playerMute = iRoomEventHub.getPlayerMute()) != null) {
            playerMute.observe(this, new AObjectS143S0100000_3(this, 22));
        }
        C1784506s4.LIZ(this.context, new ALambdaS887S0100000_3(this, 184));
        IRoomEventHub iRoomEventHub2 = this.f;
        if (iRoomEventHub2 != null && (playing = iRoomEventHub2.getPlaying()) != null) {
            playing.observe(this, new AObjectS143S0100000_3(this, 23));
        }
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null) {
            dataCenter5.observe("cmd_on_live_end_fragment_show", this);
        }
        DataCenter dataCenter6 = this.dataCenter;
        if (dataCenter6 != null) {
            dataCenter6.observe("cmd_widget_loaded", this, true);
        }
        DataCenter dataCenter7 = this.dataCenter;
        if (dataCenter7 != null) {
            iMessageManager = (IMessageManager) dataCenter7.get("data_message_manager", (String) null);
        } else {
            iMessageManager = null;
        }
        this.k = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.REMIND.getIntType(), this);
        }
        Room room2 = this.d;
        if ((room2 == null || LiveByteCastUIManager.LJI.b != room2.getRoomId()) && Intrinsics.areEqual(C1784706s6.LIZ.getValue(), Boolean.TRUE)) {
            LiveByteCastUIManager.LJI.dl1().setValue(Boolean.FALSE);
        }
        C1768106pQ c1768106pQ = LiveByteCastUIManager.LJI;
        Room room3 = this.d;
        if (room3 != null) {
            roomId = room3.getRoomId();
        } else {
            roomId = 0;
        }
        c1768106pQ.b = roomId;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL2 != null && (cameraId2 = roomContextLIZLLL2.getCameraId()) != null) {
            jLongValue = cameraId2.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        Room room4 = this.d;
        if (room4 == null || (episodeComponentData3 = room4.getEpisodeComponentData()) == null || (list2 = episodeComponentData3.cameraInfos) == null || !(!list2.isEmpty()) || jLongValue <= 0) {
            Room room5 = this.d;
            if (room5 != null && (episodeComponentData = room5.getEpisodeComponentData()) != null) {
                jLongValue = episodeComponentData.defaultCameraId;
            } else {
                jLongValue = 0;
            }
        }
        c1768106pQ.c = jLongValue;
        c1768106pQ.e = false;
        if (th()) {
            if (this.j == null) {
                this.j = new C1784306s2(this);
            }
            LiveByteCastUIManager.LJIILL(this.dataCenter, this.j);
        }
        Lazy lazy = LiveByteCastUIHelper.LIZ;
        LiveByteCastUIHelper.LJI(this.d, this);
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL3 != null && (cameraId = roomContextLIZLLL3.getCameraId()) != null) {
            jLongValue2 = cameraId.getValue().longValue();
        } else {
            jLongValue2 = 0;
        }
        if (Ig()) {
            Room room6 = this.d;
            if (room6 != null && (episodeComponentData2 = room6.getEpisodeComponentData()) != null && (list = episodeComponentData2.cameraInfos) != null && (!list.isEmpty()) && jLongValue2 > 0) {
                DataCenter dataCenter8 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter8, "dataCenter");
                if (C1785906sI.LIZ(jLongValue2, dataCenter8)) {
                    zh();
                } else {
                    Jg(false);
                    xh();
                }
            } else {
                zh();
            }
        }
        AConsumerS91S0100000_3 aConsumerS91S0100000_3 = new AConsumerS91S0100000_3(this, 88);
        CompositeDisposable compositeDisposable = this.g;
        if (compositeDisposable != null) {
            compositeDisposable.add(RxBus.LIZJ().LIZIZ(VSJumpCameraEvent.class).subscribe(aConsumerS91S0100000_3));
        }
        RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL4 != null && (interfaceC1702406epEm1 = roomContextLIZLLL4.em1()) != null) {
            obj = (ViewModel) interfaceC1702406epEm1.getValue();
        }
        if ((obj instanceof InterfaceC1784806s7) && (interfaceC1784806s7 = (InterfaceC1784806s7) obj) != null && (interfaceC1616790s4ABE = interfaceC1784806s7.bE()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABE.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS91S0100000_3(this, 89))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.g);
        }
        Room room7 = this.d;
        if (room7 != null && (roomSpecificSceneTypeInfo = room7.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isCommentaryRoom()) {
            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient != null && (iLivePlayerExtraRenderControllerExtraRenderController2 = currentClient.extraRenderController()) != null && (eventHubLIZLLL2 = iLivePlayerExtraRenderControllerExtraRenderController2.LIZLLL()) != null && (mutableLiveDataLJ = eventHubLIZLLL2.LJ()) != null) {
                mutableLiveDataLJ.observe(this, this.f6243m);
            }
            ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient2 != null && (iLivePlayerExtraRenderControllerExtraRenderController = currentClient2.extraRenderController()) != null && (eventHubLIZLLL = iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL()) != null && (mutableLiveDataLIZ = eventHubLIZLLL.LIZ()) != null) {
                mutableLiveDataLIZ.observe(this, this.n);
            }
        }
        Ah();
        Lazy lazy2 = LiveByteCastManager.LIZIZ;
        LiveByteCastManager.LJ(this.dataCenter);
    }
}
