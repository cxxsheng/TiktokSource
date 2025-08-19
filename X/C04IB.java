package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBasisData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.04IB, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04IB {
    public static boolean LJFF(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return bundle.getBoolean("first_enter_room", false);
    }

    public static IAutoPageChangeManager LIZ(C1116204Ib c1116204Ib) {
        if (c1116204Ib == null) {
            throw new NullPointerException("getBusinessAbility");
        }
        return ((InterfaceC1122804Kp) c1116204Ib.LIZ(InterfaceC1122804Kp.class)).Ct().Ns();
    }

    public static RoomContext LIZJ(C1116204Ib c1116204Ib) {
        if (c1116204Ib == null) {
            return null;
        }
        return ((InterfaceC1119404Jh) c1116204Ib.LIZ(InterfaceC1119404Jh.class)).Rz();
    }

    public static boolean LJI(Bundle bundle) {
        if (bundle == null) {
            return LJFF(bundle);
        }
        if (!LJFF(bundle) || bundle.getBoolean("is_slide_to_next_room", false)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJII(C1119604Jj c1119604Jj) {
        if (c1119604Jj instanceof C1118704Ja) {
            Object obj = ((C1118704Ja) c1119604Jj).LIZ;
            if ((obj instanceof C04OP) && ((C04OP) obj).LIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static long LIZIZ(Bundle bundle) {
        long j = 0;
        if (bundle == null) {
            return 0L;
        }
        if (bundle.getLong("live.intent.extra.ROOM_ID", 0L) > 0) {
            return bundle.getLong("live.intent.extra.ROOM_ID");
        }
        if (TextUtils.isEmpty(bundle.getString("live.intent.extra.ROOM_ID", ""))) {
            return 0L;
        }
        try {
            j = Long.parseLong(bundle.getString("live.intent.extra.ROOM_ID"));
            return j;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.h.roo43", "gfin3roid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return j;
        }
    }

    public static boolean LIZLLL(C04IW c04iw, C1116204Ib c1116204Ib) {
        boolean z;
        boolean z2;
        Room roomLJIIIIZZ = LJIIIIZZ(c04iw, c1116204Ib);
        if (roomLJIIIIZZ != null && roomLJIIIIZZ.isLiveTypeAudio()) {
            z = true;
        } else {
            z = false;
        }
        RoomSession roomSession = c04iw.LIZLLL;
        if (roomSession != null && roomSession.LJIILLIIL == LiveMode.AUDIO) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((z || z2) && !LJ(c04iw, c1116204Ib)) {
            return true;
        }
        return false;
    }

    public static boolean LJ(C04IW c04iw, C1116204Ib c1116204Ib) {
        RoomBasisData roomBasisData;
        RoomSession roomSession = c04iw.LIZLLL;
        if (roomSession != null && roomSession.LJIILL) {
            return true;
        }
        Room roomLJIIIIZZ = LJIIIIZZ(c04iw, c1116204Ib);
        if (roomLJIIIIZZ != null && (roomBasisData = roomLJIIIIZZ.mBasisRoomData) != null && roomBasisData.isCustomizeAudioRoom().booleanValue()) {
            return true;
        }
        return false;
    }

    public static Room LJIIIIZZ(C04IW c04iw, C1116204Ib c1116204Ib) {
        Room room = c1116204Ib.LJIJ;
        if (room != null) {
            return room;
        }
        RoomSession roomSession = c04iw.LIZLLL;
        if (roomSession != null && roomSession.LJLLLLLL != null) {
            return c04iw.LIZLLL.LJLLLLLL;
        }
        DataCenter dataCenter = c1116204Ib.LJIIZILJ;
        if (dataCenter == null || dataCenter.get("data_room", (String) null) == null) {
            return null;
        }
        return (Room) c1116204Ib.LJIIZILJ.get("data_room", (String) null);
    }
}
