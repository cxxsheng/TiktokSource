package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.076F, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C076F {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IBannerInRoom iBannerInRoom, int i, String str) {
        Long lValueOf;
        String str2;
        boolean zBooleanValue;
        List<String> trackingTypes;
        String strJoinToString$default;
        Boolean boolIsAnchor;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (iBannerInRoom != null) {
            lValueOf = Long.valueOf(iBannerInRoom.getId());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("banner_id", String.valueOf(lValueOf));
        linkedHashMap.put("request_page", "top");
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        String str3 = "";
        if (!filter.getMap().containsKey("event_page") || (str2 = filter.getMap().get("event_page")) == null) {
            str2 = "";
        }
        linkedHashMap.put("event_page", str2);
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, null);
        if (interfaceC1591810rPsLJFF != null && (room = interfaceC1591810rPsLJFF.getRoom()) != null && (value = room.getValue()) != null) {
            linkedHashMap.put("anchor_id", value.getAnchorId());
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                currentUserIdStr = "";
            }
            linkedHashMap.put("user_id", currentUserIdStr);
            linkedHashMap.put("room_id", value.getIdStr());
            linkedHashMap.put("room_type", C0C7G.LIZJ(value));
            linkedHashMap.put("log_pb", value.getLog_pb());
        }
        linkedHashMap.put("banner_action", "auto");
        linkedHashMap.put("index", String.valueOf(i));
        InterfaceC1591810rPs interfaceC1591810rPsLJFF2 = C1689206ch.LJFF(0L, null);
        if (interfaceC1591810rPsLJFF2 != null && (boolIsAnchor = interfaceC1591810rPsLJFF2.isAnchor()) != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        } else {
            zBooleanValue = false;
        }
        linkedHashMap.put("is_anchor", String.valueOf(zBooleanValue));
        linkedHashMap.put("log_id", String.valueOf(str));
        if (iBannerInRoom != null && (trackingTypes = iBannerInRoom.getTrackingTypes()) != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(trackingTypes, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
            str3 = strJoinToString$default;
        }
        linkedHashMap.put("tracking_type", str3);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_banner_show", linkedHashMap, new Object[0]);
    }
}
