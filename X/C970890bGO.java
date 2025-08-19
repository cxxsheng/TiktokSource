package X;

import com.bytedance.kmp.live.room.message.data.ChatMessage;
import com.bytedance.kmp.live.room.message.data.PrivilegeScreenChatMessage;
import com.bytedance.kmp.live.room.message.data.RoomStatsMessage;
import com.bytedance.kmp.live.room.message.data.RoomVerifyMessage;
import com.bytedance.kmp.live.room.message.data.ScreenChatMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;

/* renamed from: X.0bGO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970890bGO {
    public static final HashMap<String, KType> LIZ;

    static {
        HashMap<String, KType> map = new HashMap<>();
        LIZ = map;
        map.put("WebcastChatMessage", Reflection.typeOf(ChatMessage.class));
        map.put("WebcastPrivilegeScreenChatMessage", Reflection.typeOf(PrivilegeScreenChatMessage.class));
        map.put("WebcastScreenChatMessage", Reflection.typeOf(ScreenChatMessage.class));
        map.put("WebcastRoomVerifyMessage", Reflection.typeOf(RoomVerifyMessage.class));
        map.put("WebcastRoomStatsMessage", Reflection.typeOf(RoomStatsMessage.class));
    }
}
