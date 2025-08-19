package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.AnonymousClass0681;
import X.C061H;
import X.C062A;
import X.C06PP;
import X.C06PW;
import X.C06RT;
import X.C0C7G;
import X.C0WAJ;
import X.C1559905ww;
import X.C1566205xx;
import X.C1572805z1;
import X.C15810060v;
import X.C1627510sLS;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C1638706Na;
import X.C1644006Pb;
import X.C1673506aA;
import X.C1689206ch;
import X.C1713006gX;
import X.C1768506pU;
import X.C1769106pa;
import X.C1769206pb;
import X.C1774606qT;
import X.C1952607e5;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1409230mfO;
import X.InterfaceC1540405tn;
import X.InterfaceC1554905w8;
import X.InterfaceC1558605wj;
import X.InterfaceC1558805wl;
import X.InterfaceC1572905z2;
import X.InterfaceC1574805zL;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC639450Ovs;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.IMessageType;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarAudienceRecordBehavior;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.config.setting.NewBroadcastSharedConfig;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.record.admin.AdminRecordManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class RecordCompositeWidget extends MiddlewareRoomWidget implements Observer<KVData>, OnMessageListener, InterfaceC1558605wj, AnonymousClass0681 {
    public InterfaceC1540405tn a;
    public InterfaceC1554905w8 b;
    public InterfaceC1558805wl c;
    public C06PP d;
    public C1638706Na e;
    public final CompositeDisposable f = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.isAudienceLandscape()) {
            C1713006gX.LIZLLL().LJ().removeRecordStatsChangeListener(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.isAudienceLandscape()) {
            C1713006gX.LIZLLL().LJ().addRecordStatsChangeListener(this);
        }
    }

    public final void Ig() {
        C1638706Na c1638706Na;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0() && (c1638706Na = this.e) != null) {
            InterfaceC1558805wl interfaceC1558805wl = this.c;
            if (interfaceC1558805wl != null) {
                interfaceC1558805wl.R11(c1638706Na);
            }
            C1774606qT.LIZIZ().LIZLLL();
            C1638706Na c1638706Na2 = this.e;
            if (c1638706Na2 != null) {
                c1638706Na2.LIZIZ();
            }
            this.e = null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZIZ(InterfaceC1558605wj.class);
        }
        this.f.dispose();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
        if (middlewareRoomContext != null && (interfaceC1702406epLJIIL = middlewareRoomContext.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.removeMessageListener(this);
        }
        this.d = null;
        this.e = null;
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void Jg() {
        boolean z;
        Room room;
        ToolbarAudienceRecordBehavior toolbarAudienceRecordBehavior;
        boolean z2;
        boolean z3;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn == null) {
            return;
        }
        boolean zLP0 = interfaceC1540405tn.LP0();
        if (!interfaceC1540405tn.LP0() && !interfaceC1540405tn.isAudiencePortrait()) {
            z = false;
        } else {
            z = true;
        }
        FragmentActivity fragmentActivityIi = interfaceC1540405tn.ii();
        InterfaceC639450Ovs liveStream = interfaceC1540405tn.getLiveStream();
        DataCenter dataCenter = this.dataCenter;
        ToolbarAudienceRecordBehavior toolbarAudienceRecordBehavior2 = null;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        if (zLP0) {
            if (liveStream == null && !C1952607e5.LJFF(room, true)) {
                return;
            }
        } else if (!C1952607e5.LJFF(room, false)) {
            return;
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && DataCenterExtensionsKt.isAnchor(dataCenter2, false)) {
            if (!C1769206pb.LIZLLL(room)) {
                this.d = new C06PP(getContext(), liveStream, room);
                C1673506aA.LIZJ().LIZJ(this.d, ToolbarButton.RECORD);
                if (!z) {
                    C1673506aA.LJFF().LIZJ(this.d, ToolbarButton.RECORD);
                    return;
                }
                return;
            }
            C1673506aA.LIZJ().LIZJ(new C1768506pU(fragmentActivityIi, liveStream), ToolbarButton.RECORD_COMBINE);
            return;
        }
        if (!C1769206pb.LIZ.LJ(room, z)) {
            this.d = new C06PP(getContext(), liveStream, room);
            C1673506aA.LIZJ().LIZJ(this.d, ToolbarButton.RECORD);
            C1673506aA.LIZLLL().LIZJ(this.d, ToolbarButton.RECORD_LANDSCAPE);
            if (z) {
                return;
            }
            C1673506aA.LJFF().LIZJ(this.d, ToolbarButton.RECORD);
            return;
        }
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        ToolbarButton toolbarButton = ToolbarButton.RECORD_COMBINE;
        if (fragmentActivityIi != null) {
            if (liveStream == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            toolbarAudienceRecordBehavior = new ToolbarAudienceRecordBehavior(fragmentActivityIi, z, liveStream, z3);
        } else {
            toolbarAudienceRecordBehavior = null;
        }
        c06rtLIZJ.LIZJ(toolbarAudienceRecordBehavior, toolbarButton);
        C06RT c06rtLIZLLL = C1673506aA.LIZLLL();
        ToolbarButton toolbarButton2 = ToolbarButton.RECORD_COMBINE;
        if (fragmentActivityIi != null) {
            if (liveStream == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            toolbarAudienceRecordBehavior2 = new ToolbarAudienceRecordBehavior(fragmentActivityIi, z, liveStream, z2);
        }
        c06rtLIZLLL.LIZJ(toolbarAudienceRecordBehavior2, toolbarButton2);
        HashMap map = new HashMap();
        if (room != null) {
            map.put("live_type", C0C7G.LIZ(room.getStreamType()));
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_audience_live_record_get", map, Room.class, C274780Aj3.class);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Room room;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1554905w8 interfaceC1554905w8;
        PropertyOwner loadState;
        Disposable disposableLJFF;
        IMessageManager iMessageManager;
        RoomContext roomContext;
        DataCenter dataCenter;
        Room room2;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        this.b = C1572805z1.LIZ(getComponentContext());
        this.c = C1572805z1.LJI(getComponentContext());
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn == null) {
            return;
        }
        LiveMode liveMode = interfaceC1540405tn.getLiveMode();
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            room = DataCenterExtensionsKt.room(dataCenter2);
        } else {
            room = null;
        }
        if (interfaceC1540405tn.LP0() && liveMode == LiveMode.THIRD_PARTY) {
            Jg();
        } else if ((interfaceC1540405tn.isAudienceLandscape() && (room == null || !room.isMediaRoom())) || interfaceC1540405tn.isAudiencePortrait()) {
            Jg();
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (interfaceC1540405tn2 != null && interfaceC1540405tn2.Pr0() && (dataCenter = this.dataCenter) != null && (room2 = DataCenterExtensionsKt.room(dataCenter)) != null) {
            boolean zIsAudiencePortrait = interfaceC1540405tn2.isAudiencePortrait();
            FragmentActivity fragmentActivityIi = interfaceC1540405tn2.ii();
            if (C1952607e5.LJ(room2) && !C1769206pb.LIZ.LJ(room2, zIsAudiencePortrait)) {
                C1673506aA.LIZJ().LIZJ(new C1769106pa(fragmentActivityIi, zIsAudiencePortrait), ToolbarButton.AUDIENCE_RECORD);
                if (!room2.isMediaRoom() && !zIsAudiencePortrait) {
                    C1673506aA.LIZLLL().LIZJ(new C1769106pa(fragmentActivityIi, false), ToolbarButton.AUDIENCE_RECORD);
                }
                HashMap map = new HashMap();
                map.put("live_type", C0C7G.LIZ(room2.getStreamType()));
                C2359291HGy.LIZLLL().sendLog("livesdk_audience_live_record_get", map, Room.class, C274780Aj3.class);
            }
        }
        InterfaceC1540405tn interfaceC1540405tn3 = this.a;
        if (interfaceC1540405tn3 != null) {
            MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
            if ((middlewareRoomContext instanceof RoomContext) && (roomContext = (RoomContext) middlewareRoomContext) != null && !interfaceC1540405tn3.Pr0()) {
                C951570alE c951570alE = roomContext.E9;
                KProperty<?>[] kPropertyArr = RoomContext.S9;
                Object obj = ((Optional) ((InterfaceC1162304Zu) c951570alE.LIZ(roomContext, kPropertyArr[52])).getValue()).LIZ;
                if (obj == null) {
                    obj = null;
                }
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) roomContext.E9.LIZ(roomContext, kPropertyArr[52]);
                    Optional<?> optional = Optional.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(optional, "empty(...)");
                    interfaceC1162304Zu.setValue(optional);
                    switchRecordEnable(bool.booleanValue());
                }
            }
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observe("cmd_update_admin_record", this);
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null && (iMessageManager = (IMessageManager) dataCenter4.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.ADMIN_RECORD_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.ADMIN_RECORD_HANDLE_RESULT_MESSAGE.getIntType(), this);
        }
        if (interfaceC1540405tn.Pr0()) {
            registerRxBus(C15810060v.class, new AConsumerS91S0100000_3(this, 272));
        }
        if (interfaceC1540405tn.LP0()) {
            registerRxBus(LiveEvent.class, new AConsumerS91S0100000_3(this, 273));
        }
        FragmentActivity fragmentActivityIi2 = interfaceC1540405tn.ii();
        if (interfaceC1540405tn.Pr0()) {
            AdminRecordManager.LIZIZ(fragmentActivityIi2, this.dataCenter);
        } else {
            AdminRecordManager.LIZ(fragmentActivityIi2, this.dataCenter);
        }
        if (interfaceC1540405tn.LP0() && (interfaceC1554905w8 = this.b) != null && (loadState = interfaceC1554905w8.getLoadState()) != null && (disposableLJFF = IComponentAbilityKt.LJFF(loadState, new ALambdaS834S0100000_3(this, 231))) != null) {
            RxUtilKt.LIZIZ(disposableLJFF, this.f);
        }
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZ(InterfaceC1558605wj.class, this);
        }
    }

    @Override // X.InterfaceC1558605wj
    public final void switchRecordEnable(boolean z) {
        if (z) {
            Jg();
        } else {
            if (this.d == null) {
                return;
            }
            C1673506aA.LIZJ().LJFF(this.d, ToolbarButton.RECORD);
            this.d = null;
        }
    }

    @Override // X.AnonymousClass0681
    public final void onChange(ILiveRecordService.RecordStatus recording) {
        Intrinsics.checkNotNullParameter(recording, "recording");
        InterfaceC1574805zL interfaceC1574805zLLJFF = C1572805z1.LJFF(getComponentContext());
        if (interfaceC1574805zLLJFF == null) {
            return;
        }
        ILiveRecordService.RecordStatus recordStatus = ILiveRecordService.RecordStatus.READY;
        if (recording == recordStatus) {
            interfaceC1574805zLLJFF.setVisibility(false);
        } else if (recording == ILiveRecordService.RecordStatus.RECORDING) {
            interfaceC1574805zLLJFF.setVisibility(true);
        }
        if (recording != recordStatus && recording != ILiveRecordService.RecordStatus.RECORDING) {
            interfaceC1574805zLLJFF.ga1(true);
            interfaceC1574805zLLJFF.s01();
        } else {
            interfaceC1574805zLLJFF.zB();
            interfaceC1574805zLLJFF.ga1(false);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Pr0() && kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 473861234 && key.equals("cmd_update_admin_record")) {
            Jg();
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        MessageType messageType;
        BaseLiveMessage baseLiveMessage;
        IMessageType messageType2 = null;
        if ((iMessage instanceof BaseLiveMessage) && (baseLiveMessage = (BaseLiveMessage) iMessage) != null) {
            messageType2 = baseLiveMessage.getMessageType();
        }
        if ((messageType2 instanceof MessageType) && (messageType = (MessageType) messageType2) != null) {
            int i = C1559905ww.LIZ[messageType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    AdminRecordManager.LIZLLL((BaseLiveMessage) iMessage);
                    return;
                }
                return;
            }
            AdminRecordManager.LJ((BaseLiveMessage) iMessage, this);
        }
    }

    public final void onEvent(C15810060v c15810060v) {
        InterfaceC1558805wl interfaceC1558805wlOR;
        Room room;
        DataCenter dataCenter;
        Room room2;
        boolean z;
        final boolean z2;
        String idString;
        String str;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && (interfaceC1558805wlOR = interfaceC1540405tn.oR()) != null && interfaceC1558805wlOR.getRootView() != null && (room = c15810060v.LIZ) != null && (dataCenter = this.dataCenter) != null && (room2 = DataCenterExtensionsKt.room(dataCenter)) != null && room.getRoomId() == room2.getRoomId() && !C1713006gX.LIZLLL().LJ().isRecording()) {
            final InterfaceC639450Ovs liveStream = interfaceC1540405tn.getLiveStream();
            if (!interfaceC1540405tn.isAudiencePortrait() && !interfaceC1540405tn.LP0()) {
                z = false;
            } else {
                z = true;
            }
            boolean zLP0 = interfaceC1540405tn.LP0();
            if (liveStream == null) {
                z2 = true;
                IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
                if (iBroadcastService != null) {
                    iBroadcastService.init();
                }
                IPushStreamService iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class);
                if (iPushStreamService != null) {
                    liveStream = iPushStreamService.getRecordLiveStream(getContext());
                } else {
                    return;
                }
            } else {
                z2 = false;
            }
            if (liveStream != null) {
                RxBus.LIZJ().LIZ(new C1644006Pb(liveStream, new C06PW() { // from class: X.06PQ
                    @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                    public final void onStartRecorder() {
                        if (z2) {
                            InterfaceC639450Ovs interfaceC639450Ovs = liveStream;
                            if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs)) {
                                Object[] objArr = {"live record"};
                                if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs, objArr)) {
                                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                                    extraInfo.setHashTokenValue(794875340);
                                    extraInfo.psm = 0;
                                    if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                                        return;
                                    }
                                }
                            }
                            interfaceC639450Ovs.LJJJJL("live record");
                        }
                    }

                    @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                    public final void onRecorderStoped(String file) {
                        Intrinsics.checkNotNullParameter(file, "file");
                        if (z2) {
                            InterfaceC639450Ovs interfaceC639450Ovs = liveStream;
                            if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs)) {
                                Object[] objArr = {"live record"};
                                if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs, objArr)) {
                                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                                    extraInfo.setHashTokenValue(123341555);
                                    extraInfo.psm = 0;
                                    if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                                        return;
                                    }
                                }
                            }
                            interfaceC639450Ovs.LJJJJLI("live record");
                        }
                    }

                    @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                    public final void onRecorderError(int i, Exception e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        if (z2) {
                            InterfaceC639450Ovs interfaceC639450Ovs = liveStream;
                            if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs)) {
                                Object[] objArr = {"live record"};
                                if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs, objArr)) {
                                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                                    extraInfo.setHashTokenValue(-465445863);
                                    extraInfo.psm = 0;
                                    if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                                        return;
                                    }
                                }
                            }
                            interfaceC639450Ovs.LJJJJLI("live record");
                        }
                    }
                }, false, 0L, zLP0, c15810060v.LIZIZ));
                HashMap map = new HashMap();
                IUser iUserAuthor = room2.author();
                if (iUserAuthor == null || (idString = iUserAuthor.getIdString()) == null) {
                    idString = "";
                }
                map.put("anchor_id", idString);
                map.put("room_id", String.valueOf(room2.getId()));
                AdminRecordManager.LJIIIZ(map);
                if (z) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                map.put("room_orientation", str);
                map.put("enter_way", "long_press");
                C2359291HGy.LIZLLL().sendLog("livesdk_pm_live_record_screen_click", map, new C274780Aj3(), Room.class);
            }
        }
    }

    public final void onEvent(LiveEvent liveEvent) {
        IRoom value;
        View rootView;
        final InterfaceC639450Ovs recordLiveStream;
        final boolean z;
        String idString;
        Object objValueOf;
        InterfaceC1591810rPs interfaceC1591810rPsLJI;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        InterfaceC1591810rPs interfaceC1591810rPsLJI2;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value3;
        IBaseUser iBaseUserAuthorFlex;
        InterfaceC1591810rPs interfaceC1591810rPsLJI3;
        InterfaceC1162204Zt<IRoom> room3;
        if (liveEvent != null && liveEvent.getAction() == 26) {
            C1627510sLS roomContext = getRoomContext();
            C1644006Pb c1644006Pb = null;
            if (roomContext != null && (interfaceC1591810rPsLJI3 = C1689206ch.LJI(roomContext)) != null && (room3 = interfaceC1591810rPsLJI3.getRoom()) != null) {
                value = room3.getValue();
            } else {
                value = null;
            }
            if (C1952607e5.LJFF(value, true) && C061H.LIZ.getValue().booleanValue()) {
                C0WAJ c0waj = C1566205xx.LIZ;
                IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) c0waj.LIZIZ(IBroadcastService.class);
                if ((iMiddlewareBroadcastService != null && iMiddlewareBroadcastService.isPlayingGame()) || C1713006gX.LIZLLL().LJ().isRecording()) {
                    return;
                }
                InterfaceC1558805wl interfaceC1558805wlLJI = C1572805z1.LJI(getComponentContext());
                if (interfaceC1558805wlLJI != null) {
                    rootView = interfaceC1558805wlLJI.getRootView();
                } else {
                    rootView = null;
                }
                InterfaceC1540405tn interfaceC1540405tn = this.a;
                if (interfaceC1540405tn != null) {
                    recordLiveStream = interfaceC1540405tn.getLiveStream();
                } else {
                    recordLiveStream = null;
                }
                if (rootView == null) {
                    return;
                }
                C062A.LIZJ("broadcast_has_used_long_press");
                IBroadcastService iBroadcastService = (IBroadcastService) c0waj.LIZIZ(IBroadcastService.class);
                if (iBroadcastService != null) {
                    iBroadcastService.init();
                }
                if (recordLiveStream == null) {
                    z = true;
                    if (NewBroadcastSharedConfig.LIZ()) {
                        ScopeManager scopeManager = ScopeManager.LIZ;
                        BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
                        scopeManager.getClass();
                        InterfaceC1409230mfO interfaceC1409230mfO = (InterfaceC1409230mfO) ScopeManager.LJFF(companion, InterfaceC1409230mfO.class);
                        if (interfaceC1409230mfO != null) {
                            interfaceC1409230mfO.init();
                        }
                    } else {
                        ((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).init();
                    }
                    IPushStreamService iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class);
                    if (iPushStreamService != null) {
                        recordLiveStream = iPushStreamService.getRecordLiveStream(getContext());
                    } else {
                        recordLiveStream = null;
                    }
                } else {
                    z = false;
                }
                RxBus rxBusLIZJ = RxBus.LIZJ();
                if (recordLiveStream != null) {
                    c1644006Pb = new C1644006Pb(recordLiveStream, new C06PW() { // from class: X.06PR
                        @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                        public final void onStartRecorder() {
                            InterfaceC639450Ovs interfaceC639450Ovs = recordLiveStream;
                            if (interfaceC639450Ovs != null && z) {
                                if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs)) {
                                    Object[] objArr = {"live record"};
                                    if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs, objArr)) {
                                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                                        extraInfo.setHashTokenValue(-1690695526);
                                        extraInfo.psm = 0;
                                        if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                                            return;
                                        }
                                    }
                                }
                                interfaceC639450Ovs.LJJJJL("live record");
                            }
                        }

                        @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                        public final void onRecorderStoped(String file) {
                            Intrinsics.checkNotNullParameter(file, "file");
                            InterfaceC639450Ovs interfaceC639450Ovs = recordLiveStream;
                            if (interfaceC639450Ovs != null && z) {
                                if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs)) {
                                    Object[] objArr = {"live record"};
                                    if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs, objArr)) {
                                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                                        extraInfo.setHashTokenValue(1932737985);
                                        extraInfo.psm = 0;
                                        if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                                            return;
                                        }
                                    }
                                }
                                interfaceC639450Ovs.LJJJJLI("live record");
                            }
                        }

                        @Override // X.C06PW, com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                        public final void onRecorderError(int i, Exception e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            InterfaceC639450Ovs interfaceC639450Ovs = recordLiveStream;
                            if (interfaceC639450Ovs != null && z) {
                                if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs)) {
                                    Object[] objArr = {"live record"};
                                    if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs, objArr)) {
                                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                                        extraInfo.setHashTokenValue(1343950567);
                                        extraInfo.psm = 0;
                                        if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                                            return;
                                        }
                                    }
                                }
                                interfaceC639450Ovs.LJJJJLI("live record");
                            }
                        }
                    }, "long_press");
                }
                rxBusLIZJ.LIZ(c1644006Pb);
                InterfaceC1540405tn interfaceC1540405tn2 = this.a;
                HashMap map = new HashMap();
                C1627510sLS roomContext2 = getRoomContext();
                String str = "";
                if (roomContext2 == null || (interfaceC1591810rPsLJI2 = C1689206ch.LJI(roomContext2)) == null || (room2 = interfaceC1591810rPsLJI2.getRoom()) == null || (value3 = room2.getValue()) == null || (iBaseUserAuthorFlex = value3.authorFlex()) == null || (idString = iBaseUserAuthorFlex.getIdString()) == null) {
                    idString = "";
                }
                map.put("anchor_id", idString);
                C1627510sLS roomContext3 = getRoomContext();
                if (roomContext3 == null || (interfaceC1591810rPsLJI = C1689206ch.LJI(roomContext3)) == null || (room = interfaceC1591810rPsLJI.getRoom()) == null || (value2 = room.getValue()) == null) {
                    objValueOf = "";
                } else {
                    objValueOf = Long.valueOf(value2.getId());
                }
                map.put("room_id", objValueOf.toString());
                String str2 = ProfileManager.VERSION;
                map.put("is_anchor", ProfileManager.VERSION);
                String str3 = liveEvent.LJI;
                if (str3 != null) {
                    str = str3;
                }
                map.put("event_from", str);
                if (interfaceC1540405tn2 != null && (interfaceC1540405tn2.LP0() || interfaceC1540405tn2.isAudiencePortrait())) {
                    str2 = "0";
                }
                map.put("room_orientation", str2);
                map.put("enter_way", "long_press");
                C2359291HGy.LIZLLL().sendLog("livesdk_pm_live_record_screen_click", map, new C274780Aj3(), Room.class);
            }
        }
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }
}
