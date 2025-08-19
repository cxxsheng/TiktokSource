package com.bytedance.android.livesdk.dynamicstrategy.impl.live.factor;

import X.AbstractC1620380s9x;
import X.C1674706aM;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1585630rFu;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveRoomAudienceNumber extends AbstractC1620380s9x<Long> implements OnMessageListener {
    public final DataCenter b;
    public Disposable c;
    public final InterfaceC1702406ep<InterfaceC1585630rFu> d;
    public IMessageManager e;
    public long f;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_room_acu";
    }

    @Override // X.AbstractC1620380s9x
    public final Long LIZ() {
        return Long.valueOf(DataCenterMiddlewareExKt.middlewareRoom(this.b).getUserCount());
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.e = null;
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.b, 0L)) != null && (interfaceC1702406epLJIIL = roomDataContext.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS916S0100000_32(this, 262));
        }
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406ep = this.d;
        if (interfaceC1702406ep != null) {
            interfaceC1702406ep.LIZ(new ALambdaS916S0100000_32(this, 264));
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof RoomStatsMessage) {
            this.f = ((RoomStatsMessage) iMessage).getDisplayValue();
        }
    }

    public LiveRoomAudienceNumber(DataCenter dataCenter) {
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epQf;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenter, null);
        if (interfaceC1583400rCJLIZ != null) {
            interfaceC1702406epQf = interfaceC1583400rCJLIZ.Qf();
        } else {
            interfaceC1702406epQf = null;
        }
        this.d = interfaceC1702406epQf;
        this.f = Long.valueOf(DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getUserCount()).longValue();
    }
}
