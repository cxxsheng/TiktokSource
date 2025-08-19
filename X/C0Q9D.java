package X;

import com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleStatus;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleStyle;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.0Q9D, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q9D {
    public static C0Q9C LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(InterfaceC670010Q9s.class);
        if (c1627510sLSLJFF instanceof C0Q9C) {
            return (C0Q9C) c1627510sLSLJFF;
        }
        return null;
    }

    public static boolean LIZLLL() {
        if (C0Q6X.LIZIZ().getAudioSubtitleGuestEnable()) {
            return true;
        }
        return false;
    }

    public static C0C6O LIZJ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C0Q9C c0q9cLIZ = LIZ();
        if (c0q9cLIZ != null && (interfaceC1702506eq = (InterfaceC1702506eq) c0q9cLIZ.b.LIZ(c0q9cLIZ, C0Q9C.f[0])) != null) {
            return (C0C6O) interfaceC1702506eq.getValue();
        }
        return null;
    }

    public static boolean LJ() {
        LinkmicSubtitleStatus value;
        InterfaceC1162204Zt<LinkmicSubtitleStatus> interfaceC1162204ZtAl1;
        C0Q9C c0q9cLIZ = LIZ();
        if (c0q9cLIZ != null && (interfaceC1162204ZtAl1 = c0q9cLIZ.al1()) != null) {
            value = interfaceC1162204ZtAl1.getValue();
        } else {
            value = null;
        }
        if (value == LinkmicSubtitleStatus.OPEN) {
            return true;
        }
        return false;
    }

    public static int LIZIZ() {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        int iLIZJ = C0Q99.LIZJ(value);
        if (iLIZJ != 1 && iLIZJ != 2) {
            if (C0Q99.LIZJ(value) == 3) {
                return LinkmicSubtitleStyle.SHORT.ordinal();
            }
            return LinkmicSubtitleStyle.UNKNOWN.ordinal();
        }
        return LinkmicSubtitleStyle.LONG.ordinal();
    }
}
