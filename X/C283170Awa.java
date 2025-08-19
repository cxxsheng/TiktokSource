package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.platformplayer.utils.RoomBaseSessionExtKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Awa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283170Awa {
    public static final Map<Long, C283180Awb> LIZ = new LinkedHashMap();
    public static final Map<Long, String> LIZIZ = new LinkedHashMap();
    public static final Boolean LIZJ = new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_ENABLE_EXIT_ROOM_LOG
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();

    public static String LIZ() {
        InterfaceC912590ZkM featureManager;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        float fFloatValue = -1.0f;
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            fFloatValue = ((Number) featureManager.getFeature("cpu_rate", Float.valueOf(-1.0f))).floatValue();
        }
        return String.valueOf(fFloatValue);
    }

    public static String LIZJ() {
        InterfaceC912590ZkM featureManager;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            float fFloatValue = ((Number) featureManager.getFeature("memory_available_rate", Float.valueOf(-1.0f))).floatValue();
            if (fFloatValue > 0.0f) {
                return String.valueOf(1 - fFloatValue);
            }
            return "-1.0f";
        }
        return "-1.0f";
    }

    public static String LIZLLL(RoomSession roomSession) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        if (roomSession != null) {
            LiveZygoteEventHub liveZygoteEventHub = roomSession.LJ;
            if (liveZygoteEventHub != null && (mutableLiveData4 = liveZygoteEventHub.LJIILJJIL) != null) {
                if (Intrinsics.areEqual(mutableLiveData4.getValue(), Boolean.TRUE)) {
                    return "3";
                }
                if (roomSession == null) {
                    return GeckoXAdapter.INVALID_BUCKET_ID;
                }
            }
            LiveZygoteEventHub liveZygoteEventHub2 = roomSession.LJ;
            if (liveZygoteEventHub2 != null && (mutableLiveData3 = liveZygoteEventHub2.LJIILIIL) != null) {
                if (Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.TRUE)) {
                    return "2";
                }
                if (roomSession == null) {
                    return GeckoXAdapter.INVALID_BUCKET_ID;
                }
            }
            LiveZygoteEventHub liveZygoteEventHub3 = roomSession.LJ;
            if (liveZygoteEventHub3 != null && (mutableLiveData2 = liveZygoteEventHub3.LJIIL) != null) {
                if (Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                    return ProfileManager.VERSION;
                }
                if (roomSession == null) {
                    return GeckoXAdapter.INVALID_BUCKET_ID;
                }
            }
            LiveZygoteEventHub liveZygoteEventHub4 = roomSession.LJ;
            if (liveZygoteEventHub4 != null && (mutableLiveData = liveZygoteEventHub4.LJIIJJI) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
                return "0";
            }
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    public static int LIZIZ(RoomError roomError) {
        Intrinsics.checkNotNullParameter(roomError, "roomError");
        EndReason endReason = roomError.LJ;
        if (Intrinsics.areEqual(endReason, EndReason.USER_CLOSE.INSTANCE)) {
            return 1001;
        }
        if (Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER.INSTANCE)) {
            return 1002;
        }
        if (Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE)) {
            return 1003;
        }
        if (Intrinsics.areEqual(endReason, EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE)) {
            return 2001;
        }
        if (Intrinsics.areEqual(endReason, EndReason.SLIDE_OUT.INSTANCE)) {
            return 2002;
        }
        if (Intrinsics.areEqual(endReason, EndReason.FINAL_CLEANUP.INSTANCE)) {
            return 1004;
        }
        if (Intrinsics.areEqual(endReason, EndReason.ENTER_FAILED.INSTANCE)) {
            return 3001;
        }
        if (Intrinsics.areEqual(endReason, EndReason.EMPTY_URL.INSTANCE)) {
            return 3002;
        }
        if (endReason instanceof EndReason.FETCH_FAILED) {
            return 3003;
        }
        EndReason.PLAYER_ERROR player_error = EndReason.PLAYER_ERROR.INSTANCE;
        if (!Intrinsics.areEqual(endReason, player_error)) {
            if (!(endReason instanceof EndReason.LIVE_END) && !(endReason instanceof EndReason.LIVE_END_NO_INTERCEPT)) {
                if (!Intrinsics.areEqual(endReason, player_error)) {
                    if (Intrinsics.areEqual(endReason, EndReason.AUDIENCE_BAN.INSTANCE)) {
                        return 3006;
                    }
                    if (Intrinsics.areEqual(endReason, EndReason.PAD_SPLIT_REPEAT.INSTANCE)) {
                        return 3007;
                    }
                    if (Intrinsics.areEqual(endReason, EndReason.PING_KICK_OUT.INSTANCE)) {
                        return 4001;
                    }
                    if (Intrinsics.areEqual(endReason, EndReason.USER_KICK_OUT.INSTANCE)) {
                        return 4002;
                    }
                    if (Intrinsics.areEqual(endReason, EndReason.WATCHER_KIT_OUT.INSTANCE)) {
                        return 4003;
                    }
                    if (Intrinsics.areEqual(endReason, EndReason.SECRET_KICK_OUT.INSTANCE)) {
                        return 4004;
                    }
                    if (Intrinsics.areEqual(endReason, EndReason.FORCE_LOGIN_CANCEL.INSTANCE)) {
                        return 5001;
                    }
                    if (Intrinsics.areEqual(endReason, EndReason.KICK_OUT_AFTER_LOGIN.INSTANCE)) {
                        return 5002;
                    }
                    if (Intrinsics.areEqual(endReason, EndReason.ROOM_CRASH.INSTANCE)) {
                        return 3008;
                    }
                    return 9999;
                }
                return 3004;
            }
            if (Intrinsics.areEqual(roomError.LJFF, "key_live_end_source")) {
                if (Intrinsics.areEqual(roomError.LJI, "sourceLiveEventShowLiveEndDialogValid") || Intrinsics.areEqual(roomError.LJI, "sourceLiveEventShowLiveEndDialogInvalid") || Intrinsics.areEqual(roomError.LJI, "sourceRoomStatus4")) {
                    return 3005;
                }
                return 4005;
            }
            return 4005;
        }
        return 3004;
    }

    public static void LJ(long j, RoomError roomError, RoomSession roomSession, Map params) {
        LinkedHashMap linkedHashMap;
        int iLIZIZ;
        String strLIZLLL;
        String str;
        IRoomEventHub playerEventHub;
        MutableLiveData<String> playerMediaError;
        String value;
        Object objCreateFailure;
        Map map;
        Object obj;
        Intrinsics.checkNotNullParameter(roomError, "roomError");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!LIZJ.booleanValue()) {
            return;
        }
        try {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(params);
            iLIZIZ = LIZIZ(roomError);
            strLIZLLL = LIZLLL(roomSession);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.h.roo10", "r", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (iLIZIZ == 1004 && Intrinsics.areEqual(strLIZLLL, GeckoXAdapter.INVALID_BUCKET_ID)) {
            return;
        }
        linkedHashMap.put("exit_stage", strLIZLLL);
        C283180Awb c283180Awb = (C283180Awb) ((LinkedHashMap) LIZ).get(Long.valueOf(j));
        if (c283180Awb != null) {
            String str2 = c283180Awb.LIZ;
            String str3 = "-1.0";
            if (str2 == null) {
                str2 = "-1.0";
            }
            linkedHashMap.put("widget_load_fps", str2);
            String str4 = c283180Awb.LIZLLL;
            if (str4 == null) {
                str4 = "-1.0";
            }
            linkedHashMap.put("widget_load_cpu_rate", str4);
            String str5 = c283180Awb.LJ;
            if (str5 == null) {
                str5 = "-1.0";
            }
            linkedHashMap.put("widget_load_mem_rate", str5);
            String str6 = c283180Awb.LIZIZ;
            if (str6 == null) {
                str6 = "-1.0";
            }
            linkedHashMap.put("widget_load_ui_stall_rate", str6);
            String str7 = c283180Awb.LIZJ;
            if (str7 != null) {
                str3 = str7;
            }
            linkedHashMap.put("widget_load_video_stall_rate", str3);
        }
        linkedHashMap.put("exit_cpu_rate", LIZ());
        linkedHashMap.put("exit_mem_rate", LIZJ());
        linkedHashMap.put("exit_reason", String.valueOf(iLIZIZ));
        if (iLIZIZ < 3000) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("exit_type", str);
        linkedHashMap.put("enter_error_code", String.valueOf(roomError.getErrorCode()));
        String str8 = (String) ((LinkedHashMap) LIZIZ).get(Long.valueOf(j));
        if (str8 != null) {
            linkedHashMap.put("vp_cache_enable_trigger", str8);
        }
        if (roomSession != null && (playerEventHub = RoomBaseSessionExtKt.getPlayerEventHub(roomSession)) != null && (playerMediaError = playerEventHub.getPlayerMediaError()) != null && (value = playerMediaError.getValue()) != null) {
            try {
                Gson gson = C0E5W.LIZJ;
                objCreateFailure = null;
                if (gson != null && (map = (Map) gson.fromJson(value, Map.class)) != null && (obj = map.get("error_code")) != null) {
                    linkedHashMap.put("player_error_code", obj.toString());
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.li.ch.h.roo10", "r", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_room_exit_reason", linkedHashMap, Room.class, LiveAdLog.inst(), C274780Aj3.class);
        Result.m1866constructorimpl(Unit.INSTANCE);
        ((LinkedHashMap) LIZ).clear();
        ((LinkedHashMap) LIZIZ).clear();
    }
}
