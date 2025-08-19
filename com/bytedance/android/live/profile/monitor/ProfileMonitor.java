package com.bytedance.android.live.profile.monitor;

import O.O;
import X.C2237351Cao;
import X.C914880Zo3;
import X.C929660aBt;
import X.C929670aBu;
import X.C957790avG;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class ProfileMonitor {
    public static final /* synthetic */ int LJI = 0;
    public final IRoom LIZ;
    public boolean LIZLLL;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 298));
    public final Map<String, String> LIZJ = new LinkedHashMap();
    public final Map<ComponentType, Map<LifecycleType, Long>> LJ = new LinkedHashMap();
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, Map<String, String>>>() { // from class: com.bytedance.android.live.profile.monitor.ProfileMonitor$processedComponentCost$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, Map<String, String>> invoke() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) this.this$0.LJ).entrySet()) {
                String simpleName = entry.getKey().getClass().getSimpleName();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                    linkedHashMap2.put(((LifecycleType) entry2.getKey()).getKey(), String.valueOf(((Number) entry2.getValue()).longValue()));
                }
                linkedHashMap2.put("data_component_type_new", ((ComponentType) entry.getKey()).getKey());
                linkedHashMap.put(simpleName, linkedHashMap2);
            }
            return linkedHashMap;
        }
    });

    public final IRoom LIZJ() {
        return (IRoom) this.LIZIZ.getValue();
    }

    public final void LJI(EventType eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LJII(eventType.getKey(), "placeholder");
    }

    public final void LJIIIIZZ(TimeType timeType) {
        Intrinsics.checkNotNullParameter(timeType, "timeType");
        LJII(timeType.getKey(), String.valueOf(System.currentTimeMillis()));
    }

    public ProfileMonitor(IRoom iRoom) {
        this.LIZ = iRoom;
    }

    public final void LJII(String str, String str2) {
        this.LIZJ.put(str, str2);
    }

    public final void LIZLLL(DataType dataType, Object obj) {
        String str;
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        if (obj instanceof Boolean) {
            String key = dataType.getKey();
            C957790avG c957790avG = DataType.Companion;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            c957790avG.getClass();
            if (zBooleanValue) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            LJII(key, str);
            return;
        }
        if (obj instanceof Number) {
            LJII(dataType.getKey(), obj.toString());
            return;
        }
        if (obj instanceof String) {
            LJII(dataType.getKey(), (String) obj);
        } else if (obj == null) {
            LJII(dataType.getKey(), "");
        } else {
            LJII(dataType.getKey(), obj.toString());
        }
    }

    public final void LIZ(EndType endType, String msg) {
        String currentUserIdStr;
        String idStr;
        String ownerUserIdString;
        String idStr2;
        String ownerUserIdString2;
        String enterLogId;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        Intrinsics.checkNotNullParameter(endType, "endType");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.LIZLLL) {
            return;
        }
        DataType dataType = DataType.SelfUid;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser2 = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser2.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        LIZLLL(dataType, currentUserIdStr);
        DataType dataType2 = DataType.RoomId;
        IRoom iRoomLIZJ = LIZJ();
        String str = null;
        if (iRoomLIZJ != null) {
            idStr = iRoomLIZJ.getIdStr();
        } else {
            idStr = null;
        }
        LIZLLL(dataType2, idStr);
        DataType dataType3 = DataType.AnchorId;
        IRoom iRoomLIZJ2 = LIZJ();
        if (iRoomLIZJ2 != null) {
            ownerUserIdString = iRoomLIZJ2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        LIZLLL(dataType3, ownerUserIdString);
        LIZLLL(DataType.State, Integer.valueOf(endType.getStateCode()));
        LIZLLL(DataType.StateMsg, msg);
        MiddlewareLiveLogger.inst().sendLog("livesdk_profile_monitor_info", this.LIZJ, IRoom.class);
        if (Random.Default.nextInt(0, 10000) <= new SettingKey<Integer>() { // from class: X.04TN
        }.getValue().intValue()) {
            for (Map.Entry entry : ((Map) this.LJFF.getValue()).entrySet()) {
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("data_component_type", entry.getKey()));
                mapMutableMapOf.putAll((Map) entry.getValue());
                MiddlewareLiveLogger.inst().sendLog("livesdk_profile_component_cost_monitor_info", mapMutableMapOf, new Object[0]);
            }
        }
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ("livesdk_profile_monitor_info", "live_profile");
        c929660aBtLIZ.LJ = "webcast_client_community";
        IRoom iRoomLIZJ3 = LIZJ();
        if (iRoomLIZJ3 != null) {
            idStr2 = iRoomLIZJ3.getIdStr();
        } else {
            idStr2 = null;
        }
        c929660aBtLIZ.LJI = idStr2;
        IRoom iRoomLIZJ4 = LIZJ();
        if (iRoomLIZJ4 != null) {
            ownerUserIdString2 = iRoomLIZJ4.getOwnerUserIdString();
        } else {
            ownerUserIdString2 = null;
        }
        c929660aBtLIZ.LJII = ownerUserIdString2;
        IRoom iRoomLIZJ5 = LIZJ();
        if (iRoomLIZJ5 != null) {
            enterLogId = iRoomLIZJ5.getEnterLogId();
        } else {
            enterLogId = null;
        }
        c929660aBtLIZ.LIZLLL = enterLogId;
        IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser = iMiddlewareUserService2.user()) != null && (currentUserIdStr2 = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null) {
            str = currentUserIdStr2;
        }
        c929660aBtLIZ.LJIIIIZZ = str;
        c929660aBtLIZ.LIZIZ(((LinkedHashMap) this.LIZJ).get(DataType.TargetUid.getKey()), "target_uid");
        c929660aBtLIZ.LIZIZ(((LinkedHashMap) this.LIZJ).get(DataType.Source.getKey()), "source");
        c929660aBtLIZ.LIZIZ(((LinkedHashMap) this.LIZJ).get(DataType.ClickUserPosition.getKey()), "click_user_position");
        c929660aBtLIZ.LIZIZ(((LinkedHashMap) this.LIZJ).get(DataType.ErrorCode.getKey()), "error_code");
        c929660aBtLIZ.LIZIZ(((LinkedHashMap) this.LIZJ).get(DataType.RequestLogId.getKey()), "request_log_id");
        C2237351Cao c2237351CaoLIZ = c929660aBtLIZ.LIZ();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", this.LIZJ.toString());
            jSONObject.put("component_cost", ((Map) this.LJFF.getValue()).toString());
            C914880Zo3.LIZIZ(c2237351CaoLIZ, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.mon.pro135", "rtra1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("livesdk_profile_monitor_info", O.C("reportTrace error: ", e.getMessage()));
        }
    }

    public final void LJ(String str, String str2, boolean z, boolean z2, boolean z3) {
        LIZLLL(DataType.IsForceSecret, Boolean.valueOf(z));
        LIZLLL(DataType.IsIntercomHideUserCard, Boolean.valueOf(z2));
        LIZLLL(DataType.ClickUserPosition, str);
        LIZLLL(DataType.IsSkipPrivacyCheck, Boolean.valueOf(z3));
        LIZLLL(DataType.Source, str2);
    }

    public final void LJFF(String targetUserId, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Boolean boolValueOf;
        IRoomAuthStatus roomAuthStatus;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        LIZLLL(DataType.TargetUid, targetUserId);
        LIZLLL(DataType.IsAdmin, Boolean.valueOf(z));
        LIZLLL(DataType.IsToSelf, Boolean.valueOf(z2));
        LIZLLL(DataType.IsToAnchor, Boolean.valueOf(z3));
        LIZLLL(DataType.IsToUnionAnchor, Boolean.valueOf(z4));
        LIZLLL(DataType.SelfIsAnchor, Boolean.valueOf(z5));
        DataType dataType = DataType.IsRoomHideProfile;
        IRoom iRoomLIZJ = LIZJ();
        if (iRoomLIZJ != null && (roomAuthStatus = iRoomLIZJ.getRoomAuthStatus()) != null) {
            boolValueOf = Boolean.valueOf(roomAuthStatus.isEnableUserCard());
        } else {
            boolValueOf = null;
        }
        LIZLLL(dataType, boolValueOf);
    }
}
