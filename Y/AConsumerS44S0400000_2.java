package Y;

import X.C04IW;
import X.C1116204Ib;
import X.InterfaceC1117404In;
import android.text.TextUtils;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.functions.Consumer;

/* loaded from: classes23.dex */
public class AConsumerS44S0400000_2 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS44S0400000_2 aConsumerS44S0400000_2, Object obj) {
        InterfaceC1117404In interfaceC1117404In;
        LiveEvent liveEvent = (LiveEvent) aConsumerS44S0400000_2.l0;
        C04IW c04iw = (C04IW) aConsumerS44S0400000_2.l1;
        Room room = (Room) aConsumerS44S0400000_2.l2;
        C1116204Ib c1116204Ib = (C1116204Ib) aConsumerS44S0400000_2.l3;
        if (liveEvent.getExtra() != null && TextUtils.equals(liveEvent.getExtra().get("need_remove"), "true") && (interfaceC1117404In = c04iw.LJII) != null) {
            interfaceC1117404In.gK(room, c1116204Ib.LJIILJJIL, Long.valueOf(c1116204Ib.LIZLLL.getLong("enter_preview_time", 0L)));
        }
    }

    public static final void accept$1(AConsumerS44S0400000_2 aConsumerS44S0400000_2, Object obj) {
        InterfaceC1117404In interfaceC1117404In;
        LiveEvent liveEvent = (LiveEvent) aConsumerS44S0400000_2.l0;
        C04IW c04iw = (C04IW) aConsumerS44S0400000_2.l1;
        Room room = (Room) aConsumerS44S0400000_2.l2;
        C1116204Ib c1116204Ib = (C1116204Ib) aConsumerS44S0400000_2.l3;
        if (liveEvent.getExtra() != null && TextUtils.equals(liveEvent.getExtra().get("need_remove"), "true") && (interfaceC1117404In = c04iw.LJII) != null) {
            interfaceC1117404In.gK(room, c1116204Ib.LJIILJJIL, Long.valueOf(c1116204Ib.LIZLLL.getLong("enter_preview_time", 0L)));
        }
    }

    public static final void accept$2(AConsumerS44S0400000_2 aConsumerS44S0400000_2, Object obj) {
        InterfaceC1117404In interfaceC1117404In;
        LiveEvent liveEvent = (LiveEvent) aConsumerS44S0400000_2.l0;
        C04IW c04iw = (C04IW) aConsumerS44S0400000_2.l1;
        Room room = (Room) aConsumerS44S0400000_2.l2;
        C1116204Ib c1116204Ib = (C1116204Ib) aConsumerS44S0400000_2.l3;
        if (liveEvent.getExtra() != null && TextUtils.equals(liveEvent.getExtra().get("need_remove"), "true") && (interfaceC1117404In = c04iw.LJII) != null) {
            interfaceC1117404In.gK(room, c1116204Ib.LJIILJJIL, Long.valueOf(c1116204Ib.LIZLLL.getLong("enter_preview_time", 0L)));
        }
    }

    public static final void accept$3(AConsumerS44S0400000_2 aConsumerS44S0400000_2, Object obj) {
        InterfaceC1117404In interfaceC1117404In;
        LiveEvent liveEvent = (LiveEvent) aConsumerS44S0400000_2.l0;
        C04IW c04iw = (C04IW) aConsumerS44S0400000_2.l1;
        Room room = (Room) aConsumerS44S0400000_2.l2;
        C1116204Ib c1116204Ib = (C1116204Ib) aConsumerS44S0400000_2.l3;
        if (liveEvent.getExtra() != null && TextUtils.equals(liveEvent.getExtra().get("need_remove"), "true") && (interfaceC1117404In = c04iw.LJII) != null) {
            interfaceC1117404In.gK(room, c1116204Ib.LJIILJJIL, Long.valueOf(c1116204Ib.LIZLLL.getLong("enter_preview_time", 0L)));
        }
    }

    public AConsumerS44S0400000_2(LiveEvent liveEvent, C04IW c04iw, C1116204Ib c1116204Ib, Room room, int i) {
        this.$t = i;
        this.l0 = liveEvent;
        this.l1 = c04iw;
        this.l2 = room;
        this.l3 = c1116204Ib;
    }
}
