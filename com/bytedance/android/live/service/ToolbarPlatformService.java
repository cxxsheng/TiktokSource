package com.bytedance.android.live.service;

import X.C04YG;
import X.C078V;
import X.C1622030sCc;
import X.C1623220sEX;
import X.C1673506aA;
import X.C18537077s;
import X.C18568078x;
import X.C1861807Av;
import X.C1861907Aw;
import X.C1931207ad;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1623130sEO;
import X.InterfaceC1702306eo;
import Y.AConsumerS119S0100000_32;
import android.view.View;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utils.BottomToolbarLogUtil;
import com.bytedance.android.livesdk.arch.data.TbDataFromType;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_ANCHOR_TOOLBAR_BACKUP_REQ;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarPlatformService;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS110S0400000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ToolbarPlatformService implements IToolbarPlatformService {
    @Override // com.bytedance.android.livesdk.toolbarservice.api.IToolbarPlatformService
    public InterfaceC1623130sEO getBottomToolbarLogImpl() {
        return BottomToolbarLogUtil.LIZ;
    }

    private final void checkPreloadView() {
        Map<ExtendedToolbarButton, View> map;
        Set<ExtendedToolbarButton> setKeySet;
        Map<ExtendedToolbarButton, View> map2;
        View view;
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(ToolbarButton.COMMERCE.extended(), ToolbarButton.GAME_PROMOTE_AUDIENCE.extended());
        C078V c078vLJFF = C1673506aA.LJFF();
        if ((c078vLJFF instanceof C078V) && c078vLJFF != null && (map = c078vLJFF.LIZJ) != null && (setKeySet = ((HashMap) map).keySet()) != null) {
            for (ExtendedToolbarButton extendedToolbarButton : setKeySet) {
                if (arrayListArrayListOf.contains(extendedToolbarButton) && c078vLJFF.LJIIL(extendedToolbarButton) == null && (map2 = c078vLJFF.LIZJ) != null && (view = (View) ((HashMap) map2).get(extendedToolbarButton)) != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.toolbarservice.api.IToolbarPlatformService
    public void onInitToolbarData(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (C1622030sCc.LIZ()) {
            checkPreloadView();
        }
    }

    @Override // com.bytedance.android.livesdk.toolbarservice.api.IToolbarPlatformService
    public void registerPlaceHold(DataCenter dataCenter, C1623220sEX checkManager) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(checkManager, "checkManager");
        if (!DataCenterExtensionsKt.isAnchor(dataCenter, false)) {
            checkManager.LJII(NewToolbarButtonConstants.CommerceCart.INSTANCE);
            checkManager.LJII(C18568078x.LJ);
            checkManager.LJII(C1931207ad.LJ);
            checkManager.LJII(C1861807Av.LJ);
            checkManager.LJII(C1861907Aw.LJ);
            checkManager.LJII(NewToolbarButtonConstants.LifeGroupon.LJ);
        }
        checkManager.LJII(C18537077s.LJ);
        checkManager.LJII(NewToolbarButtonConstants.GamePromote.LJ);
        checkManager.LJII(NewToolbarButtonConstants.MiniApp.LJ);
    }

    public final void updateCommerceData(IRoom iRoom, DataCenter dataCenter) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        IRoomCart roomCart = iRoom.getRoomCart();
        if (roomCart != null) {
            if (!(roomCart instanceof RoomCart)) {
                roomCart = null;
            }
            RoomCart roomCart2 = (RoomCart) roomCart;
            if (roomCart2 != null && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2)) != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value2 = room2.getValue()) != null) {
                value2.roomCart = roomCart2;
            }
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null) {
            value.hasCommerceGoods = iRoom.getHasCommerceGoods();
        }
    }

    public final void updateToolbarDataInRoom(IRoom iRoom, DataCenter dataCenter, ILiveToolbarData iLiveToolbarData) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (iLiveToolbarData != null) {
            if (!(iLiveToolbarData instanceof LiveToolbarData)) {
                iLiveToolbarData = null;
            }
            LiveToolbarData liveToolbarData = (LiveToolbarData) iLiveToolbarData;
            if (liveToolbarData != null) {
                if (iRoom != null) {
                    if (!(iRoom instanceof Room)) {
                        iRoom = null;
                    }
                    Room room2 = (Room) iRoom;
                    if (room2 != null) {
                        room2.toolbarData = liveToolbarData;
                    }
                }
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                    value.toolbarData = liveToolbarData;
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.toolbarservice.api.IToolbarPlatformService
    public void doubleCheckToolbarData(IRoom room, DataCenter dataCenter, Function2<? super String, ? super ILiveToolbarData, Unit> onSuccess) {
        boolean z;
        String str;
        RoomRetrofitApi roomRetrofitApi;
        Observable<C941030aUE<Room>> roomInfoByScene;
        Observable<C941030aUE<Room>> observableObserveOn;
        Observable<C941030aUE<Room>> observableSubscribeOn;
        Disposable disposableSubscribe;
        RoomContext roomContextLIZLLL;
        InterfaceC1702306eo<CompositeDisposable> interfaceC1702306eoOl1;
        CompositeDisposable value;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Boolean bool = (Boolean) dataCenter.get("data_current_is_preview", (String) Boolean.FALSE);
        boolean z2 = true;
        boolean z3 = false;
        if (room.getRoomCart() != null) {
            z = true;
        } else {
            z = false;
        }
        boolean hasCommerceGoods = room.getHasCommerceGoods();
        boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(dataCenter, false);
        if (z || !hasCommerceGoods) {
            z2 = false;
        }
        if (LIVE_ENABLE_ANCHOR_TOOLBAR_BACKUP_REQ.INSTANCE.getValue().booleanValue() && zIsAnchor) {
            z2 = false;
        }
        if (!bool.booleanValue() || new SettingKey<Boolean>() { // from class: X.081B
            {
                Boolean bool2 = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            z3 = z2;
        }
        if (bool.booleanValue() && new SettingKey<Boolean>() { // from class: X.081B
            {
                Boolean bool2 = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            str = "aweme_feed_preview_toolbar";
        } else {
            str = "check_toolbar";
        }
        if (z3) {
            LiveClient liveClient = LiveClient.get();
            if (liveClient != null && (roomRetrofitApi = (RoomRetrofitApi) liveClient.getService(RoomRetrofitApi.class)) != null && (roomInfoByScene = roomRetrofitApi.getRoomInfoByScene(room.getId(), str)) != null && (observableObserveOn = roomInfoByScene.observeOn(AndroidSchedulers.mainThread())) != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null && (disposableSubscribe = observableSubscribeOn.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS110S0400000_32(this, (ToolbarPlatformService) dataCenter, (DataCenter) room, (IRoom) onSuccess, (Function2<? super String, ? super ILiveToolbarData, Unit>) 2), 95), new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32((Function2) onSuccess, (Function2<? super String, ? super ILiveToolbarData, Unit>) room, (IRoom) 24), 95))) != null && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2)) != null && (interfaceC1702306eoOl1 = roomContextLIZLLL.ol1()) != null && (value = interfaceC1702306eoOl1.getValue()) != null) {
                value.add(disposableSubscribe);
                return;
            }
            return;
        }
        onSuccess.invoke(TbDataFromType.Direct.getDesc(), room.getToolbarData());
    }
}
