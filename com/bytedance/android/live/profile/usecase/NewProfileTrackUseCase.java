package com.bytedance.android.live.profile.usecase;

import X.AbstractC1815906x8;
import X.C0BZY;
import X.C0C7G;
import X.C1486650ogG;
import X.C1816106xA;
import X.C274780Aj3;
import X.C954390apm;
import X.C954740aqL;
import X.C956610atM;
import X.InterfaceC1591810rPs;
import X.InterfaceC1636390sZm;
import X.InterfaceC21058917Mi;
import X.InterfaceC945950acA;
import X.InterfaceC955840as7;
import X.InterfaceC956550atG;
import X.InterfaceC956570atI;
import X.InterfaceC956700atV;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.BaseProfileInfo;
import com.bytedance.android.live.base.model.user.DressSuitInfo;
import com.bytedance.android.live.base.model.user.EcomInfo;
import com.bytedance.android.live.base.model.user.HeartDiamondInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileConstant$ProfileType;
import com.bytedance.android.live.base.model.user.ProfileTagContent;
import com.bytedance.android.live.base.model.user.ShopHeaderInfo;
import com.bytedance.android.live.browser.GsonMap;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IGroupLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class NewProfileTrackUseCase implements InterfaceC945950acA {
    public final InterfaceC956700atV LIZ;
    public C1816106xA LIZIZ;
    public final C274780Aj3 LIZJ;
    public String LIZLLL;
    public String LJ;
    public final Map<String, String> LJFF;
    public final C954390apm LJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LogProfileType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LogProfileType[] $VALUES;
        public static final LogProfileType POI_VIEW_CLK;

        public static EnumEntries<LogProfileType> getEntries() {
            return $ENTRIES;
        }

        public static LogProfileType[] values() {
            return (LogProfileType[]) $VALUES.clone();
        }

        static {
            LogProfileType logProfileType = new LogProfileType();
            POI_VIEW_CLK = logProfileType;
            LogProfileType[] logProfileTypeArr = {logProfileType};
            $VALUES = logProfileTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(logProfileTypeArr);
        }

        public static LogProfileType valueOf(String str) {
            return (LogProfileType) Enum.valueOf(LogProfileType.class, str);
        }
    }

    public final void LJFF() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_room_meetgame_invite_message_icon_click", LIZ(), IRoom.class, C274780Aj3.class);
    }

    public final void LJI() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_room_meetgame_invite_message_icon_show", LIZ(), IRoom.class, C274780Aj3.class);
    }

    public final void LJII() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_room_meetgame_invite_icon_click", LIZ(), IRoom.class, C274780Aj3.class);
    }

    public final void LJIIIIZZ() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_room_meetgame_invite_icon_show", LIZ(), IRoom.class, C274780Aj3.class);
    }

    public final HashMap<String, String> LIZJ() {
        String str;
        String str2;
        IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        NewProfileUser newProfileUserI = this.LIZ.I();
        HashMap<String, String> map = new HashMap<>();
        map.put("request_page", "user_card");
        InterfaceC1591810rPs interfaceC1591810rPsLIZ = C0BZY.LIZ();
        if (interfaceC1591810rPsLIZ != null && Intrinsics.areEqual(interfaceC1591810rPsLIZ.isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else if (C0BZY.LIZJ().getLinkPlayerState().getData() == 2) {
            str = "guest";
        } else {
            str = "user";
        }
        map.put("user_type", str);
        String idString = currentUser.getIdString();
        idString.toString();
        if (StringUtils.equal(idString, newProfileUserI.baseProfileInfo.getIdStr())) {
            str2 = "oneself";
        } else {
            str2 = "others";
        }
        map.put("to_user_type", str2);
        map.put("to_user_id", newProfileUserI.baseProfileInfo.getIdStr());
        return map;
    }

    public final Map<String, String> LJ() {
        String extra;
        JsonObject jsonObject;
        DressSuitInfo dressSuitInfo = this.LIZ.I().getDressSuitInfo();
        if (dressSuitInfo != null && (extra = dressSuitInfo.getExtra()) != null) {
            LinkedHashMap linkedHashMap = null;
            try {
                jsonObject = (JsonObject) GsonHelper.get().fromJson(extra, JsonObject.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.use3.new17", "gdrelex", "java/lang/Exception", ProfileManager.VERSION);
                jsonObject = null;
            }
            if (jsonObject != null) {
                GsonMap gsonMapLIZLLL = UtilsKt.LIZLLL(jsonObject);
                linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(gsonMapLIZLLL.size()));
                Iterator<T> it = gsonMapLIZLLL.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            if (linkedHashMap != null) {
                return linkedHashMap;
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public final void LJIILIIL() {
        String connectionType;
        HashMap map = new HashMap();
        InterfaceC955840as7 room = this.LIZ.getRoom();
        String ownerUserIdStr = room.getOwnerUserIdStr();
        ownerUserIdStr.toString();
        map.put("anchor_id", ownerUserIdStr);
        map.put("room_id", String.valueOf(room.getId()));
        map.put("user_type", C956610atM.LIZ(room.getOwnerUserIdStr(), this.LIZ.I().baseProfileInfo.getIdStr()));
        InterfaceC21058917Mi revLinkControlService = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevLinkControlService();
        if (revLinkControlService != null && (connectionType = revLinkControlService.getConnectionType()) != null) {
            map.put("connection_type", connectionType);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_profile_card_send_show", map, new C274780Aj3(), IRoom.class);
    }

    public final Map<String, String> LIZ() {
        String str;
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        HashMap map = new HashMap();
        InterfaceC1591810rPs interfaceC1591810rPsLIZ = C0BZY.LIZ();
        String str2 = "guest";
        if (interfaceC1591810rPsLIZ != null) {
            if (Intrinsics.areEqual(interfaceC1591810rPsLIZ.isAnchor(), Boolean.TRUE)) {
                str = "anchor";
            } else if (C0BZY.LIZJ().getLinkPlayerState().getData() != 0) {
                str = "guest";
            } else {
                str = "user";
            }
        } else {
            str = "";
        }
        map.put("user_type", str);
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        map.put("user_id", String.valueOf(currentUserIdStr));
        InterfaceC955840as7 room = this.LIZ.getRoom();
        String idStr = this.LIZ.I().baseProfileInfo.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
        idStr.toString();
        map.put("to_user_id", idStr);
        if (Intrinsics.areEqual(idStr, room.getOwnerUserIdStr())) {
            str2 = "anchor";
        }
        map.put("to_user_type", str2);
        map.put("request_page", "profile_card");
        return map;
    }

    public final void LJIILL() {
        String idString;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        IUserAttr userAttrExt;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        IBaseUser currentUser2;
        HashMap map = new HashMap();
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        String str = "";
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser2 = iMiddlewareUserService.user()) == null || (currentUser2 = iMiddlewareUserCenterUser2.getCurrentUser()) == null || (idString = currentUser2.getIdString()) == null) {
            idString = "";
        }
        map.put("user_id", idString);
        InterfaceC1591810rPs interfaceC1591810rPsLIZ = C0BZY.LIZ();
        if (interfaceC1591810rPsLIZ != null) {
            if (Intrinsics.areEqual(interfaceC1591810rPsLIZ.isAnchor(), Boolean.TRUE)) {
                str = "anchor";
            } else {
                IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser = iMiddlewareUserService2.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null && (userAttrExt = currentUser.getUserAttrExt()) != null && userAttrExt.isAdmin()) {
                    str = "admin";
                } else if (C0BZY.LIZJ().getLinkPlayerState().getData() == 2) {
                    str = "guest";
                } else {
                    str = "audience";
                }
            }
        }
        map.put("user_type", str);
        map.put("request_page", "profile_card");
        MiddlewareLiveLogger.inst().sendLog("livesdk_chatroom_audiencelink_icon_show", map, IRoom.class, C274780Aj3.class);
    }

    public final void LJIIJJI() {
        String currentUserIdStr;
        String currentPlayModes;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String str;
        HashMap map = new HashMap();
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter != null) {
            String str2 = filter.getMap().get("enter_from_merge");
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            map.put("enter_from_merge", str2);
            String str4 = filter.getMap().get("enter_method");
            if (str4 == null) {
                str4 = "";
            }
            map.put("enter_method", str4);
            String str5 = filter.getMap().get("action_type");
            if (str5 != null) {
                str3 = str5;
            }
            map.put("action_type", str3);
        }
        InterfaceC955840as7 room = this.LIZ.getRoom();
        map.put("live_type", C0C7G.LIZ(room.getStreamType()));
        String ownerUserIdStr = room.getOwnerUserIdStr();
        ownerUserIdStr.toString();
        map.put("anchor_id", ownerUserIdStr);
        map.put("room_id", String.valueOf(room.getId()));
        map.put("function_type", C0BZY.LIZJ().getIInteractService().getCurrentFunctionType());
        InterfaceC1591810rPs interfaceC1591810rPsLIZ = C0BZY.LIZ();
        String str6 = "guest";
        if (interfaceC1591810rPsLIZ != null) {
            if (Intrinsics.areEqual(interfaceC1591810rPsLIZ.isAnchor(), Boolean.TRUE)) {
                str = "anchor";
            } else if (C0BZY.LIZJ().getLinkPlayerState().getData() != 0) {
                str = "guest";
            } else {
                str = "audience";
            }
            map.put("user_type", str);
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        map.put("user_id", String.valueOf(currentUserIdStr));
        InterfaceC956570atI interactLogUtils = C0BZY.LIZJ().getInteractLogUtils();
        if (interactLogUtils != null && (currentPlayModes = interactLogUtils.getCurrentPlayModes()) != null) {
            map.put("play_mode", currentPlayModes);
        }
        String idStr = this.LIZ.I().baseProfileInfo.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
        idStr.toString();
        map.put("to_user_id", idStr);
        if (Intrinsics.areEqual(idStr, room.getOwnerUserIdStr())) {
            str6 = "anchor";
        }
        map.put("to_user_type", str6);
        map.put("request_page", "profile_card");
        MiddlewareLiveLogger.inst().sendLog("livesdk_like_button_show", map, new Object[0]);
    }

    public final void LJIIIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put(PushMessageHelper.MESSAGE_TYPE, type);
        map.put("click_user_position", this.LJ);
        LJJ("livesdk_anchor_audiencecard_click", map);
    }

    public final void LJIIJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put(PushMessageHelper.MESSAGE_TYPE, type);
        map.put("click_user_position", this.LJ);
        LJJ("livesdk_anchor_audiencecard_show", map);
    }

    public final void LJIJJLI(List<? extends ProfileTagContent> tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        String strRelease = "";
        for (ProfileTagContent profileTagContent : tags) {
            if (profileTagContent != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(profileTagContent.tagType);
                sb.append(',');
                strRelease = StringBuilderCache.release(sb);
            }
        }
        LJJI("livesdk_standard_show_tags", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tags", strRelease)));
    }

    public NewProfileTrackUseCase(InterfaceC956700atV profileViewModel) {
        Intrinsics.checkNotNullParameter(profileViewModel, "profileViewModel");
        this.LIZ = profileViewModel;
        this.LIZIZ = new C1816106xA();
        this.LIZJ = new C274780Aj3();
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "personal_profile"));
        this.LJI = new C954390apm();
        if (MiddlewareLiveLogger.inst().getFilter(C1816106xA.class) == null) {
            MiddlewareLiveLogger.inst().register(C1816106xA.class, new AbstractC1815906x8<C1816106xA>() { // from class: X.06x9
                public C1816106xA LIZIZ;

                @Override // com.bytedance.android.livesdk.log.filter.ILiveLogFilter
                public final void setData(Object obj) {
                    this.LIZIZ = (C1816106xA) obj;
                }

                @Override // X.AbstractC1815906x8, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
                public final void filter(Map<String, String> map) {
                    if (map == null) {
                        return;
                    }
                    super.filter(map);
                    filter(map, this.LIZIZ);
                }

                @Override // X.AbstractC1815906x8, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
                /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
                public final void filter(Map<String, String> map, C1816106xA c1816106xA) {
                    if (map == null) {
                        return;
                    }
                    super.filter(map, c1816106xA);
                    if (c1816106xA != null) {
                        map.put("request_page", c1816106xA.LIZ);
                        map.put("room_layout", c1816106xA.LIZIZ);
                        map.put("to_user_id", c1816106xA.LIZJ);
                        map.put("new_profile_card_v", String.valueOf(c1816106xA.LIZLLL));
                        map.put("user_id", c1816106xA.LJ);
                    }
                }
            });
        }
    }

    public final HashMap<String, String> LIZIZ(String str) {
        String userSuitId;
        String str2;
        String userSuitId2;
        HashMap<String, String> map = new HashMap<>();
        NewProfileUser newProfileUserI = this.LIZ.I();
        DressSuitInfo dressSuitInfo = newProfileUserI.getDressSuitInfo();
        String userSuitId3 = null;
        if (dressSuitInfo != null) {
            userSuitId = dressSuitInfo.getUserSuitId();
        } else {
            userSuitId = null;
        }
        if (userSuitId != null && userSuitId.length() != 0) {
            DressSuitInfo dressSuitInfo2 = newProfileUserI.getDressSuitInfo();
            if (dressSuitInfo2 != null) {
                userSuitId3 = dressSuitInfo2.getUserSuitId();
            }
            Intrinsics.checkNotNull(userSuitId3);
        } else {
            userSuitId3 = "none";
        }
        map.put("package_id", userSuitId3);
        boolean z = this.LIZ.Qi().LIZLLL;
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_self", str2);
        DressSuitInfo dressSuitInfo3 = this.LIZ.I().getDressSuitInfo();
        if (dressSuitInfo3 == null || (userSuitId2 = dressSuitInfo3.getUserSuitId()) == null || userSuitId2.length() == 0) {
            str3 = "0";
        }
        map.put("is_wear", str3);
        str.toString();
        map.put("to_user_id", str);
        map.putAll(LJ());
        return map;
    }

    public final void LJIILLIIL(String actionType) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        HashMap map = new HashMap();
        InterfaceC1591810rPs interfaceC1591810rPsLIZ = C0BZY.LIZ();
        if (interfaceC1591810rPsLIZ != null && Intrinsics.areEqual(interfaceC1591810rPsLIZ.isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else {
            str = "admin";
        }
        map.put("user_type", str);
        map.put("action_type", actionType);
        InterfaceC956550atG iInteractService = C0BZY.LIZJ().getIInteractService();
        if (iInteractService != null) {
            String currentFunctionType = iInteractService.getCurrentFunctionType();
            if (currentFunctionType != null) {
                map.put("function_type", currentFunctionType);
            }
            String functionType2 = iInteractService.getFunctionType2();
            if (functionType2 != null) {
                map.put("function_type2", functionType2);
            }
            Boolean boolChatRoomIsOpen = iInteractService.chatRoomIsOpen();
            if (boolChatRoomIsOpen != null) {
                if (boolChatRoomIsOpen.booleanValue()) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                map.put("pre_status", str2);
            }
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_profile_card_user_connect", map, C274780Aj3.class, IRoom.class);
    }

    public final void LJIJI(ProfileTagContent tagContent, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
        String str = tagContent.clickBuriedPoint;
        if (str == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map2 = tagContent.clickBuriedPointParams;
        if (map2 != null) {
            linkedHashMap.putAll(map2);
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        LJJI(str, linkedHashMap);
    }

    public final void LJIJJ(ProfileTagContent tagContent, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
        String str = tagContent.showBuriedPoint;
        if (str == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map2 = tagContent.showBuriedPointParams;
        if (map2 != null) {
            linkedHashMap.putAll(map2);
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        LJJI(str, linkedHashMap);
    }

    public final void LJJI(String str, Map<String, String> map) {
        MiddlewareLiveLogger.inst().sendLog(str, map, this.LIZIZ, this.LIZJ, IRoom.class);
    }

    public final void LJJ(String logName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(logName, "logName");
        Intrinsics.checkNotNullParameter(map, "map");
        MiddlewareLiveLogger.inst().sendLog(logName, map, this.LIZIZ, this.LIZJ, IRoom.class);
    }

    @Override // X.InterfaceC945950acA
    public final void bi(TrackArea area, String name) {
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(name, "name");
        C954390apm c954390apm = this.LJI;
        c954390apm.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) c954390apm.LIZ;
        Object arrayList = linkedHashMap.get(area);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(area, arrayList);
        }
        ((List) arrayList).add(name);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIZILJ(java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "targetId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "selfId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r1 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            com.bytedance.android.livesdk.log.filter.ILiveLogFilter r2 = r1.getFilter(r0)
            java.lang.String r5 = ""
            if (r2 == 0) goto L4d
            java.util.Map r0 = r2.getMap()
            java.lang.String r1 = "enter_from_merge"
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L2a
            r0 = r5
        L2a:
            r4.put(r1, r0)
            java.util.Map r0 = r2.getMap()
            java.lang.String r1 = "enter_method"
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L3a
            r0 = r5
        L3a:
            r4.put(r1, r0)
            java.util.Map r0 = r2.getMap()
            java.lang.String r1 = "action_type"
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L4a
            r0 = r5
        L4a:
            r4.put(r1, r0)
        L4d:
            X.0rPs r0 = X.C0BZY.LIZ()
            r1 = 0
            if (r0 == 0) goto Lab
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto Lab
            java.lang.Object r3 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r3 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r3
            if (r3 == 0) goto L68
            java.lang.String r2 = r3.getOwnerUserIdString()
            if (r2 != 0) goto L6a
        L68:
            java.lang.String r2 = "0"
        L6a:
            java.lang.String r0 = "anchor_id"
            r4.put(r0, r2)
            if (r3 == 0) goto L79
            long r0 = r3.getId()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L79:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r0 = "room_id"
            r4.put(r0, r1)
            if (r3 == 0) goto L8b
            java.lang.String r0 = r3.getRequestId()
            if (r0 == 0) goto L8b
            r5 = r0
        L8b:
            java.lang.String r0 = "request_id"
            r4.put(r0, r5)
            java.lang.String r1 = LIZLLL(r2, r7, r6)
            java.lang.String r0 = "card_type"
            r4.put(r0, r1)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.Class<com.bytedance.android.livesdk.log.model.LiveDrawerLog> r0 = com.bytedance.android.livesdk.log.model.LiveDrawerLog.class
            r2[r1] = r0
            java.lang.String r0 = "livesdk_profile_card_livevip_join"
            r3.sendLog(r0, r4, r2)
            return
        Lab:
            r3 = r1
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase.LJIIZILJ(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(long r10, java.lang.String r12) {
        /*
            r9 = this;
            java.lang.String r0 = "targetUserId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.bytedance.android.live.profile.api.service.ILiveProfileProxyService r0 = X.C0BZY.LIZJ()
            X.0atG r0 = r0.getIInteractService()
            r1 = 0
            if (r0 == 0) goto L1d
            X.0oT9 r0 = r0.getVideoTalkService()
            if (r0 == 0) goto L1d
            r12.toString()
            kotlin.Pair r1 = r0.LJIIIZ(r12)
        L1d:
            r5 = 1
            r8 = 0
            if (r1 == 0) goto L44
            java.lang.Object r0 = r1.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r5) goto L44
            r1.getSecond()
            com.bytedance.android.live.profile.api.service.ILiveProfileProxyService r0 = X.C0BZY.LIZJ()
            X.0atG r0 = r0.getIInteractService()
            if (r0 == 0) goto L43
            X.0oT9 r0 = r0.getVideoTalkService()
            if (r0 == 0) goto L43
            r0.LJIIL(r12)
        L43:
            return
        L44:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r0 = "to_anchor_id"
            r12.toString()
            r4.put(r0, r12)
            java.lang.String r1 = "to_room_id"
            java.lang.String r0 = java.lang.String.valueOf(r10)
            r4.put(r1, r0)
            java.lang.Class<com.bytedance.android.live.revlink.api.ILinkService> r0 = com.bytedance.android.live.revlink.api.ILinkService.class
            X.06Cg r0 = X.C1486650ogG.LIZJ(r0)
            com.bytedance.android.live.revlink.api.ILinkService r0 = (com.bytedance.android.live.revlink.api.ILinkService) r0
            X.0o0e r3 = r0.getRevenueLinkDataHolder()
            if (r3 == 0) goto Lcb
            long r6 = r3.getDuration()
            r1 = 0
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 != 0) goto Laf
            java.lang.String r2 = "anchor"
        L74:
            if (r3 == 0) goto L90
            long r0 = r3.getChannelId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "channel_id"
            r4.put(r0, r1)
            long r0 = r3.LJJJJLL()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "pk_id"
            r4.put(r0, r1)
        L90:
            java.lang.String r0 = "connection_type"
            r4.put(r0, r2)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 3
            java.lang.Object[] r2 = new java.lang.Object[r0]
            X.06xA r0 = r9.LIZIZ
            r2[r8] = r0
            X.0Aj3 r0 = r9.LIZJ
            r2[r5] = r0
            r1 = 2
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r1] = r0
            java.lang.String r0 = "connection_room_transfer"
            r3.sendLog(r0, r4, r2)
            return
        Laf:
            int r0 = r3.getMatchType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto Lcb
            int r0 = r1.intValue()
            if (r0 != 0) goto Lc2
            java.lang.String r2 = "manual_pk"
            goto L74
        Lc2:
            int r0 = r1.intValue()
            if (r0 != r5) goto Lcb
            java.lang.String r2 = "random_pk"
            goto L74
        Lcb:
            java.lang.String r2 = "non_connection_screen"
            goto L74
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase.LJIILJJIL(long, java.lang.String):void");
    }

    public final void LJIL(String name, Map<? extends String, String> map) {
        String idStr;
        int currentGroupLiveMode;
        String string;
        String str;
        IGroupLiveData groupData;
        IGroupLiveData groupData2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(name, "name");
        InterfaceC955840as7 room = this.LIZ.getRoom();
        BaseProfileInfo baseProfileInfo = this.LIZ.I().baseProfileInfo;
        String currentUserIdStr = null;
        if (baseProfileInfo != null) {
            idStr = baseProfileInfo.getIdStr();
        } else {
            idStr = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        }
        String strValueOf = String.valueOf(currentUserIdStr);
        String idStr2 = this.LIZ.I().baseProfileInfo.getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr2, "<get-idStr>(...)");
        linkedHashMap.put("request_page", C954740aqL.LIZ(strValueOf, idStr2, this.LIZ.getRoom().getOwnerUserIdStr()));
        IRoomOthersData roomExtra = room.getRoomExtra();
        if (roomExtra != null && (groupData2 = roomExtra.getGroupData()) != null) {
            currentGroupLiveMode = groupData2.getCurrentGroupLiveMode();
        } else {
            currentGroupLiveMode = 0;
        }
        IRoomOthersData roomExtra2 = room.getRoomExtra();
        if (roomExtra2 == null || (groupData = roomExtra2.getGroupData()) == null || (string = Integer.valueOf(groupData.getIsGroupLive()).toString()) == null) {
            string = "0";
        }
        linkedHashMap.put("is_grouped_lived", string);
        linkedHashMap.put("is_union_battle", String.valueOf(currentGroupLiveMode));
        if (currentGroupLiveMode == 1) {
            if (Intrinsics.areEqual(idStr, this.LIZ.getRoom().getOwnerUserIdStr())) {
                str = "union_battle_room_owner";
            } else {
                str = "union_battle_member";
            }
        } else {
            linkedHashMap.put("group_member_cnt", String.valueOf(((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getGroupMemberNum()));
            if (Intrinsics.areEqual(idStr, this.LIZ.getRoom().getOwnerUserIdStr())) {
                str = "group_room_owner";
            } else {
                str = "group_member";
            }
        }
        linkedHashMap.put("to_user_type", str);
        linkedHashMap.put("to_user_id", String.valueOf(idStr));
        linkedHashMap.put("function_type", name);
        if (map != null) {
            for (Map.Entry<? extends String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && key.length() != 0 && value != null && value.length() != 0) {
                    linkedHashMap.put(key, value);
                }
            }
        }
        LJJ("livesdk_profile_card_function_click", linkedHashMap);
    }

    public static String LIZLLL(String anchorId, String selfId, String targetId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(selfId, "selfId");
        Intrinsics.checkNotNullParameter(targetId, "targetId");
        if (Intrinsics.areEqual(selfId, anchorId)) {
            if (Intrinsics.areEqual(targetId, selfId)) {
                return "anchor_c_anchor";
            }
            return "anchor_c_user";
        }
        if (Intrinsics.areEqual(targetId, selfId)) {
            return "user_c_user";
        }
        if (Intrinsics.areEqual(targetId, anchorId)) {
            return "user_c_anchor";
        }
        return "user_c_others";
    }

    public final void LJIJ(int i, String event, String from) {
        String str;
        Integer numValueOf;
        ShopHeaderInfo shopHeaderInfo;
        HeartDiamondInfo heartDiamondInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(from, "from");
        HashMap map = new HashMap();
        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        map.put("entrance_location", from);
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        String str2 = "";
        if (filter != null) {
            String str3 = filter.getMap().get("enter_from_merge");
            if (str3 == null) {
                str3 = "";
            }
            String str4 = filter.getMap().get("enter_method");
            if (str4 == null) {
                str4 = "";
            }
            map.put("store_source_page", str3);
            map.put("store_source_method", str4);
        }
        map.put("store_group_type", "live");
        if (i == ProfileConstant$ProfileType.SHOP.getType()) {
            str = "shop";
        } else {
            str = "window";
        }
        map.put("store_type", str);
        EcomInfo ecomInfo = this.LIZ.I().ecomInfo;
        if (ecomInfo != null && (shopHeaderInfo = ecomInfo.getShopHeaderInfo()) != null && (heartDiamondInfo = shopHeaderInfo.getHeartDiamondInfo()) != null) {
            numValueOf = Integer.valueOf(heartDiamondInfo.getLevel());
        } else {
            numValueOf = null;
        }
        map.put("dou_shop_level", String.valueOf(numValueOf));
        ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
        if (filter2 != null) {
            String str5 = filter2.getMap().get("anchor_id");
            if (str5 != null) {
                str2 = str5;
            }
            map.put("author_id", str2);
        }
        MiddlewareLiveLogger.inst().sendLog(event, map, new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04a5 A[PHI: r8
      0x04a5: PHI (r8v21 com.bytedance.android.livesdkapi.depend.model.live.IRoom) = 
      (r8v20 com.bytedance.android.livesdkapi.depend.model.live.IRoom)
      (r8v26 com.bytedance.android.livesdkapi.depend.model.live.IRoom)
     binds: [B:254:0x0491, B:258:0x04a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x059d A[PHI: r15
      0x059d: PHI (r15v1 boolean) = (r15v0 boolean), (r15v3 boolean) binds: [B:335:0x0599, B:20:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(java.lang.String r21, java.lang.String r22, boolean r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 1467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase.LJIIL(java.lang.String, java.lang.String, boolean, boolean):void");
    }
}
