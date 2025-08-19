package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;

/* renamed from: X.0sdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638710sdW {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        IRoom iRoomK6;
        int i;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
            if (((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getCurrentScene() > 0) {
                i = 1;
            } else {
                IRoomAuthStatus roomAuthStatus = iRoomK6.getRoomAuthStatus();
                if (roomAuthStatus != null && roomAuthStatus.getGamePointsPlaying() == 1) {
                    i = 2;
                } else {
                    InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
                    if (interfaceC1640640sgd != null && interfaceC1640640sgd.ar0()) {
                        i = 8;
                    } else if (iRoomK6.isMediaRoom()) {
                        i = 4;
                    } else {
                        i = 16;
                    }
                }
            }
            if ((((C1638700sdV) C1638650sdQ.LJ.getValue(null, C1638650sdQ.LIZ[3])).LIZ() & i) == i) {
                return true;
            }
            return false;
        }
        return false;
    }
}
