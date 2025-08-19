package Y;

import X.C1115404Ht;
import X.C1116204Ib;
import X.C1936007bP;
import X.InterfaceC1935207bH;
import android.content.Context;
import com.bytedance.android.live.revenue.ILiveRevenueService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import kotlin.jvm.functions.Function0;

/* loaded from: classes23.dex */
public class AObjectS151S0300000_2 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final Object invoke$1(AObjectS151S0300000_2 aObjectS151S0300000_2) {
        return ((LivePlayFragment) aObjectS151S0300000_2.l0).lambda$startRoom$51((RoomContext) aObjectS151S0300000_2.l1, (Context) aObjectS151S0300000_2.l2);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS151S0300000_2 aObjectS151S0300000_2) {
        C1115404Ht c1115404Ht = (C1115404Ht) aObjectS151S0300000_2.l0;
        RoomContext roomContext = (RoomContext) aObjectS151S0300000_2.l1;
        C1116204Ib c1116204Ib = (C1116204Ib) aObjectS151S0300000_2.l2;
        c1115404Ht.getClass();
        InterfaceC1935207bH interfaceC1935207bHCreateLiveRoomInstance = ((ILiveRevenueService) ServiceManager.getService(ILiveRevenueService.class)).createLiveRoomInstance();
        interfaceC1935207bHCreateLiveRoomInstance.LIZ().LIZIZ(C1936007bP.LIZ, roomContext);
        interfaceC1935207bHCreateLiveRoomInstance.LIZ().LIZIZ(C1936007bP.LIZLLL, c1116204Ib.LJIIZILJ);
        interfaceC1935207bHCreateLiveRoomInstance.LIZ().LIZIZ(C1936007bP.LJ, c1116204Ib.LJIIJ);
        interfaceC1935207bHCreateLiveRoomInstance.LIZ().LIZIZ(C1936007bP.LJFF, c1115404Ht.s.LJIIIZ);
        interfaceC1935207bHCreateLiveRoomInstance.start();
        return interfaceC1935207bHCreateLiveRoomInstance;
    }

    public AObjectS151S0300000_2(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
