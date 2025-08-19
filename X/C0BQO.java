package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0BQO, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BQO {
    public static boolean LIZ() {
        IRoom value;
        Map<String, String> anchorABMap;
        String str;
        Integer intOrNull;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && (anchorABMap = value.getAnchorABMap()) != null && (str = anchorABMap.get("live_invite_panel_opt")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null && intOrNull.intValue() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        IRoom value;
        Map<String, String> anchorABMap;
        String str;
        Integer intOrNull;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && (anchorABMap = value.getAnchorABMap()) != null && (str = anchorABMap.get("live_invite_panel_opt")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null && intOrNull.intValue() == 3) {
            return true;
        }
        return false;
    }
}
