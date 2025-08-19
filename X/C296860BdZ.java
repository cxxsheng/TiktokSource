package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296860BdZ {
    public long LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ;

    public C296860BdZ(Room room, String enterFromMerge) {
        User owner;
        String idString;
        String string;
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        this.LIZIZ = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZJ = linkedHashMap;
        linkedHashMap.put("enter_from_merge", enterFromMerge);
        linkedHashMap.put("enter_method", "live_cell");
        linkedHashMap.put("action_type", "click");
        String str = "";
        linkedHashMap.put("room_id", (room == null || (string = Long.valueOf(room.getRoomId()).toString()) == null) ? "" : string);
        if (room != null && (owner = room.getOwner()) != null && (idString = owner.getIdString()) != null) {
            str = idString;
        }
        linkedHashMap.put("anchor_id", str);
        linkedHashMap.put("user_id", AccountProxyService.userService().getCurUserId());
    }
}
