package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* renamed from: X.07e1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1952207e1 {
    public static HashMap<String, String> LIZ(DataCenter dataCenter) {
        HashMap<String, String> map = new HashMap<>();
        if (dataCenter == null) {
            return map;
        }
        IRoom iRoom = (IRoom) dataCenter.get("data_room", (String) null);
        if (iRoom != null && iRoom.getHasCommerceGoods()) {
            map.put("is_ecom", ProfileManager.VERSION);
        } else {
            map.put("is_ecom", "0");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUser().getIdString());
        sb.append("");
        map.put("anchor_id", StringBuilderCache.release(sb));
        if (iRoom != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iRoom.getId());
            sb2.append("");
            map.put("room_id", StringBuilderCache.release(sb2));
        } else {
            map.put("room_id", "0");
        }
        if (iRoom != null && iRoom.getId() > 0) {
            map.put("live_status_type", "live_on");
        } else {
            map.put("live_status_type", "live_before");
        }
        map.put("_param_live_platform", "live");
        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        return map;
    }
}
