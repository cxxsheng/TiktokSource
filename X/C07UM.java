package X;

import com.bytedance.android.live.base.model.message.IPaidLiveDataMessage;
import com.bytedance.android.live.base.model.message.IPaidLiveTypeModifyMessage;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.message.PaidLiveTypeModifyData;
import com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveTypeModifyMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07UM, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07UM extends BasePaidScene implements IPaidLiveMessageListener {
    @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener
    public final void onPaidLiveDataMessage(IPaidLiveDataMessage iPaidLiveDataMessage) {
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final PaidSceneEnum getSceneEnum() {
        return PaidSceneEnum.PAID_ANCHOR_ROOM;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void onInit() {
        C07V1 c07v1F7;
        super.onInit();
        if (!this.a.getPaidSceneViewEntry().isAnchor()) {
            return;
        }
        C07V4 c07v4 = (C07V4) C07NN.LIZIZ(this.a).Kg(C07V4.class);
        if (c07v4 != null && (c07v1F7 = c07v4.F7()) != null) {
            c07v1F7.LIZ(this);
        }
        LJJIJIL();
    }

    public final void LJJIJIL() {
        Room value;
        C07OB roomContext;
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Room value2;
        String idStr;
        Room room;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ2;
        C07OB roomContext2 = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext2 != null && (interfaceC1162204ZtLIZIZ2 = C1915807Vp.LIZIZ(roomContext2)) != null) {
            value = interfaceC1162204ZtLIZIZ2.getValue();
        } else {
            value = null;
        }
        if ((value != null && value.isPaidRoom()) || ((roomContext = this.a.getPaidScopeDataProvider().getRoomContext()) != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value2 = interfaceC1162204ZtLIZIZ.getValue()) != null && value2.isPaidSubscribeRoom())) {
            Map map = (Map) ((LinkedHashMap) C07PG.LIZ).get(this.a);
            if (map != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map.get(PaidSceneEnum.PAID_ANCHOR_ROOM)) != null) {
                ScopeManager.LIZ.getClass();
                InterfaceC1893907Ne interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, C1895807Nx.class);
                if (interfaceC1893907Ne != null) {
                    u20(InterfaceC1910607Tp.class, interfaceC1893907Ne);
                }
            }
            C07UR.LIZJ(this.g, new C1913607Ut());
            C07UR c07ur = this.g;
            DataCenter dataCenter = this.a.getPaidScopeDataProvider().getDataCenter();
            if (dataCenter == null || (room = DataCenterExtensionsKt.room(dataCenter)) == null || (idStr = room.getIdStr()) == null) {
                idStr = "";
            }
            C07UR.LIZJ(c07ur, new C1912507Ui(idStr, null));
            return;
        }
        C07UR.LIZJ(this.g, new C1913807Uv());
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IPaidLiveMessageListener.DefaultImpls.LIZ(this, iMessage);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07UM(IPaidScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener
    public final void onPaidLiveTypeModifyMessage(IPaidLiveTypeModifyMessage iPaidLiveTypeModifyMessage) {
        PaidLiveTypeModifyData paidLiveTypeModifyData;
        Room value;
        Room room;
        Long lValueOf;
        Long lValueOf2;
        Integer numValueOf;
        Map<String, C2556109tE> linkedHashMap;
        String string;
        PaidLiveData paidLiveData;
        PaidLiveData paidLiveData2;
        PaidLiveData paidLiveData3;
        C2556109tE c2556109tE;
        String string2;
        PaidLiveData paidLiveData4;
        Map<String, C2556109tE> privilegeInfo;
        Map<String, C2556109tE> privilegeInfo2;
        PaidLiveData paidLiveData5;
        Map<String, C2556109tE> privilegeInfo3;
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        WebcastPaidLiveTypeModifyMessage webcastPaidLiveTypeModifyMessage;
        String string3 = null;
        if ((iPaidLiveTypeModifyMessage instanceof WebcastPaidLiveTypeModifyMessage) && (webcastPaidLiveTypeModifyMessage = (WebcastPaidLiveTypeModifyMessage) iPaidLiveTypeModifyMessage) != null) {
            paidLiveTypeModifyData = webcastPaidLiveTypeModifyMessage.paidLiveModifyData;
        } else {
            paidLiveTypeModifyData = null;
        }
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null) {
            value = interfaceC1162204ZtLIZIZ.getValue();
        } else {
            value = null;
        }
        try {
            room = DataCenterExtensionsKt.room(this.a.getPaidScopeDataProvider().getDataCenter());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.sce.pai19", "opai1livtymod3me", "java/lang/Exception", ProfileManager.VERSION);
            room = new Room();
        }
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        if (paidLiveTypeModifyData != null) {
            lValueOf = Long.valueOf(paidLiveTypeModifyData.a);
        } else {
            lValueOf = null;
        }
        if (value != null) {
            lValueOf2 = Long.valueOf(value.getId());
        } else {
            lValueOf2 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(lValueOf, lValueOf2);
        LJJ("onPaidLiveTypeModifyMessage, start handle change, isActiveMsg = " + zAreEqual);
        if (zAreEqual && paidLiveTypeModifyData != null && (numValueOf = Integer.valueOf(paidLiveTypeModifyData.c)) != null) {
            if (numValueOf.intValue() != 1 && numValueOf.intValue() != 2) {
                if (numValueOf.intValue() == 3 && (c2556109tE = paidLiveTypeModifyData.b) != null && (string2 = Integer.valueOf(c2556109tE.c).toString()) != null) {
                    if (value != null && (paidLiveData5 = value.paidLiveData) != null && (privilegeInfo3 = paidLiveData5.getPrivilegeInfo()) != null) {
                        privilegeInfo3.remove(string2);
                    }
                    PaidLiveData paidLiveData6 = room.paidLiveData;
                    if (paidLiveData6 != null && (privilegeInfo2 = paidLiveData6.getPrivilegeInfo()) != null) {
                        privilegeInfo2.remove(string2);
                    }
                    if (currentRoom != null && (paidLiveData4 = currentRoom.paidLiveData) != null && (privilegeInfo = paidLiveData4.getPrivilegeInfo()) != null) {
                        privilegeInfo.remove(string2);
                    }
                    LJJIJIL();
                    return;
                }
                return;
            }
            if (value == null || (paidLiveData3 = value.paidLiveData) == null || (linkedHashMap = paidLiveData3.getPrivilegeInfo()) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            C2556109tE c2556109tE2 = paidLiveTypeModifyData.b;
            if (c2556109tE2 != null) {
                string3 = Integer.valueOf(c2556109tE2.c).toString();
            }
            if (linkedHashMap.containsKey(string3)) {
                LJJ("onPaidLiveTypeModifyMessage, has value when operatorType ADD, skip handle");
                return;
            }
            C2556109tE c2556109tE3 = paidLiveTypeModifyData.b;
            if (c2556109tE3 == null || (string = Integer.valueOf(c2556109tE3.c).toString()) == null) {
                return;
            }
            linkedHashMap.put(string, paidLiveTypeModifyData.b);
            if (value != null && (paidLiveData2 = value.paidLiveData) != null) {
                paidLiveData2.setPrivilegeInfo(linkedHashMap);
            }
            PaidLiveData paidLiveData7 = room.paidLiveData;
            if (paidLiveData7 != null) {
                paidLiveData7.setPrivilegeInfo(linkedHashMap);
            }
            if (currentRoom != null && (paidLiveData = currentRoom.paidLiveData) != null) {
                paidLiveData.setPrivilegeInfo(linkedHashMap);
            }
            LJJIJIL();
        }
    }
}
