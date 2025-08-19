package X;

import Y.AConsumerS173S0000000_2;
import Y.AConsumerS90S0100000_2;
import Y.AObserverS236S0100000_2;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.ui.SandwichLayoutHelper;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.RoomDataType;
import com.bytedance.android.livesdk.room.state.RoomStateChangeLifecycle;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.EnterOptimizeUtil;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IHotRoomManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1116004Hz extends AbstractC1132304Og<LiveContext> implements OnMessageListener {
    public SandwichLayoutHelper b;
    public IMessageManager c;
    public C1116204Ib d;
    public C04IW e;

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(C1116204Ib context) {
        this.d = context;
        this.e = C04IU.LIZJ(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJFF(C1116204Ib c1116204Ib) {
        C04IU.LJFF(c1116204Ib).LIZLLL.getEventHub().getSeiUpdate().observe(c1116204Ib.LJII, new AObserverS236S0100000_2(this, 39));
    }

    public final void LJIILL(boolean z) {
        C1DLE c1dle;
        C1116204Ib c1116204Ib;
        if (z) {
            Boolean bool = (Boolean) EnterOptimizeUtil.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(bool, "<get-enable>(...)");
            if (bool.booleanValue() && (c1116204Ib = this.d) != null && ((InterfaceC1119404Jh) c1116204Ib.LIZ(InterfaceC1119404Jh.class)).q01()) {
                return;
            }
        }
        IMessageManager value = C04IU.LIZLLL(this.d).LJIIL().getValue();
        if (value != null && (value instanceof IMessageManagerV2)) {
            C1DHL messageConfig = ((IMessageManagerV2) value).getMessageConfig();
            if ((messageConfig instanceof C1DLE) && (c1dle = (C1DLE) messageConfig) != null) {
                c1dle.LJIILIIL = z;
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        int i;
        if ((iMessage instanceof C2476709gQ) && ServiceManager.getService(IHotRoomManager.class) != null && this.d.LJIJ != null) {
            IHotRoomManager iHotRoomManager = (IHotRoomManager) ServiceManager.getService(IHotRoomManager.class);
            C2476709gQ c2476709gQ = (C2476709gQ) iMessage;
            if (c2476709gQ.isCurrentRoom(this.d.LJIJ.getRoomId()) && c2476709gQ.LJIILJJIL() != null && (i = c2476709gQ.LJIILJJIL().bitMap) > 0) {
                iHotRoomManager.setHotRoomType(i);
                iHotRoomManager.notifyHotStatus(this.d.LJIJ.getRoomId());
            }
        }
        if (iMessage instanceof C09WR) {
            LJIILLIIL(this.d.LJIJ, C2485309ho.LIZ((C09WR) iMessage), 3);
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib context, C04JK c04jk) {
        this.d.LJJI.add(RxBus.LIZJ().LIZIZ(C04O3.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2(this, 102), new AConsumerS173S0000000_2(6)));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJII(C1116204Ib context, C04JD c04jd) {
        if (c04jd.LIZIZ == RoomDataType.ALL_ROOM) {
            IMessageManager iMessageManager = (IMessageManager) context.LJIIZILJ.get("data_message_manager", (String) null);
            this.c = iMessageManager;
            if (iMessageManager != null) {
                iMessageManager.addMessageListener(MessageType.HOT_ROOM.getIntType(), this);
                this.c.addMessageListener(MessageType.SANDWICH_BORDER_MESSAGE.getIntType(), this);
            }
            Room room = context.LJIJ;
            LJIILLIIL(room, C2485309ho.LIZIZ(room), 1);
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIIZZ(C1116204Ib context, RoomStateChangeLifecycle roomStateChangeLifecycle, C1128804Mx c1128804Mx) {
        if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_VISIBLE) {
            LJIILL(false);
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        IMessageManager iMessageManager;
        if (containerLifecycle == ContainerLifecycle.ON_PAUSE) {
            LJIILL(true);
        }
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY && (iMessageManager = this.c) != null) {
            iMessageManager.removeMessageListener(this);
        }
        if (containerLifecycle == ContainerLifecycle.ON_CONFIGURATION_CHANGED && (c1128804Mx instanceof C04JB) && !((C04JB) c1128804Mx).LIZIZ.booleanValue()) {
            LJIILLIIL(this.d.LJIJ, null, 2);
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIILLIIL(Room room, C2485309ho c2485309ho, int i) {
        String string;
        int iLJII;
        if (this.b == null) {
            this.b = new SandwichLayoutHelper();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomMessageBusiness setSandwichInfo:");
        if (c2485309ho == null) {
            string = "null";
        } else {
            string = c2485309ho.toString();
        }
        sb.append(string);
        sb.append(",source:");
        sb.append(i);
        ALogger.d("SandwichBorderInfo", StringBuilderCache.release(sb));
        SandwichLayoutHelper sandwichLayoutHelper = this.b;
        boolean zY7 = ((C04MS) this.d.LJII).U3().Y7();
        RoomSession roomSession = this.e.LIZLLL;
        if (roomSession == null) {
            iLJII = 0;
        } else {
            iLJII = roomSession.LJII();
        }
        sandwichLayoutHelper.LIZ(room, c2485309ho, i, zY7, iLJII);
    }
}
