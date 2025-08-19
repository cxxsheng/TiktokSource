package com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor;

import X.AbstractC1620380s9x;
import X.C1673506aA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import Y.AConsumerS119S0100000_32;
import android.text.TextUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdkapi.depend.model.live.IGroupLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveRoomTypeFactor extends AbstractC1620380s9x<Integer> implements Observer<KVData> {
    public final DataCenter b;
    public Disposable c;
    public boolean d;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_room_type";
    }

    @Override // X.AbstractC1620380s9x
    public final Integer LIZ() {
        return Integer.valueOf(LJI(DataCenterMiddlewareExKt.safeRoom(this.b)));
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b.removeObserver(this);
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        Disposable disposableSubscribe;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        Observable<IRoom> observableOnValueChanged;
        DataCenter dataCenter = this.b;
        dataCenter.observe("cmd_specific_behavior_loaded", this);
        dataCenter.observe("cmd_specific_behavior_un_loaded", this);
        if (DataCenterMiddlewareExKt.middlewareRoom(this.b).getRoomCart() == null) {
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.b, 0L)) != null && (room = roomDataContext.getRoom()) != null && (observableOnValueChanged = room.onValueChanged()) != null) {
                disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 265), 170));
            } else {
                disposableSubscribe = null;
            }
            this.c = disposableSubscribe;
        }
        if (new SettingKey<Boolean>() { // from class: X.082K
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            this.b.observe("data_room", this);
        }
    }

    public LiveRoomTypeFactor(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
    }

    public static int LJI(IRoom iRoom) {
        IGroupLiveData groupData;
        if (iRoom != null) {
            if (iRoom.isMergeVSRoom()) {
                return 1;
            }
            IRoomCart roomCart = iRoom.getRoomCart();
            if (roomCart != null && roomCart.getShowCartExt() == 1) {
                return 2;
            }
            if (iRoom.isGameCPRoom()) {
                return 3;
            }
            Map<String, Long> linkMap = iRoom.getLinkMap();
            if (linkMap != null && linkMap.containsKey(GeckoXAdapter.DEFAULT_BUCKET_ID)) {
                return 4;
            }
            if (iRoom.isLifeLocal()) {
                return 5;
            }
            if (iRoom.isMediaRoom()) {
                return 6;
            }
            if (iRoom.isGameRoom() == 1) {
                return 7;
            }
            IRoomOthersData others = iRoom.getOthers();
            if (others != null && (groupData = others.getGroupData()) != null && groupData.getIsGroupLive() == 1) {
                return 8;
            }
            return 0;
        }
        return 0;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            Object obj2 = null;
            if (iHashCode != -435307162) {
                if (iHashCode != -363428784) {
                    if (iHashCode != 1995521258 || !key.equals("cmd_specific_behavior_loaded")) {
                        return;
                    }
                } else {
                    if (!key.equals("data_room")) {
                        return;
                    }
                    Object data = kVData.getData();
                    if (data instanceof IRoom) {
                        obj2 = data;
                    }
                    LJFF(Integer.valueOf(LJI((IRoom) obj2)));
                    return;
                }
            } else if (!key.equals("cmd_specific_behavior_un_loaded")) {
                return;
            }
            if (kVData.getData(null) == null) {
                return;
            }
            if (C1673506aA.LJFF().LJIJJLI(ToolbarButton.COMMERCE) && !this.d) {
                this.d = true;
                LJFF(2);
            } else {
                if (C1673506aA.LJFF().LJIJJLI(ToolbarButton.COMMERCE) || !this.d) {
                    return;
                }
                this.d = false;
                LJFF(0);
            }
        }
    }
}
