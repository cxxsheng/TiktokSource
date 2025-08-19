package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.059H, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C059H {
    public static long LIZ = -1;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZIZ(String resetType, boolean z, boolean z2) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(resetType, "resetType");
        HashMap map = new HashMap();
        LIZ(null, map, true);
        map.put("restting_type", resetType);
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        map.put("gyroscope_state", str);
        if (z2) {
            str2 = "on_immersion";
        } else {
            str2 = "on_vr";
        }
        map.put("source", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_vrmodel_view_resting", map, new Object[0]);
    }

    public static void LIZ(DataCenter dataCenter, Map logMap, boolean z) {
        String str;
        String str2;
        String str3;
        Long lValueOf;
        Room room;
        String ownerUserIdString;
        Room room2;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str4 = "";
        if (filter == null || (map3 = filter.getMap()) == null || (str = map3.get("action_type")) == null) {
            str = "";
        }
        if (filter == null || (map2 = filter.getMap()) == null || (str2 = map2.get("enter_from_merge")) == null) {
            str2 = "";
        }
        if (filter == null || (map = filter.getMap()) == null || (str3 = map.get("enter_method")) == null) {
            str3 = "";
        }
        String strValueOf = String.valueOf(VrUtils.LJIIIZ(dataCenter));
        HashMap map4 = (HashMap) logMap;
        map4.put("enter_from_merge", str2);
        map4.put("enter_method", str3);
        if (dataCenter != null && (room2 = DataCenterExtensionsKt.room(dataCenter)) != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        map4.put("room_id", String.valueOf(lValueOf));
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
            str4 = ownerUserIdString;
        }
        map4.put("anchor_id", str4);
        map4.put("screen_direction", strValueOf);
        if (z) {
            map4.put("action_type", str);
        }
    }
}
