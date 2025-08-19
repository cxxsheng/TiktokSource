package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BJw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290450BJw {
    @JvmStatic
    public static void LIZJ(RoomDecoration roomDecoration) {
        Intrinsics.checkNotNullParameter(roomDecoration, "roomDecoration");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZIZ(linkedHashMap, ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene());
        linkedHashMap.put("prop_id", String.valueOf(roomDecoration.getId()));
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_prop_select", linkedHashMap, IRoom.class);
    }

    @JvmStatic
    public static String LIZ(int i) {
        IRoom value;
        if (i != 4) {
            if (i != 5) {
                if (i == 12) {
                    return "party";
                }
                switch (i) {
                    case 8:
                        return "radio";
                    case 9:
                        return "ktv";
                    case 10:
                        return "watch";
                    default:
                        return "";
                }
            }
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null && LinkMicPlayMode.isEqualOnVoice(value)) {
                return "party";
            }
            return "radio";
        }
        return "audience";
    }

    @JvmStatic
    public static void LIZIZ(Map logMap, int i) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        logMap.put("function_type", LIZ(i));
    }
}
