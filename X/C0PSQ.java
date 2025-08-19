package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0PSQ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PSQ {
    @JvmStatic
    public static C0PSP LIZIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C0PSP.class);
        if (c1627510sLSLJFF instanceof C0PSP) {
            return (C0PSP) c1627510sLSLJFF;
        }
        return null;
    }

    @JvmStatic
    public static boolean LJ() {
        if (LIZJ() > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static int LIZJ() {
        int iIntValue;
        Map<String, String> map;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        C0PSP c0pspLIZIZ = LIZIZ();
        if (c0pspLIZIZ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c0pspLIZIZ.d.LIZ(c0pspLIZIZ, C0PSP.f[1])) != null) {
            iIntValue = ((Number) interfaceC1162304Zu2.getValue()).intValue();
        } else {
            iIntValue = -1;
        }
        C0PSP c0pspLIZIZ2 = LIZIZ();
        if (c0pspLIZIZ2 != null) {
            map = c0pspLIZIZ2.b;
        } else {
            map = null;
        }
        if (iIntValue == -1) {
            LIZLLL(map);
            return LIZ(map);
        }
        C0PSP c0pspLIZIZ3 = LIZIZ();
        if (c0pspLIZIZ3 == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c0pspLIZIZ3.d.LIZ(c0pspLIZIZ3, C0PSP.f[1])) == null) {
            return -1;
        }
        return ((Number) interfaceC1162304Zu.getValue()).intValue();
    }

    @JvmStatic
    public static int LIZ(Map map) {
        String str;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        int iLJJJLZIJ = C0Q6W.LJJJLZIJ();
        if (iLJJJLZIJ != 0) {
            if (iLJJJLZIJ != 4) {
                return C0Q6W.LJJJLZIJ();
            }
            return 0;
        }
        if ((map != null || ((interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ()) != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && (map = value.getAnchorABMap()) != null)) && (str = (String) map.get("ktv_component_new_midi")) != null) {
            return Integer.parseInt(str);
        }
        return 0;
    }

    @JvmStatic
    public static void LIZLLL(Map map) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C0PSP c0pspLIZIZ = LIZIZ();
        if (c0pspLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c0pspLIZIZ.d.LIZ(c0pspLIZIZ, C0PSP.f[1])) != null) {
            interfaceC1162304Zu.setValue(Integer.valueOf(LIZ(map)));
        }
    }

    @JvmStatic
    public static boolean LJFF(Map map) {
        String str;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        int iIntValue = ((Number) C0Q6W.T.getValue(null, C0Q6W.LIZ[277])).intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1 && iIntValue == 2) {
                return true;
            }
        } else if ((map != null || ((interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ()) != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && (map = value.getAnchorABMap()) != null)) && (str = (String) map.get("ktv_midi_sense_enhance")) != null && Integer.parseInt(str) > 0) {
            return true;
        }
        return false;
    }
}
