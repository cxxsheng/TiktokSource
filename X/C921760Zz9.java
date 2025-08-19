package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.IGroupLiveService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareLiveDrawerFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.GroupLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomOthersData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zz9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921760Zz9 extends BaseStatelessMethod<JSONObject, Object> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public final Object invoke(JSONObject jSONObject, CallContext callContext) throws JSONException {
        JSONObject jSONObject2;
        String ownerUserIdString;
        String string;
        IMiddlewarePageFilter iMiddlewarePageFilter;
        String str;
        String str2;
        String str3;
        String commonParams;
        String ownerUserIdString2;
        String str4;
        IMiddlewareRoomFilter iMiddlewareRoomFilter;
        boolean zAreEqual;
        boolean z;
        boolean z2;
        int groupLiveMode;
        Object obj;
        IMiddlewareHostBusiness iMiddlewareHostBusiness;
        Map<String, String> mapObtainEventParams;
        IMiddlewareHostBusiness iMiddlewareHostBusiness2;
        Map<String, String> ecomExtraLogParams;
        C0C1Y selfDisciplineService;
        CharSequence charSequence;
        ILiveLogFilter filter;
        String str5;
        IMiddlewarePageFilter iMiddlewarePageFilter2;
        String strLIZJ;
        String anchorIdBeforeJump;
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomOthersData roomOthersData;
        GroupLiveData groupLiveData;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        User owner;
        InterfaceC1162204Zt<Room> room3;
        Room value3;
        RoomOthersData roomOthersData2;
        C2584109xk anchorTogetherLive;
        InterfaceC1162204Zt<Room> room4;
        Room value4;
        RoomOthersData roomOthersData3;
        GroupLiveData groupLiveData2;
        Map<String, String> map;
        String str6;
        String str7;
        Map<String, String> map2;
        String str8;
        IRoom value5;
        Map<String, String> map3;
        Map<String, String> map4;
        Map<String, String> map5;
        Map<String, String> mapProvideCommonParamsLog;
        IRoom value6;
        IRoom value7;
        Iterator<String> itKeys;
        String eventName = jSONObject.optString("eventName");
        if (TextUtils.isEmpty(eventName)) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("code", 0);
            jSONObject3.put("msg", "eventName is null");
            return jSONObject3;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
        RxBus rxBusLIZJ = RxBus.LIZJ();
        if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
            jSONObject2 = new JSONObject();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObjectOptJSONObject.opt(next));
            }
        } else {
            jSONObject2 = null;
        }
        rxBusLIZJ.LIZ(new C308370Bw8(eventName, jSONObject2));
        HashMap map6 = new HashMap();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                String strOptString = jSONObjectOptJSONObject.optString(next2);
                itKeys2.remove();
                map6.put(next2, strOptString);
            }
        }
        map6.remove("addClientPublicParam");
        String liveTypeForLog = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLiveTypeForLog();
        String str9 = "";
        if (liveTypeForLog == null) {
            liveTypeForLog = "";
        }
        C01V7.LIZ("live_type", liveTypeForLog, map6);
        String functionTypeForLog = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionTypeForLog();
        if (functionTypeForLog == null) {
            functionTypeForLog = "";
        }
        C01V7.LIZ("function_type", functionTypeForLog, map6);
        String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
        if (functionType2 == null) {
            functionType2 = "";
        }
        C01V7.LIZ("function_type2", functionType2, map6);
        InterfaceC1162204Zt<IRoom> room5 = C309360Bxj.LJIIJ().getRoom();
        if (room5 == null || (value7 = room5.getValue()) == null || (ownerUserIdString = value7.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        C01V7.LIZ("anchor_id", ownerUserIdString, map6);
        InterfaceC1162204Zt<IRoom> room6 = C309360Bxj.LJIIJ().getRoom();
        if (room6 == null || (value6 = room6.getValue()) == null || (string = Long.valueOf(value6.getRoomId()).toString()) == null) {
            string = "";
        }
        C01V7.LIZ("room_id", string, map6);
        C01V7.LIZ("play_mode", C295200Bat.LIZ(), map6);
        ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter2 instanceof IMiddlewarePageFilter) {
            iMiddlewarePageFilter = (IMiddlewarePageFilter) filter2;
        } else {
            iMiddlewarePageFilter = null;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (mapProvideCommonParamsLog = iInteractService.provideCommonParamsLog()) != null) {
            for (Map.Entry<String, String> entry : mapProvideCommonParamsLog.entrySet()) {
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                String value8 = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value8, "<get-value>(...)");
                C01V7.LIZ(key, value8, map6);
            }
        }
        if (iMiddlewarePageFilter == null || (map5 = iMiddlewarePageFilter.getMap()) == null || (str = map5.get("enter_from_merge")) == null) {
            str = "";
        }
        C01V7.LIZ("enter_from_merge", str, map6);
        if (iMiddlewarePageFilter == null || (map4 = iMiddlewarePageFilter.getMap()) == null || (str2 = map4.get("enter_method")) == null) {
            str2 = "";
        }
        C01V7.LIZ("enter_method", str2, map6);
        if (iMiddlewarePageFilter == null || (map3 = iMiddlewarePageFilter.getMap()) == null || (str3 = map3.get("action_type")) == null) {
            str3 = "";
        }
        C01V7.LIZ("action_type", str3, map6);
        if (iMiddlewarePageFilter == null || (commonParams = iMiddlewarePageFilter.getCommonParams("homepage_hot_scene")) == null) {
            commonParams = "";
        }
        C01V7.LIZ("homepage_hot_scene", commonParams, map6);
        ILiveLogFilter filter3 = MiddlewareLiveLogger.inst().getFilter(LiveDrawerLog.class);
        if ((filter3 instanceof IMiddlewareLiveDrawerFilter) && filter3 != null) {
            for (String str10 : LiveDrawerLog.Companion.getLIVE_DRAWER_LOG_KEYS()) {
                String str11 = filter3.getMap().get(str10);
                if (str11 == null) {
                    str11 = "";
                }
                C01V7.LIZ(str10, str11, map6);
            }
        }
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        if (currentUserIdStr == null) {
            currentUserIdStr = "";
        }
        C01V7.LIZ("user_id", currentUserIdStr, map6);
        InterfaceC1162204Zt<IRoom> room7 = C309360Bxj.LJIIJ().getRoom();
        if (room7 == null || (value5 = room7.getValue()) == null || (ownerUserIdString2 = value5.getOwnerUserIdString()) == null) {
            ownerUserIdString2 = "";
        }
        if (Intrinsics.areEqual(ownerUserIdString2, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
            str4 = "anchor";
        } else if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
            str4 = "admin";
        } else {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num != null && num.intValue() == 2) {
                str4 = "guest";
            } else {
                str4 = "audience";
            }
        }
        C01V7.LIZ("user_type", str4, map6);
        ILiveLogFilter filter4 = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
        if (filter4 instanceof IMiddlewareRoomFilter) {
            iMiddlewareRoomFilter = (IMiddlewareRoomFilter) filter4;
        } else {
            iMiddlewareRoomFilter = null;
        }
        String str12 = (String) map6.get("room_id");
        if (str12 == null) {
            str12 = "";
        }
        if (iMiddlewareRoomFilter != null) {
            String roomRequestId = iMiddlewareRoomFilter.getRoomRequestId(str12);
            if (roomRequestId != null) {
                C01V7.LIZ("request_id", roomRequestId, map6);
            }
            Map<String, String> map7 = iMiddlewareRoomFilter.getMap();
            if (map7 != null && (str8 = map7.get("is_anchor")) != null) {
                C01V7.LIZ("is_anchor", str8, map6);
            }
        }
        ILiveLogFilter filter5 = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
        if (filter5 != null && (map2 = filter5.getMap()) != null) {
            String str13 = map2.get("joint_anchor_id");
            if (str13 != null) {
                C01V7.LIZ("joint_anchor_id", str13, map6);
            }
            String str14 = map2.get("is_joint_room");
            if (str14 != null) {
                C01V7.LIZ("is_joint_room", str14, map6);
            }
        }
        if (iMiddlewareRoomFilter != null) {
            iMiddlewareRoomFilter.LIZIZ(map6);
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null) {
            zAreEqual = Intrinsics.areEqual(interfaceC1591810rPsLJ.LLFZ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            ILiveLogFilter filter6 = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
            if ((filter6 instanceof IMiddlewareRoomFilter) && filter6 != null && (map = filter6.getMap()) != null) {
                String str15 = map.get("vs_episode_sub_type");
                if (str15 != null) {
                    str9 = str15;
                }
                C01V6.LIZ("vs_episode_sub_type", str9, map6);
                C01V6.LIZ("request_id", map.get("request_id"), map6);
                C01V6.LIZ("log_pb", map.get("log_pb"), map6);
                C01V6.LIZ("video_id", map.get("video_id"), map6);
                C01V6.LIZ("vs_season_id", map.get("vs_season_id"), map6);
                C01V6.LIZ("vs_content_id", map.get("vs_content_id"), map6);
                InterfaceC1591810rPs interfaceC1591810rPsLJ2 = C313670CBe.LJ();
                if (interfaceC1591810rPsLJ2 == null || !Intrinsics.areEqual(interfaceC1591810rPsLJ2.LLFZ(), Boolean.TRUE)) {
                    str6 = "0";
                } else {
                    str6 = ProfileManager.VERSION;
                }
                C01V6.LIZ("is_vs", str6, map6);
                C01V6.LIZ("vs_episode_id", map.get("vs_episode_id"), map6);
                C01V6.LIZ("vs_ep_group_id", map.get("vs_ep_group_id"), map6);
                C01V6.LIZ("vs_episode_stage", map.get("vs_episode_stage"), map6);
                if (OrientationUtils.LJIIL()) {
                    str7 = "landscape";
                } else {
                    str7 = "portrait";
                }
                C01V6.LIZ("vs_screen_type", str7, map6);
                C01V6.LIZ("vs_is_portraid_content", map.get("vs_is_portraid_content"), map6);
            }
        }
        C04YF c04yf = MiddlewareRoomContext.y8;
        c04yf.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ != null && (room4 = middlewareRoomContextLIZ.getRoom()) != null && (value4 = room4.getValue()) != null && (roomOthersData3 = value4.others) != null && (groupLiveData2 = roomOthersData3.getGroupLiveData()) != null && groupLiveData2.mo323isGroupLive()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            map6.put("is_grouped_lived", ProfileManager.VERSION);
        } else {
            map6.put("is_grouped_lived", "0");
        }
        c04yf.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ2 = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ2 != null && (room3 = middlewareRoomContextLIZ2.getRoom()) != null && (value3 = room3.getValue()) != null && (roomOthersData2 = value3.others) != null && (anchorTogetherLive = roomOthersData2.getAnchorTogetherLive()) != null && anchorTogetherLive.b == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            map6.put("is_group_co_rec", ProfileManager.VERSION);
        } else {
            map6.put("is_group_co_rec", "0");
        }
        String idString = null;
        c04yf.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ3 = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ3 != null && (room2 = middlewareRoomContextLIZ3.getRoom()) != null && (value2 = room2.getValue()) != null && (owner = value2.getOwner()) != null) {
            idString = owner.getIdString();
        }
        IGroupLiveService iGroupLiveService = (IGroupLiveService) ServiceManager.getService(IGroupLiveService.class);
        if (iGroupLiveService != null && iGroupLiveService.getAnchorIdBeforeJump().length() > 0 && !Intrinsics.areEqual(iGroupLiveService.getAnchorIdBeforeJump(), "0") && iGroupLiveService.getRoomIdBeforeJump() > 0 && !Intrinsics.areEqual(idString, iGroupLiveService.getAnchorIdBeforeJump())) {
            map6.put("throw_user_id", iGroupLiveService.getAnchorIdBeforeJump());
            map6.put("throw_room_id", String.valueOf(iGroupLiveService.getRoomIdBeforeJump()));
        }
        c04yf.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ4 = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ4 != null && (room = middlewareRoomContextLIZ4.getRoom()) != null && (value = room.getValue()) != null && (roomOthersData = value.others) != null && (groupLiveData = roomOthersData.getGroupLiveData()) != null) {
            groupLiveMode = groupLiveData.getGroupLiveMode();
        } else {
            groupLiveMode = 0;
        }
        map6.put("group_live_mode", String.valueOf(groupLiveMode));
        IGroupLiveService iGroupLiveService2 = (IGroupLiveService) ServiceManager.getService(IGroupLiveService.class);
        if (iGroupLiveService2 == null || (anchorIdBeforeJump = iGroupLiveService2.getAnchorIdBeforeJump()) == null || anchorIdBeforeJump.length() <= 0 || Intrinsics.areEqual(anchorIdBeforeJump, "0") || Intrinsics.areEqual(idString, anchorIdBeforeJump)) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map6.put("is_link_screen_co_rec", obj);
        ILiveLogFilter filter7 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter7 instanceof IMiddlewarePageFilter) && (iMiddlewarePageFilter2 = (IMiddlewarePageFilter) filter7) != null && (strLIZJ = iMiddlewarePageFilter2.LIZJ()) != null && strLIZJ.length() > 0) {
            map6.put("group_member_id", strLIZJ);
        }
        if (new SSettingKey<Boolean>() { // from class: X.0Ole
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (Intrinsics.areEqual(eventName, "livesdk_fans_club_join_success") && (((charSequence = (CharSequence) map6.get("live_recommend_info")) == null || charSequence.length() == 0) && (filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class)) != null && (str5 = filter.getMap().get("live_recommend_info")) != null && str5.length() != 0)) {
                map6.put("live_recommend_info", str5);
            }
        }
        InterfaceC921790ZzC interfaceC921790ZzC = (InterfaceC921790ZzC) C21161317km.a.getService(InterfaceC921790ZzC.class);
        if (interfaceC921790ZzC != null) {
            interfaceC921790ZzC.LJIIIZ(eventName, map6);
        }
        if (map6.containsKey("addClientParamForGuestBattle") && TextUtils.equals((CharSequence) map6.get("addClientParamForGuestBattle"), ProfileManager.VERSION)) {
            C295200Bat.LIZIZ(map6);
        }
        map6.remove("addClientParamForGuestBattle");
        if (map6.containsKey("addClientParamForSelfDiscipline") && TextUtils.equals((CharSequence) map6.get("addClientParamForSelfDiscipline"), ProfileManager.VERSION)) {
            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService2 != null && (selfDisciplineService = iInteractService2.getSelfDisciplineService()) != null) {
                selfDisciplineService.addExtraLog(map6);
            }
            map6.remove("addClientParamForSelfDiscipline");
        }
        map6.put("sdk_version", String.valueOf(C468020IGv.LIZ));
        map6.put("_param_live_platform", "live");
        map6.put("room_orientation", MiddlewareLiveLogger.LJ);
        if (TextUtils.equals(eventName, "page_view") && map6.containsKey("btm") && TextUtils.equals((CharSequence) map6.get("btm"), "a1.b7411.c0.d0") && (iMiddlewareHostBusiness2 = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class)) != null && (ecomExtraLogParams = iMiddlewareHostBusiness2.getEcomExtraLogParams(eventName, map6, callContext.getHybridView())) != null) {
            for (Map.Entry<String, String> entry2 : ecomExtraLogParams.entrySet()) {
                map6.put(entry2.getKey(), entry2.getValue());
            }
        }
        if (map6.containsKey("btm") && !map6.containsKey("btm_show_id") && (iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class)) != null && (mapObtainEventParams = iMiddlewareHostBusiness.obtainEventParams(map6, callContext.getHybridView())) != null) {
            map6.putAll(mapObtainEventParams);
        }
        if (!map6.containsKey("btm")) {
            C308730Bwi.a.f9(eventName, map6);
        }
        if (callContext.isAnnieXCall()) {
            map6.put("is_open_anniex", ProfileManager.VERSION);
        } else {
            map6.put("is_open_anniex", "0");
        }
        ((IHostLog) ServiceManager.getService(IHostLog.class)).logV3(eventName, map6);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("code", 1);
        jSONObject4.put("msg", "SUCCESS");
        return jSONObject4;
    }
}
