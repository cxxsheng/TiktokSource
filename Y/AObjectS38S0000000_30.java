package Y;

import X.C1450730nkK;
import X.C1452940nnt;
import X.C1486650ogG;
import X.C1486800ogV;
import X.C1587190rIQ;
import X.C15979067i;
import X.C20992916yi;
import X.C21154617jh;
import X.C21248617yr;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC672020QHl;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.misc.LiveService$$livefeed;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes25.dex */
public class AObjectS38S0000000_30 implements Function0 {
    public final int $t;

    public static final Object invoke$0(AObjectS38S0000000_30 aObjectS38S0000000_30) {
        return LiveService$$livefeed.lambda$semisugar$$init$$0();
    }

    public static final Object invoke$1(AObjectS38S0000000_30 aObjectS38S0000000_30) {
        return null;
    }

    public static final Object invoke$4(AObjectS38S0000000_30 aObjectS38S0000000_30) {
        return null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public AObjectS38S0000000_30(int i) {
        this.$t = i;
    }

    public static final Object invoke$10(AObjectS38S0000000_30 aObjectS38S0000000_30) {
        return C1486650ogG.LIZJ(C21154617jh.class);
    }

    public static final Object invoke$2(AObjectS38S0000000_30 aObjectS38S0000000_30) {
        int i = C1450730nkK.x1;
        return new RoomContext();
    }

    public static final Object invoke$5(AObjectS38S0000000_30 aObjectS38S0000000_30) {
        return new RoomContext();
    }

    public static final Object invoke$3(AObjectS38S0000000_30 aObjectS38S0000000_30) {
        int i = C1450730nkK.x1;
        C1452940nnt.LIZIZ(MessageSource.LIVE_ILLEGAL);
        return null;
    }

    public static final Object invoke$6(AObjectS38S0000000_30 aObjectS38S0000000_30) {
        RxBus.LIZJ().LIZ(C1587190rIQ.LIZ(false));
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS38S0000000_30 aObjectS38S0000000_30) {
        RxBus.LIZJ().LIZ(C1587190rIQ.LIZ(false));
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS38S0000000_30 aObjectS38S0000000_30) {
        RxBus.LIZJ().LIZ(C1587190rIQ.LIZ(false));
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS38S0000000_30 aObjectS38S0000000_30) {
        return Annie.LJIIIZ(InterfaceC672020QHl.class, "host");
    }

    public static final Object invoke$11(AObjectS38S0000000_30 aObjectS38S0000000_30) {
        IRoom room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.getRoom()) == null) {
            room = (IRoom) ((FlexModel) C21248617yr.LIZLLL(IRoom.class));
        }
        return new C20992916yi(room);
    }
}
