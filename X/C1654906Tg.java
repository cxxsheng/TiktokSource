package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.UnionLiveInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.06Tg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1654906Tg {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return "";
        }
        String value = new SSettingKey<String>() { // from class: X.06Th
        }.getValue();
        Intrinsics.checkNotNull(value);
        return value;
    }

    public static boolean LIZJ(Room room) {
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        UnionLiveInfo unionLiveInfo;
        if (room == null || (roomSpecificSceneTypeInfo = room.sceneTypeInfo) == null || !roomSpecificSceneTypeInfo.isUnionLiveRoom() || (unionLiveInfo = room.unionLiveInfo) == null || !Intrinsics.areEqual(unionLiveInfo.hasRealGuestAnchor(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(DataCenter dataCenter, IMessage iMessage) {
        boolean z;
        if (dataCenter != null && iMessage != null && (iMessage instanceof C07LZ)) {
            Room room = DataCenterExtensionsKt.room(dataCenter);
            UnionLiveInfo unionLiveInfo = ((C07LZ) iMessage).a;
            if (unionLiveInfo == null) {
                return;
            }
            UnionLiveInfo unionLiveInfo2 = room.unionLiveInfo;
            if (unionLiveInfo2 != null && unionLiveInfo2.equals(unionLiveInfo)) {
                return;
            }
            room.unionLiveInfo = unionLiveInfo;
            RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = room.sceneTypeInfo;
            if (roomSpecificSceneTypeInfo != null) {
                roomSpecificSceneTypeInfo.setUnionLiveRoom(Intrinsics.areEqual(unionLiveInfo.hasRealGuestAnchor(), Boolean.TRUE));
            } else {
                RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo2 = new RoomSpecificSceneTypeInfo();
                roomSpecificSceneTypeInfo2.setUnionLiveRoom(Intrinsics.areEqual(unionLiveInfo.hasRealGuestAnchor(), Boolean.TRUE));
                room.sceneTypeInfo = roomSpecificSceneTypeInfo2;
            }
            dataCenter.lambda$put$1("data_union_room_change", new Object());
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
            RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo3 = room.sceneTypeInfo;
            if (roomSpecificSceneTypeInfo3 != null && roomSpecificSceneTypeInfo3.isUnionLiveRoom()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Map<String, String> map = filter.getMap();
                Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
                map.put("is_joint_room", ProfileManager.VERSION);
                String ownerUserIdString = (String) dataCenter.get("data_joint_anchor_id", "");
                if (ownerUserIdString == null || StringsKt__StringsKt.isBlank(ownerUserIdString) || "0".equals(ownerUserIdString)) {
                    ownerUserIdString = room.getOwnerUserIdString();
                }
                Map<String, String> map2 = filter.getMap();
                Intrinsics.checkNotNullExpressionValue(map2, "getMap(...)");
                map2.put("joint_anchor_id", ownerUserIdString);
                return;
            }
            filter.getMap().remove("is_joint_room");
            filter.getMap().remove("joint_anchor_id");
        }
    }
}
