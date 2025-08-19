package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.04RR, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04RR implements IRoomLifecycleObserver {
    public final RoomSession a;
    public DataCenter b;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "RoomCouponObserver";
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public C04RR(RoomSession roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomSession;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        String str;
        String string;
        String ownerUserIdString;
        String str2;
        String str3;
        String str4;
        String requestId;
        Long l;
        String string2;
        String ownerUserIdString2;
        String str5;
        String str6;
        String str7;
        String str8;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        Room room2;
        Room room3;
        Room room4;
        Map<String, String> map4;
        Map<String, String> map5;
        Map<String, String> map6;
        Room room5;
        Room room6;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        RoomSession roomSession = this.a;
        DataCenter dataCenter = roomSession.LJI;
        this.b = dataCenter;
        Context context = roomSession.LIZ;
        if (dataCenter == null || (str = (String) dataCenter.get("coupon_schema", "")) == null) {
            str = "";
        }
        if (str.length() > 0) {
            ILiveActionHandler iLiveActionHandlerActionHandler = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler();
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            DataCenter dataCenter2 = this.b;
            if (dataCenter2 == null || (room6 = DataCenterExtensionsKt.room(dataCenter2)) == null || (string = Long.valueOf(room6.getRoomId()).toString()) == null) {
                string = "";
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("room_id", string);
            DataCenter dataCenter3 = this.b;
            if (dataCenter3 == null || (room5 = DataCenterExtensionsKt.room(dataCenter3)) == null || (ownerUserIdString = room5.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("anchor_id", ownerUserIdString);
            if (filter == null || (map6 = filter.getMap()) == null || (str2 = map6.get("enter_from_merge")) == null) {
                str2 = "";
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("enter_from_merge", str2);
            if (filter == null || (map5 = filter.getMap()) == null || (str3 = map5.get("enter_method")) == null) {
                str3 = "";
            }
            Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("enter_method", str3);
            if (filter == null || (map4 = filter.getMap()) == null || (str4 = map4.get("action_type")) == null) {
                str4 = "";
            }
            Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("action_type", str4);
            DataCenter dataCenter4 = this.b;
            if (dataCenter4 == null || (room4 = DataCenterExtensionsKt.room(dataCenter4)) == null || (requestId = room4.getRequestId()) == null) {
                requestId = "";
            }
            String string3 = builderAppendQueryParameter5.appendQueryParameter("request_id", requestId).appendQueryParameter("ecom_group_type", "live").build().toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            iLiveActionHandlerActionHandler.handle(context, string3);
            DataCenter dataCenter5 = this.b;
            if (dataCenter5 != null) {
                dataCenter5.lambda$put$1("coupon_schema", "");
            }
            DataCenter dataCenter6 = this.b;
            if (dataCenter6 != null) {
                dataCenter6.lambda$put$1("coupon_pannel_already_show", Boolean.TRUE);
            }
            DataCenter dataCenter7 = this.b;
            if (dataCenter7 != null && (l = (Long) dataCenter7.get("live_play_fragment_on_create_time", (String) (-1L))) != null) {
                long jLongValue = l.longValue();
                if (jLongValue != -1) {
                    Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - jLongValue)));
                    ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    DataCenter dataCenter8 = this.b;
                    if (dataCenter8 == null || (room3 = DataCenterExtensionsKt.room(dataCenter8)) == null || (string2 = Long.valueOf(room3.getRoomId()).toString()) == null) {
                        string2 = "";
                    }
                    linkedHashMap.put("anchor_id", string2);
                    DataCenter dataCenter9 = this.b;
                    if (dataCenter9 == null || (room2 = DataCenterExtensionsKt.room(dataCenter9)) == null || (ownerUserIdString2 = room2.getOwnerUserIdString()) == null) {
                        ownerUserIdString2 = "";
                    }
                    linkedHashMap.put("room_id", ownerUserIdString2);
                    if (filter2 == null || (map3 = filter2.getMap()) == null || (str5 = map3.get("enter_from_merge")) == null) {
                        str5 = "";
                    }
                    linkedHashMap.put("enter_from_merge", str5);
                    if (filter2 == null || (map2 = filter2.getMap()) == null || (str6 = map2.get("enter_method")) == null) {
                        str6 = "";
                    }
                    linkedHashMap.put("enter_method", str6);
                    if (filter2 == null || (map = filter2.getMap()) == null || (str7 = map.get("action_type")) == null) {
                        str7 = "";
                    }
                    linkedHashMap.put("action_type", str7);
                    linkedHashMap.putAll(mapMapOf);
                    DataCenter dataCenter10 = this.b;
                    if (dataCenter10 != null && (str8 = (String) dataCenter10.get("qcpx_coupon_point_info", "")) != null && str8.length() > 0) {
                        JSONObject jSONObject = new JSONObject(str8);
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            String string4 = jSONObject.get(next).toString();
                            Intrinsics.checkNotNull(next);
                            linkedHashMap.put(next, string4);
                        }
                        linkedHashMap.put("scene_id", "live_bar_exchange_coupon");
                    }
                    C2359291HGy.LIZLLL().sendLog("exchange_couon_module_show_client", linkedHashMap, new Object[0]);
                }
            }
        }
    }
}
