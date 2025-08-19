package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.04Rc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1139704Rc {
    @JvmStatic
    public static final boolean LIZ() {
        String str;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Map<String, String> map;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (map = value.anchorAbMap) != null) {
            str = map.get("live_anchor_flow_feedback_enable");
        } else {
            str = null;
        }
        return StringsKt__StringsJVMKt.equals$default(str, ProfileManager.VERSION, false, 2, null);
    }
}
