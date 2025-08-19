package com.bytedance.android.livesdk.castscreen.views.bytecast;

import X.AbstractC1679706bA;
import X.C04YG;
import X.C06HH;
import X.C1481430oXq;
import X.C1621630sBy;
import X.C1629006Jh;
import X.C1640706Nu;
import X.C1641006Nx;
import X.C1756906nc;
import X.C1784406s3;
import X.C1784506s4;
import X.C1785906sI;
import X.C18470075d;
import X.InterfaceC1162204Zt;
import X.InterfaceC1785006s9;
import X.InterfaceC1876707Go;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.livepullstream.api.ICastScreenStreamService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class PortraitCastScreenServiceWidgetForByteCast extends AbstractC1679706bA implements Observer<KVData>, InterfaceC1785006s9, OnMessageListener {
    public C1640706Nu b;
    public boolean d;
    public Room e;
    public ILivePlayerClient f;
    public List<String> g;
    public IRoomEventHub h;
    public CompositeDisposable i;
    public boolean j;
    public C1784406s3 k;
    public IMessageManager l;
    public final TransmitHandler n;
    public final AObjectS143S0100000_3 o;
    public int c = 1;

    /* renamed from: m, reason: collision with root package name */
    public int f6244m = 2;

    @Override // X.AbstractC1679706bA, X.AbstractC1679606b9, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1785006s9
    public final void A0() {
        this.a.LIZJ();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        this.d = true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        String str = LiveByteCastUIManager.LIZ;
        LiveByteCastUIManager.LIZIZ.remove(this);
        this.k = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        this.d = false;
        if (Ig()) {
            vh();
        }
    }

    public final boolean uh() {
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        Room room = this.e;
        if (room == null || (roomSpecificSceneTypeInfo = room.sceneTypeInfo) == null || !roomSpecificSceneTypeInfo.isCommentaryRoom() || !LivePlatformPlayerManager.INSTANCE.isVideoHorizontal()) {
            return true;
        }
        return false;
    }

    public PortraitCastScreenServiceWidgetForByteCast() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PortraitCastScreenServiceWidgetForByteCast_<init>_mainHandler");
        this.n = transmitHandler;
        this.o = new AObjectS143S0100000_3(this, 24);
    }

    public final void vh() {
        ILivePlayerClient iLivePlayerClient;
        Room room;
        if (this.j) {
            return;
        }
        int i = this.f6244m;
        if ((i == 2 || i == 1 || ((room = this.e) != null && room.isMergeVSRoom())) && (iLivePlayerClient = this.f) != null) {
            iLivePlayerClient.mute("PortraitCastScreenServiceWidgetForByteCast.playerMute");
        }
    }

    public final void Lg() {
        List<String> listReversed;
        int i;
        List<LiveCoreSDKData.Quality> qualityList;
        Room room = this.e;
        if (room != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject = new JSONObject(room.getMultiStreamData());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.cas1.vie3.byt1.por12", "chacasstr1i", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            ((ICastScreenStreamService) ServiceManager.LJIIJ(ICastScreenStreamService.class)).getLiveStreamWrapper(jSONObject);
            StreamUrl streamUrl = room.getStreamUrl();
            if (streamUrl != null && (qualityList = streamUrl.getQualityList()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(qualityList, 10));
                Iterator<T> it = qualityList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((LiveCoreSDKData.Quality) it.next()).name);
                }
                listReversed = CollectionsKt___CollectionsKt.reversed(arrayList);
            } else {
                listReversed = null;
            }
            this.g = listReversed;
            StreamUrl streamUrl2 = room.getStreamUrl();
            if (streamUrl2 != null) {
                i = streamUrl2.streamOrientation;
            } else {
                i = 2;
            }
            this.f6244m = i;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerExtraRenderController.EventHub eventHubLIZLLL;
        MutableLiveData<Boolean> mutableLiveDataLJ;
        DataCenter dataCenter;
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            int i = this.c;
            Integer num = (Integer) dataCenter2.get("data_screen_orientation", (String) 1);
            if (num != null && i == num.intValue() && (dataCenter = this.dataCenter) != null) {
                dataCenter.lambda$put$1("live_cast_screen_connect_status_bg_change", 0);
            }
        }
        CompositeDisposable compositeDisposable = this.i;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.j = false;
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.removeObserver(this);
        }
        C1784506s4.LIZIZ(this.context);
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (iLivePlayerExtraRenderControllerExtraRenderController = currentClient.extraRenderController()) != null && (eventHubLIZLLL = iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL()) != null && (mutableLiveDataLJ = eventHubLIZLLL.LJ()) != null) {
            mutableLiveDataLJ.removeObserver(this.o);
        }
        this.h = null;
        this.f = null;
        LiveByteCastManager.LJFF();
        IHostLiveByteCast iHostLiveByteCastLIZLLL = LiveByteCastManager.LIZLLL();
        if (iHostLiveByteCastLIZLLL != null) {
            iHostLiveByteCastLIZLLL.clearCompatibleResolution();
        }
        IMessageManager iMessageManager = this.l;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    public final void wh() {
        Room room;
        VSCameraInfo vSCameraInfoLJIILLIIL;
        if (C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2) == null) {
            return;
        }
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI != null && interfaceC1876707GoLJIIJJI.LIZ(this.dataCenter)) {
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI2 != null && (vSCameraInfoLJIILLIIL = interfaceC1876707GoLJIIJJI2.LJIILLIIL(this.dataCenter)) != null) {
                Room room2 = new Room();
                room2.setStreamUrl((StreamUrl) ModelUtilsKt.LIZ(StreamUrl.class, vSCameraInfoLJIILLIIL.streamUrl));
                EpisodeExtraInfo episodeComponentData = room2.getEpisodeComponentData();
                if (episodeComponentData != null) {
                    episodeComponentData.style = C18470075d.LIZ(vSCameraInfoLJIILLIIL);
                }
                room2.init();
                this.e = room2;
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
        this.e = room;
        Lg();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        String str = LiveByteCastUIManager.LIZ;
        Intrinsics.checkNotNullParameter(this, "listener");
        LiveByteCastUIManager.LIZIZ.add(this);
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

    public final void th(KeyEvent keyEvent) {
        ILivePlayerClient iLivePlayerClient;
        if (keyEvent != null) {
            if ((keyEvent.getKeyCode() == 25 || keyEvent.getKeyCode() == 24) && Ig() && (iLivePlayerClient = this.f) != null && iLivePlayerClient.isMute()) {
                this.j = true;
                ILivePlayerClient iLivePlayerClient2 = this.f;
                if (iLivePlayerClient2 != null) {
                    iLivePlayerClient2.unmute("PortraitCastScreenServiceWidgetForByteCast.resumeLive");
                }
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo2;
        KVData kVData = (KVData) obj;
        if (uh()) {
            Room room = this.e;
            if (room != null && (roomSpecificSceneTypeInfo2 = room.sceneTypeInfo) != null && roomSpecificSceneTypeInfo2.isCommentaryRoom()) {
                if (this.k == null) {
                    this.k = new C1784406s3(this);
                }
                String str = LiveByteCastUIManager.LIZ;
                LiveByteCastUIManager.LJIILL(this.dataCenter, this.k);
            }
            if (kVData != null && (key = kVData.getKey()) != null) {
                int iHashCode = key.hashCode();
                if (iHashCode != -2060948586) {
                    if (iHashCode != -170252752) {
                        if (iHashCode == 1207005751 && key.equals("live_cast_screen_sjb_show_search_dialog")) {
                            String str2 = LiveByteCastUIManager.LIZ;
                            LiveByteCastUIManager.LJIJ(this.context, this.dataCenter, "ug_cast", true);
                            return;
                        }
                        return;
                    }
                    if (!key.equals("cmd_on_live_end_fragment_show")) {
                        return;
                    }
                    if (Ig()) {
                        String str3 = LiveByteCastUIManager.LIZ;
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1192d7);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        LiveByteCastUIManager.LJIJI(strLJJIII);
                        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ();
                        if (iHostLiveByteCastLJIIIIZZ == null) {
                            return;
                        }
                        iHostLiveByteCastLJIIIIZZ.exitCasting();
                        return;
                    }
                    LiveByteCastUIManager.LIZJ();
                    return;
                }
                if (!key.equals("live_cast_screen_connecting_pannel_change")) {
                    return;
                }
                Room room2 = this.e;
                if (room2 != null && (roomSpecificSceneTypeInfo = room2.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isCommentaryRoom() && LivePlatformPlayerManager.INSTANCE.isVideoHorizontal()) {
                    return;
                }
                String str4 = LiveByteCastUIManager.LIZ;
                LiveByteCastUIManager.LJIJ(this.context, this.dataCenter, "click_cast_portrait_more", true);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        int iIntValue;
        IRoomEventHub eventHub;
        long jLongValue;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        InterfaceC1162204Zt<Long> cameraId;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl12;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        ILivePlayerExtraRenderController.EventHub eventHubLIZLLL;
        MutableLiveData<Boolean> mutableLiveDataLJ;
        MutableLiveData<Boolean> playing;
        MutableLiveData<Boolean> playerMute;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        CompositeDisposable compositeDisposable;
        Integer num;
        Room room;
        C1629006Jh c1629006Jh = C1640706Nu.c;
        DataCenter dataCenter = this.dataCenter;
        c1629006Jh.getClass();
        this.b = C1629006Jh.LIZ(dataCenter);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        IMessageManager iMessageManager = null;
        if (roomContextLIZLLL != null) {
            if (!roomContextLIZLLL.LLFZ()) {
                DataCenter dataCenter2 = this.dataCenter;
                if (dataCenter2 != null) {
                    room = DataCenterExtensionsKt.room(dataCenter2);
                } else {
                    room = null;
                }
                this.e = room;
                Lg();
            } else {
                ((InterfaceC918970Zue) roomContextLIZLLL.getCameraId().onValueChanged().as(autoDispose())).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 186), 91));
                wh();
            }
        }
        this.a.LIZ(this.dataCenter);
        this.f = LivePlatformPlayerManager.getCurrentClient();
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null && (num = (Integer) dataCenter3.get("data_screen_orientation", (String) 1)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        this.c = iIntValue;
        ILivePlayerClient iLivePlayerClient = this.f;
        if (iLivePlayerClient != null) {
            eventHub = iLivePlayerClient.getEventHub();
        } else {
            eventHub = null;
        }
        if (!(eventHub instanceof IRoomEventHub)) {
            eventHub = null;
        }
        this.h = eventHub;
        this.i = new CompositeDisposable();
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZ = C06HH.LIZ();
        if (c1641006NxLIZ != null && (interfaceC1162204ZtZk1 = c1641006NxLIZ.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 187), 91))) != null && (compositeDisposable = this.i) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
        IRoomEventHub iRoomEventHub = this.h;
        if (iRoomEventHub != null && (playerMute = iRoomEventHub.getPlayerMute()) != null) {
            playerMute.observe(this, new AObjectS143S0100000_3(this, 25));
        }
        IRoomEventHub iRoomEventHub2 = this.h;
        if (iRoomEventHub2 != null && (playing = iRoomEventHub2.getPlaying()) != null) {
            playing.observe(this, new AObjectS143S0100000_3(this, 26));
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.observe("live_cast_screen_connecting_pannel_change", this);
        }
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null) {
            dataCenter5.observe("live_cast_screen_sjb_show_search_dialog", this);
        }
        DataCenter dataCenter6 = this.dataCenter;
        if (dataCenter6 != null) {
            dataCenter6.observe("cmd_on_live_end_fragment_show", this);
        }
        C1784506s4.LIZ(this.context, new ALambdaS887S0100000_3(this, 189));
        if (uh()) {
            if (this.k == null) {
                this.k = new C1784406s3(this);
            }
            String str = LiveByteCastUIManager.LIZ;
            LiveByteCastUIManager.LJIILL(this.dataCenter, this.k);
        }
        Lazy lazy = LiveByteCastUIHelper.LIZ;
        LiveByteCastUIHelper.LJI(this.e, this);
        Room room2 = this.e;
        if (room2 != null && (roomSpecificSceneTypeInfo2 = room2.sceneTypeInfo) != null && roomSpecificSceneTypeInfo2.isCommentaryRoom()) {
            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient != null && (iLivePlayerExtraRenderControllerExtraRenderController = currentClient.extraRenderController()) != null && (eventHubLIZLLL = iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL()) != null && (mutableLiveDataLJ = eventHubLIZLLL.LJ()) != null) {
                mutableLiveDataLJ.observe(this, this.o);
            }
            C1641006Nx c1641006NxLIZ2 = C06HH.LIZ();
            if (c1641006NxLIZ2 != null && (interfaceC1162204ZtCl1 = c1641006NxLIZ2.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
                C1641006Nx c1641006NxLIZ3 = C06HH.LIZ();
                if (c1641006NxLIZ3 != null && (interfaceC1162204ZtCl12 = c1641006NxLIZ3.cl1()) != null) {
                    interfaceC1162204ZtCl12.setValue(Boolean.FALSE);
                }
                LiveByteCastUIManager.LIZJ();
                this.n.post(new Runnable() { // from class: X.06iV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ;
                        String str2 = LiveByteCastUIManager.LIZ;
                        Context context = this.a.context;
                        if (context != null && (iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ()) != null) {
                            iHostLiveByteCastLJIIIIZZ.startCastSearchActivity(context, LiveByteCastUIManager.LIZLLL);
                        }
                    }
                });
            }
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL2 != null && (cameraId = roomContextLIZLLL2.getCameraId()) != null) {
            jLongValue = cameraId.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        if (Kg()) {
            DataCenter dataCenter7 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter7, "dataCenter");
            if (!C1785906sI.LIZ(jLongValue, dataCenter7)) {
                Jg(false);
            }
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL3 != null) {
            ((InterfaceC918970Zue) roomContextLIZLLL3.getCameraId().onValueChanged().as(autoDispose())).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 188), 91));
        }
        Lazy lazy2 = LiveByteCastManager.LIZIZ;
        LiveByteCastManager.LJ(this.dataCenter);
        DataCenter dataCenter8 = this.dataCenter;
        if (dataCenter8 != null) {
            iMessageManager = (IMessageManager) dataCenter8.get("data_message_manager", (String) null);
        }
        this.l = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.REMIND.getIntType(), this);
        }
        if (TextUtils.equals((CharSequence) this.dataCenter.get("live_cast_screen_connecting_pannel_change", ""), "toolbar_cast_click")) {
            Room room3 = this.e;
            if (room3 != null && (roomSpecificSceneTypeInfo = room3.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isCommentaryRoom() && LivePlatformPlayerManager.INSTANCE.isVideoHorizontal()) {
                return;
            }
            String str2 = LiveByteCastUIManager.LIZ;
            LiveByteCastUIManager.LJIJ(this.context, this.dataCenter, "click_cast_portrait_more", true);
        }
    }
}
