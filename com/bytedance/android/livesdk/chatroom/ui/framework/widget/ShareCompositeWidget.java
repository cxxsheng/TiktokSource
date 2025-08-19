package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.C06RT;
import X.C1427140n8H;
import X.C1483850obk;
import X.C1486070ofK;
import X.C14NT;
import X.C1528605rt;
import X.C1533005sb;
import X.C1538905tY;
import X.C1545505uc;
import X.C1572805z1;
import X.C1585380rFV;
import X.C1627510sLS;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1673506aA;
import X.C1673806aD;
import X.C1713006gX;
import X.C1808306vu;
import X.C1819606xj;
import X.C1823206yJ;
import X.C1861807Av;
import X.C1873907Fm;
import X.C1888307La;
import X.C1888507Lc;
import X.C1HO5;
import X.C20675715oe;
import X.C2359291HGy;
import X.C2572909vw;
import X.C669060Q6b;
import X.C918490Zts;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1485280oe3;
import X.InterfaceC1540405tn;
import X.InterfaceC1554905w8;
import X.InterfaceC1702406ep;
import X.InterfaceC1820906xw;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.model.ShareReportResult;
import com.bytedance.android.livesdk.chatroom.ui.behavior.ToolbarLandscapeShareBehavior;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.ShareCompositeWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.config.TEMP_FIX_SHARE_CALLBACK;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.message.model.ToolBarControlMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdk.utils.GenerateApiMap;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ShareCompositeWidget extends MiddlewareRoomWidget implements Observer<KVData>, OnMessageListener {
    public InterfaceC1540405tn a;
    public ToolbarLandscapeShareBehavior b;
    public C1819606xj c;
    public long d;
    public boolean f;
    public boolean e = true;
    public final CompositeDisposable g = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final String Jg() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return "";
        }
        Object obj = dataCenter.get("data_member_count_str", "");
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (String) obj;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        super.onDestroy();
        RxBus.LIZJ().LIZ(new C1528605rt(true));
        C1633706Lc.LIZLLL(this);
        this.g.dispose();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
        if (middlewareRoomContext != null && (interfaceC1702406epLJIIL = middlewareRoomContext.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.removeMessageListener(this);
        }
        this.b = null;
        this.c = null;
        this.a = null;
    }

    public final void Ig() {
        Room room;
        Room room2;
        Room room3;
        if (!C669060Q6b.LIZ.getValue().booleanValue() || this.f) {
            return;
        }
        ALogger.d("NewToolbarLog", "compactLoadShareEnterRoom");
        if (NewCommonSlotOpt.LIZIZ()) {
            return;
        }
        DataCenter dataCenter = this.dataCenter;
        Room room4 = null;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        if (Lg(room)) {
            if (!LiveFlavorUtils.isDouyin || this.e) {
                DataCenter dataCenter2 = this.dataCenter;
                if (dataCenter2 != null) {
                    room2 = DataCenterExtensionsKt.room(dataCenter2);
                } else {
                    room2 = null;
                }
                if (C1808306vu.LJI(room2)) {
                    ALogger.d("NewToolbarLog", "enter load share in toolbar");
                    C1673506aA.LJFF().LIZJ(this.c, ToolbarButton.SHARE);
                    return;
                }
                DataCenter dataCenter3 = this.dataCenter;
                if (dataCenter3 != null) {
                    room4 = DataCenterExtensionsKt.room(dataCenter3);
                }
                if (C1808306vu.LJ(room4)) {
                    ALogger.d("NewToolbarLog", "enter load share in more");
                    C1673506aA.LIZJ().LIZJ(this.c, ToolbarButton.SHARE);
                    return;
                }
                DataCenter dataCenter4 = this.dataCenter;
                if (dataCenter4 != null && (room3 = DataCenterExtensionsKt.room(dataCenter4)) != null && room3.toolbarData != null) {
                    return;
                }
                ALogger.d("NewToolbarLog", "enter room with null toolbar data");
            }
        }
    }

    public final void th() {
        final Room room;
        RoomContext roomContext;
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
        if (interfaceC1540405tnLIZIZ == null) {
            return;
        }
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        FragmentActivity fragmentActivityIi = interfaceC1540405tnLIZIZ.ii();
        C1627510sLS c1627510sLS = this.dataContext;
        if (c1627510sLS instanceof RoomContext) {
            roomContext = (RoomContext) c1627510sLS;
        } else {
            roomContext = null;
        }
        C1819606xj c1819606xj = new C1819606xj(getContext(), fragmentActivityIi, interfaceC1485280oe3LJIIIIZZ, roomContext, this.dataCenter);
        this.c = c1819606xj;
        c1819606xj.q = new InterfaceC1820906xw() { // from class: X.05tR
            @Override // X.InterfaceC1820906xw
            public final boolean LIZ() {
                InterfaceC1572905z2 interfaceC1572905z2LIZ;
                InterfaceC1538405tT interfaceC1538405tT;
                LayerContext componentContext = this.LIZ.getComponentContext();
                if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null && (interfaceC1538405tT = (InterfaceC1538405tT) interfaceC1572905z2LIZ.getAbility(InterfaceC1538405tT.class)) != null) {
                    return interfaceC1538405tT.pc0();
                }
                return false;
            }

            @Override // X.InterfaceC1820906xw
            public final String getSchema() {
                InterfaceC1572905z2 interfaceC1572905z2LIZ;
                InterfaceC1538405tT interfaceC1538405tT;
                String schema;
                LayerContext componentContext = this.LIZ.getComponentContext();
                if (componentContext == null || (interfaceC1572905z2LIZ = componentContext.LIZ()) == null || (interfaceC1538405tT = (InterfaceC1538405tT) interfaceC1572905z2LIZ.getAbility(InterfaceC1538405tT.class)) == null || (schema = interfaceC1538405tT.getSchema()) == null) {
                    return "";
                }
                return schema;
            }
        };
        SettingKey<Boolean> settingKey = C669060Q6b.LIZ;
        if (settingKey.getValue().booleanValue()) {
            if (NewCommonSlotOpt.LIZIZ()) {
                Lazy lazy = ToolbarComponentCheckManager.LIZ;
                ToolbarComponentCheckManager.LJ(this.dataCenter, C1861807Av.LJ, new ToolbarComponentCheckInterface() { // from class: X.05uv
                    @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
                    public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
                        Intrinsics.checkNotNullParameter(model, "model");
                        Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                        Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                        if (LiveFlavorUtils.isDouyin && !this.LIZ.e) {
                            if (!ShareCompositeWidget.Lg(room)) {
                                stopLoadCallback.invoke("share room auth disable");
                                return true;
                            }
                            stopLoadCallback.invoke("share in landscape");
                            return true;
                        }
                        model.setExtraDataAfterCheck(this.LIZ.c);
                        loadButton.invoke();
                        return true;
                    }
                });
            } else {
                Ig();
            }
        }
        if (Lg(room)) {
            if (!LiveFlavorUtils.isDouyin || this.e) {
                if (!settingKey.getValue().booleanValue() || this.f) {
                    C1673506aA.LIZ().LIZJ(this.c, ToolbarButton.SHARE);
                }
                DataCenter dataCenter2 = this.dataCenter;
                Boolean bool = Boolean.FALSE;
                if (((Boolean) dataCenter2.get("data_pending_show_share_dialog", (String) bool)).booleanValue()) {
                    C1819606xj c1819606xj2 = this.c;
                    if (c1819606xj2 != null) {
                        c1819606xj2.onClick(null);
                    }
                    this.dataCenter.lambda$put$1("data_pending_show_share_dialog", bool);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        boolean zIsPortrait;
        IMessageManager iMessageManager;
        RoomContext roomContext;
        Room room;
        PropertyOwner propertyOwnerRz;
        Disposable disposableSubscribe;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
        this.a = interfaceC1540405tnLIZIZ;
        boolean z = true;
        if (interfaceC1540405tnLIZIZ != null) {
            zIsPortrait = interfaceC1540405tnLIZIZ.isPortrait();
        } else {
            zIsPortrait = true;
        }
        this.e = zIsPortrait;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn == null || !interfaceC1540405tn.LP0()) {
            z = false;
        }
        this.f = z;
        th();
        InterfaceC1554905w8 interfaceC1554905w8LIZ = C1572805z1.LIZ(getComponentContext());
        if (interfaceC1554905w8LIZ != null && (propertyOwnerRz = interfaceC1554905w8LIZ.rz()) != null && (disposableSubscribe = propertyOwnerRz.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 508), 277))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.g);
        }
        runWithRoomEntered(new ALambdaS887S0100000_3(this, 509));
        InterfaceC1540405tn interfaceC1540405tnLIZIZ2 = C1572805z1.LIZIZ(getComponentContext());
        if (interfaceC1540405tnLIZIZ2 != null && interfaceC1540405tnLIZIZ2.isAudienceLandscape()) {
            C06RT c06rtLIZLLL = C1673506aA.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(c06rtLIZLLL, "landscapeTop(...)");
            FragmentActivity fragmentActivityIi = interfaceC1540405tnLIZIZ2.ii();
            InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
            boolean z2 = ((UserCenter) interfaceC1485280oe3LJIIIIZZ).LIZ instanceof User;
            C1627510sLS c1627510sLS = this.dataContext;
            if (c1627510sLS instanceof RoomContext) {
                roomContext = (RoomContext) c1627510sLS;
            } else {
                roomContext = null;
            }
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                room = DataCenterExtensionsKt.room(dataCenter);
            } else {
                room = null;
            }
            Context context = getContext();
            Intrinsics.checkNotNull(interfaceC1485280oe3LJIIIIZZ);
            Jg();
            this.b = new ToolbarLandscapeShareBehavior(context, room, fragmentActivityIi, interfaceC1485280oe3LJIIIIZZ, this.dataCenter, roomContext);
            if (Lg(room)) {
                c06rtLIZLLL.LIZJ(this.b, ToolbarButton.SHARE);
            }
        }
        registerRxBus(C1545505uc.class, new AConsumerS91S0100000_3(this, 275));
        registerRxBus(C1533005sb.class, new AConsumerS91S0100000_3(this, 276));
        this.dataCenter.observe("cmd_media_room_hide_share", this);
        if (NewCommonSlotOpt.LIZ() && C669060Q6b.LIZ.getValue().booleanValue() && (iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.TOOLBAR_CONTROL_MESSAGE.getIntType(), this);
        }
    }

    public final void onEvent(C1533005sb c1533005sb) {
        if (c1533005sb != null && c1533005sb.LIZ != null) {
            Kg(c1533005sb.LIZ);
        }
    }

    public static boolean Lg(Room room) {
        boolean z;
        RoomAuthStatus roomAuthStatus;
        if (room != null && (roomAuthStatus = room.mRoomAuthStatus) != null && roomAuthStatus.isDisableShare()) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public final void Kg(ShareReportResult shareReportResult) {
        Room room;
        IMessageManager iMessageManager;
        DataCenter dataCenter = this.dataCenter;
        User user = null;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        IUser iUser = ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LIZ;
        if (iUser instanceof User) {
            user = (User) iUser;
        }
        if (shareReportResult != null && shareReportResult.getDeltaIntimacy() > 0 && room != null && (iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager")) != null) {
            iMessageManager.insertMessage(C2572909vw.LJ(room.getId(), shareReportResult.getDisplayText(), user), true);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Boolean bool;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        int i = 1;
        if (interfaceC1540405tn != null && interfaceC1540405tn.isAudiencePortrait() && kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 1555668198 && key.equals("cmd_media_room_hide_share") && (bool = (Boolean) kVData.getData()) != null) {
            bool.booleanValue();
            boolean zBooleanValue = bool.booleanValue();
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            RoomAuthStatus roomAuthStatus = DataCenterExtensionsKt.room(dataCenter).getRoomAuthStatus();
            if (zBooleanValue) {
                i = 2;
            }
            roomAuthStatus.showShare = i;
            if (!this.f && this.c != null && !C669060Q6b.LIZ.getValue().booleanValue()) {
                if (zBooleanValue) {
                    C1673806aD c1673806aDLIZ = C1673506aA.LIZ();
                    ToolbarButton toolbarButton = ToolbarButton.SHARE;
                    c1673806aDLIZ.LJ(toolbarButton.extended());
                    C1673506aA.LIZ().LJFF(this.c, toolbarButton);
                } else {
                    C1673806aD c1673806aDLIZ2 = C1673506aA.LIZ();
                    ToolbarButton toolbarButton2 = ToolbarButton.SHARE;
                    c1673806aDLIZ2.LIZJ(this.c, toolbarButton2);
                    C1673506aA.LIZ().LIZ(toolbarButton2.extended());
                }
            }
            boolean zBooleanValue2 = bool.booleanValue();
            if (this.b != null) {
                if (zBooleanValue2) {
                    C1673506aA.LIZLLL().LJ(ToolbarButton.SHARE.extended());
                    C1673506aA.LIZLLL().LJFF(this.b, ToolbarButton.SHARE);
                } else {
                    C06RT c06rtLIZLLL = C1673506aA.LIZLLL();
                    ToolbarButton toolbarButton3 = ToolbarButton.SHARE;
                    c06rtLIZLLL.LIZJ(this.b, toolbarButton3);
                    C1673506aA.LIZLLL().LIZ(toolbarButton3.extended());
                }
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof ToolBarControlMessage) {
            ToolBarControlMessage toolBarControlMessage = (ToolBarControlMessage) iMessage;
            ALogger.d("NewToolbarLog", "compactLoad");
            if (toolBarControlMessage.componentType == 20) {
                ALogger.d("NewToolbarLog", "compactLoadShare");
                int i = toolBarControlMessage.eventType;
                if (i != 1 && i != 3) {
                    if (i != 2 && i != 4) {
                        if (i == 5 && this.c != null) {
                            C1888507Lc c1888507LcLIZ = C1888307La.LIZ(toolBarControlMessage);
                            C1819606xj c1819606xj = this.c;
                            Intrinsics.checkNotNull(c1819606xj);
                            c1819606xj.KC(c1888507LcLIZ);
                            return;
                        }
                        return;
                    }
                    ALogger.d("NewToolbarLog", "remove share by msg");
                    DataCenter dataCenter = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                    C1808306vu.LJFF(DataCenterExtensionsKt.room(dataCenter));
                    C1673806aD c1673806aDLIZ = C1673506aA.LIZ();
                    ToolbarButton toolbarButton = ToolbarButton.SHARE;
                    c1673806aDLIZ.LJ(toolbarButton.extended());
                    C1673506aA.LIZ().LJFF(this.c, toolbarButton);
                    return;
                }
                if (toolBarControlMessage.opType == 0) {
                    ALogger.d("NewToolbarLog", "load share to toolbar by msg");
                    DataCenter dataCenter2 = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                    C1808306vu.LIZIZ(DataCenterExtensionsKt.room(dataCenter2), toolBarControlMessage, true);
                    C1673506aA.LJFF().LIZJ(this.c, ToolbarButton.SHARE);
                    return;
                }
                ALogger.d("NewToolbarLog", "load share to more by msg");
                DataCenter dataCenter3 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
                C1808306vu.LIZIZ(DataCenterExtensionsKt.room(dataCenter3), toolBarControlMessage, false);
                C1673506aA.LIZJ().LIZJ(this.c, ToolbarButton.SHARE);
            }
        }
    }

    public final void onEvent(C1545505uc c1545505uc) {
        Integer numValueOf;
        Room room;
        FragmentActivity fragmentActivityIi;
        Map<String, String> mapLJFF;
        Single<C1427140n8H> singleObserveOn;
        FragmentActivity fragmentActivityIi2 = null;
        if (c1545505uc != null) {
            numValueOf = Integer.valueOf(c1545505uc.LIZ);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 3) {
                final Room room2 = c1545505uc.LIZIZ;
                C1585380rFV c1585380rFV = c1545505uc.LJFF;
                if (room2 != null && c1585380rFV != null) {
                    C20675715oe c20675715oeBuildUponRoom = ShareParams.buildUponRoom(room2);
                    String strJg = Jg();
                    if (!TextUtils.isEmpty(strJg)) {
                        c20675715oeBuildUponRoom.LJJIJIIJIL = strJg;
                    }
                    long jLJFF = C918490Zts.LJFF(c1585380rFV.LJII);
                    c20675715oeBuildUponRoom.LJ = jLJFF;
                    c20675715oeBuildUponRoom.LJFF = String.valueOf(jLJFF);
                    C1538905tY.LIZ(c20675715oeBuildUponRoom);
                    if (c20675715oeBuildUponRoom.LJIJJLI == null && C2359291HGy.LIZLLL().getFilter(Room.class) != null && C2359291HGy.LIZLLL().getFilter(Room.class).getMap() != null && C2359291HGy.LIZLLL().getFilter(Room.class).getMap().get("request_id") != null && C2359291HGy.LIZLLL().getFilter(Room.class).getMap().get("request_id") != null) {
                        c20675715oeBuildUponRoom.LJIJJLI = C2359291HGy.LIZLLL().getFilter(Room.class).getMap().get("request_id");
                    }
                    if (!TextUtils.isEmpty(c1585380rFV.LJIIJ) && !TextUtils.isEmpty(c1585380rFV.LJIIIZ)) {
                        c20675715oeBuildUponRoom.LJIILJJIL = c1585380rFV.LJIIIZ;
                        c20675715oeBuildUponRoom.LIZIZ().putString("shop_guide_id", c1585380rFV.LJIIJ);
                    }
                    C1823206yJ.LIZIZ(c20675715oeBuildUponRoom, "press", room2);
                    C1873907Fm c1873907Fm = new C1873907Fm(null);
                    final boolean z = c1585380rFV.LJIIL;
                    C14NT c14nt = new C1483850obk() { // from class: X.05tQ
                        @Override // X.C1483850obk, X.C14NT
                        public final void onSuccess(String str, String str2) {
                            if (z) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                ShareCompositeWidget shareCompositeWidget = this;
                                if (jCurrentTimeMillis - shareCompositeWidget.d >= 2000) {
                                    shareCompositeWidget.d = System.currentTimeMillis();
                                    this.uh(room2.getId(), "chat_merge", 1, room2.getLabels());
                                }
                            }
                        }
                    };
                    if (TEMP_FIX_SHARE_CALLBACK.INSTANCE.getValue().booleanValue()) {
                        c14nt = new C14NT() { // from class: X.05tP
                            @Override // X.C14NT
                            public final void LIZ(Throwable th) {
                            }

                            @Override // X.C14NT
                            public final boolean LIZJ(ShareParams shareParams) {
                                return false;
                            }

                            @Override // X.C14NT
                            public final void onSuccess(String str, String str2) {
                                if (z) {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    ShareCompositeWidget shareCompositeWidget = this;
                                    if (jCurrentTimeMillis - shareCompositeWidget.d >= 2000) {
                                        shareCompositeWidget.d = System.currentTimeMillis();
                                        this.uh(room2.getId(), "chat_merge", 1, room2.getLabels());
                                    }
                                }
                            }
                        };
                    }
                    InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
                    if (interfaceC1540405tnLIZIZ != null) {
                        fragmentActivityIi2 = interfaceC1540405tnLIZIZ.ii();
                    }
                    ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
                    if (iLiveShareService != null) {
                        c1873907Fm.LIZLLL = c20675715oeBuildUponRoom.LIZ();
                        c1873907Fm.LIZIZ = fragmentActivityIi2;
                        c1873907Fm.LIZJ = c1585380rFV;
                        Single<C1427140n8H> singleShare = iLiveShareService.share(c1873907Fm.LIZ(), "ShareCompositeWidget", LiveShareType.SHARE_IM, c14nt);
                        if (singleShare != null && (singleObserveOn = singleShare.observeOn(AndroidSchedulers.mainThread())) != null) {
                            singleObserveOn.subscribe(new LiveEmptyObserver<Object>() { // from class: X.05tS
                                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
                                public final void onSubscribe(Disposable d) {
                                    Intrinsics.checkNotNullParameter(d, "d");
                                    this.a.g.add(d);
                                }
                            });
                        }
                    }
                    ToastUtil.centerToast(R.string.__res_0x7f11af0e);
                    if (DouPlusUtil.LIZJ(this.dataCenter) || DouPlusUtil.LIZLLL(this.dataCenter)) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            IUser iUserAuthor = room2.author();
                            Intrinsics.checkNotNull(iUserAuthor);
                            jSONObject.put("anchor_id", iUserAuthor.getIdString());
                            jSONObject.put("room_id", String.valueOf(room2.getId()));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.ShareCompositeWidget", "sh", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        LiveRoomEventParamUtils.handleLiveAdExtraData(jSONObject);
                        if (DouPlusUtil.LIZJ(this.dataCenter)) {
                            mapLJFF = DouPlusUtil.LJ(this.dataCenter);
                        } else {
                            mapLJFF = DouPlusUtil.LJFF(this.dataCenter);
                        }
                        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
                        if (iLiveDouPlusService != null) {
                            Mob.Extra extraObtain = Mob.Extra.obtain();
                            extraObtain.putAdExtra(jSONObject);
                            extraObtain.putAll(mapLJFF);
                            iLiveDouPlusService.logEvent(true, "live_ad", "live_share", extraObtain.map());
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == 4 && (room = c1545505uc.LIZIZ) != null) {
                C20675715oe c20675715oeBuildUponRoom2 = ShareParams.buildUponRoom(room);
                String strJg2 = Jg();
                if (!TextUtils.isEmpty(strJg2)) {
                    c20675715oeBuildUponRoom2.LJJIJIIJIL = strJg2;
                }
                if (c20675715oeBuildUponRoom2.LJIJJLI == null && C2359291HGy.LIZLLL().getFilter(Room.class) != null && C2359291HGy.LIZLLL().getFilter(Room.class).getMap() != null && C2359291HGy.LIZLLL().getFilter(Room.class).getMap().get("request_id") != null && C2359291HGy.LIZLLL().getFilter(Room.class).getMap().get("request_id") != null) {
                    c20675715oeBuildUponRoom2.LJIJJLI = C2359291HGy.LIZLLL().getFilter(Room.class).getMap().get("request_id");
                }
                c20675715oeBuildUponRoom2.LIZ = "chat_merge";
                c20675715oeBuildUponRoom2.LJLJJLL = "long_press_more";
                C1823206yJ.LIZIZ(c20675715oeBuildUponRoom2, "click", room);
                C1873907Fm c1873907Fm2 = new C1873907Fm(null);
                InterfaceC1540405tn interfaceC1540405tnLIZIZ2 = C1572805z1.LIZIZ(getComponentContext());
                if (interfaceC1540405tnLIZIZ2 != null) {
                    fragmentActivityIi = interfaceC1540405tnLIZIZ2.ii();
                } else {
                    fragmentActivityIi = null;
                }
                ILiveShareService iLiveShareService2 = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
                if (iLiveShareService2 != null) {
                    c1873907Fm2.LIZLLL = c20675715oeBuildUponRoom2.LIZ();
                    c1873907Fm2.LIZIZ = fragmentActivityIi;
                    iLiveShareService2.share(c1873907Fm2.LIZ(), "ShareCompositeWidget", LiveShareType.SHARE_THIRD, null);
                }
            }
        }
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    public final void uh(long j, String str, int i, String str2) {
        GenerateApiMap generateApiMap = new GenerateApiMap();
        generateApiMap.putIfNotNull("target_id", String.valueOf(C1HO5.LIZ("chat_merge")));
        generateApiMap.putIfNotNull("share_type", String.valueOf(1));
        generateApiMap.putIfNotNull("common_label_list", String.valueOf(str2));
        HashMap<String, String> map = generateApiMap.getMap();
        C1713006gX.LIZLLL().getClass();
        Observable<C941030aUE<ShareReportResult>> observableSendShare = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).sendShare(j, map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.g.add(observableSendShare.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), 277), RxUtil.LIZIZ));
    }
}
