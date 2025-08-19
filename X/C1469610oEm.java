package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.scene.Scene;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oEm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469610oEm {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Pair<String, Map<String, String>> LIZ(String str, String entranceForm, String enterFromMerge, String enterPosition, String location, String scene, boolean z) throws JSONException {
        Long lValueOf;
        String requestId;
        String ownerUserIdString;
        String string;
        String string2;
        String string3;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        InterfaceC1162204Zt<Room> room3;
        Room value3;
        Intrinsics.checkNotNullParameter(entranceForm, "entranceForm");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1469690oEu c1469690oEu = new C1469690oEu(str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("normal_height_split_rate", "0.6");
        if (z) {
            c1469690oEu.LJ("live_share", ProfileManager.VERSION);
        }
        LinkedHashMap<String, String> linkedHashMap = c1469690oEu.LIZ;
        JSONObject jSONObject2 = SchemaInfo.LJIILL;
        linkedHashMap.put("launch_config", C1469740oEz.LIZJ(jSONObject));
        c1469690oEu.LJFF(SchemaInfo.LaunchMode.HOST_STACK);
        c1469690oEu.LIZIZ("entrance_form", entranceForm);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room3 = roomContextLIZLLL.getRoom()) != null && (value3 = room3.getValue()) != null) {
            lValueOf = Long.valueOf(value3.getId());
        } else {
            lValueOf = null;
        }
        c1469690oEu.LIZIZ("room_id", String.valueOf(lValueOf));
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room2 = roomContextLIZLLL2.getRoom()) != null && (value2 = room2.getValue()) != null) {
            requestId = value2.getRequestId();
        } else {
            requestId = null;
        }
        c1469690oEu.LIZIZ("request_id", String.valueOf(requestId));
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (room = roomContextLIZLLL3.getRoom()) != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        c1469690oEu.LIZIZ("anchor_id", String.valueOf(ownerUserIdString));
        String liveRoomEnterMethod = LiveRoomEventParamUtils.getLiveRoomEnterMethod();
        Intrinsics.checkNotNullExpressionValue(liveRoomEnterMethod, "getLiveRoomEnterMethod(...)");
        c1469690oEu.LIZIZ("live_enter_method", liveRoomEnterMethod);
        String liveRoomActionType = LiveRoomEventParamUtils.getLiveRoomActionType();
        Intrinsics.checkNotNullExpressionValue(liveRoomActionType, "getLiveRoomActionType(...)");
        c1469690oEu.LIZIZ("live_action_type", liveRoomActionType);
        c1469690oEu.LIZIZ("enter_from_merge", enterFromMerge);
        c1469690oEu.LIZIZ("enter_position", enterPosition);
        c1469690oEu.LIZ.put(Scene.SCENE_SERVICE, scene);
        c1469690oEu.LIZIZ("launch_from", "live");
        c1469690oEu.LIZIZ("location", location);
        SchemaInfo schemaInfoLIZJ = c1469690oEu.LIZJ();
        if (schemaInfoLIZJ == null) {
            return null;
        }
        String strLJII = schemaInfoLIZJ.LJII();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("_param_for_special", "micro_app");
        linkedHashMap2.put("mp_id", schemaInfoLIZJ.LIZ());
        JSONObject jSONObjectLIZIZ = schemaInfoLIZJ.LIZIZ();
        String str2 = "";
        if (jSONObjectLIZIZ == null || (string = JSONObjectProtectorUtils.getString(jSONObjectLIZIZ, "entrance_form")) == null) {
            string = "";
        }
        linkedHashMap2.put("entrance_form", string);
        JSONObject jSONObjectLIZIZ2 = schemaInfoLIZJ.LIZIZ();
        if (jSONObjectLIZIZ2 == null || (string2 = JSONObjectProtectorUtils.getString(jSONObjectLIZIZ2, "enter_from_merge")) == null) {
            string2 = "";
        }
        linkedHashMap2.put("enter_from_merge", string2);
        JSONObject jSONObjectLIZIZ3 = schemaInfoLIZJ.LIZIZ();
        if (jSONObjectLIZIZ3 == null || (string3 = JSONObjectProtectorUtils.getString(jSONObjectLIZIZ3, "enter_position")) == null) {
            string3 = "";
        }
        linkedHashMap2.put("enter_position", string3);
        String strValueOf = schemaInfoLIZJ.LJ;
        if (strValueOf == "UNINITIALIZED_STRING" || strValueOf == null) {
            strValueOf = String.valueOf(schemaInfoLIZJ.LIZJ(Scene.SCENE_SERVICE));
            schemaInfoLIZJ.LJ = strValueOf;
        }
        linkedHashMap2.put(Scene.SCENE_SERVICE, strValueOf);
        String strLIZJ = schemaInfoLIZJ.LJIIL;
        if (strLIZJ == "UNINITIALIZED_STRING" || strLIZJ == null) {
            JSONObject jSONObjectLIZIZ4 = schemaInfoLIZJ.LIZIZ();
            if ((jSONObjectLIZIZ4 == null || (strLIZJ = jSONObjectLIZIZ4.optString("launch_from")) == null || strLIZJ.length() == 0) && (strLIZJ = schemaInfoLIZJ.LIZJ("launch_from")) == null) {
                strLIZJ = "";
            }
            schemaInfoLIZJ.LJIIL = strLIZJ;
        }
        linkedHashMap2.put("launch_from", strLIZJ);
        linkedHashMap2.put("location", schemaInfoLIZJ.LIZLLL());
        String strLJFF = schemaInfoLIZJ.LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        linkedHashMap2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLJFF);
        String strLJI = schemaInfoLIZJ.LJI();
        if (strLJI == null) {
            strLJI = "";
        }
        linkedHashMap2.put("query", strLJI);
        JSONObject jSONObjectLIZIZ5 = schemaInfoLIZJ.LIZIZ();
        if (jSONObjectLIZIZ5 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ5)) != null) {
            str2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        linkedHashMap2.put("bdp_log", str2);
        return new Pair<>(strLJII, linkedHashMap2);
    }
}
