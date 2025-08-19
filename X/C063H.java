package X;

import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.063H, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C063H {
    public static boolean LIZ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return true;
        }
        String str = (String) dataCenter.get("data_commerce_task_id", "");
        Intrinsics.checkNotNull(str);
        if (str.length() <= 0) {
            return true;
        }
        List<String> list = LivePluginProperties.LIVE_ROOM_COMMERCE_TIPS_SHOWN_LIST.LIZ().get(((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr());
        if (list == null) {
            return false;
        }
        return list.contains(str);
    }

    public static boolean LIZIZ(C2536909q8 c2536909q8) {
        String defaultPattern;
        Text displayText;
        if (c2536909q8.isLocalInsertMsg) {
            CommonMessageData commonMessageData = c2536909q8.baseMessage;
            if (commonMessageData != null && (displayText = commonMessageData.getDisplayText()) != null) {
                defaultPattern = displayText.getDefaultPattern();
            } else {
                defaultPattern = null;
            }
            C063I value = C15842062b.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (Intrinsics.areEqual(defaultPattern, value.LIZIZ())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZJ(DataCenter dataCenter) {
        boolean z;
        if (dataCenter == null) {
            return false;
        }
        if (C15842062b.LIZ.getValue().LIZJ() == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean zIsLogin = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin();
        Boolean bool = (Boolean) dataCenter.get("from_promote_live", (String) Boolean.FALSE);
        boolean zLIZ = LIZ(dataCenter);
        if (!z || !zIsLogin || !bool.booleanValue() || zLIZ) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(C2536909q8 c2536909q8, DataCenter dataCenter) {
        if (c2536909q8 != null && dataCenter != null && LIZIZ(c2536909q8) && !LIZ(dataCenter)) {
            String str = (String) dataCenter.get("data_commerce_task_id", "");
            Intrinsics.checkNotNull(str);
            if (str.length() > 0) {
                PluginProperty<HashMap<String, List<String>>> pluginProperty = LivePluginProperties.LIVE_ROOM_COMMERCE_TIPS_SHOWN_LIST;
                HashMap<String, List<String>> mapLIZ = pluginProperty.LIZ();
                List<String> arrayList = mapLIZ.get(((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr());
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(str);
                Intrinsics.checkNotNull(mapLIZ);
                mapLIZ.put(((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr(), arrayList);
                C289910BHu.LJ(pluginProperty, mapLIZ);
            }
            HashMap map = new HashMap();
            map.put("room_id", ((Integer) dataCenter.get("data_room_id", (String) 0)).toString());
            map.put("enter_method", "top_message");
            Room room = (Room) dataCenter.get("data_room", (String) null);
            if (room != null) {
                map.put("live_type", C0C7G.LIZ(room.getStreamType()));
                map.put("anchor_id", room.getOwnerUserIdString());
            }
            map.put("task_id", dataCenter.get("data_commerce_task_id", ""));
            C2359291HGy.LIZLLL().sendLog("livesdk_task_top_message_show", map, new Object[0]);
        }
    }
}
