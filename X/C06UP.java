package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06UP, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06UP {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final Map<Long, HashMap<String, String>> LIZJ;

    static {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.06US
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.booleanValue();
        Boolean value2 = new SSettingKey<Boolean>() { // from class: X.06UR
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        LIZIZ = value2.booleanValue();
        LIZJ = new LinkedHashMap();
    }

    public static void LJFF(long j) throws NumberFormatException {
        long j2;
        long j3;
        String str;
        InterfaceC1162304Zu interfaceC1162304Zu;
        String str2;
        if (!LIZIZ) {
            return;
        }
        Map<Long, HashMap<String, String>> map = LIZJ;
        HashMap logMap = (HashMap) ((LinkedHashMap) map).get(Long.valueOf(j));
        if (logMap != null && !logMap.isEmpty()) {
            Intrinsics.checkNotNullParameter(logMap, "logMap");
            if (TextUtils.isEmpty((CharSequence) logMap.get("p0_comp_duration"))) {
                logMap.put("p0_comp_finished", "0");
            } else {
                logMap.put("p0_comp_finished", ProfileManager.VERSION);
            }
            if (TextUtils.isEmpty((CharSequence) logMap.get("first_frame_duration"))) {
                logMap.put("first_frame_finished", "0");
            } else {
                logMap.put("first_frame_finished", ProfileManager.VERSION);
            }
            String str3 = (String) logMap.get("p0_comp_duration");
            if (str3 != null) {
                j2 = Long.parseLong(str3);
            } else {
                j2 = -1;
            }
            String str4 = (String) logMap.get("first_frame_duration");
            if (str4 != null) {
                j3 = Long.parseLong(str4);
            } else {
                j3 = -1;
            }
            if (j2 >= 0 && j3 >= 0) {
                logMap.put("first_screen_duration", String.valueOf(Math.max(j2, j3)));
                logMap.put("first_screen_finished", ProfileManager.VERSION);
            } else {
                logMap.put("first_screen_finished", "0");
            }
            if (C06UT.LIZJ() && (str2 = (String) logMap.get("fs_comp_duration")) != null) {
                long j4 = Long.parseLong(str2);
                if (j4 >= 0 && j3 >= 0) {
                    logMap.put("first_screen_real_duration", String.valueOf(Math.max(j4, j3)));
                }
            }
            MiddlewareRoomContext middlewareRoomContextLIZIZ = C313670CBe.LIZIZ();
            if (middlewareRoomContextLIZIZ != null && middlewareRoomContextLIZIZ.LLFZ()) {
                str = "vs";
            } else {
                MiddlewareRoomContext middlewareRoomContextLIZIZ2 = C313670CBe.LIZIZ();
                if (middlewareRoomContextLIZIZ2 != null && middlewareRoomContextLIZIZ2.isMediaRoom()) {
                    str = "media";
                } else {
                    MiddlewareRoomContext middlewareRoomContextLIZIZ3 = C313670CBe.LIZIZ();
                    if (middlewareRoomContextLIZIZ3 != null && middlewareRoomContextLIZIZ3.getRoom().getValue().isGameRoom() == 1) {
                        str = "game";
                    } else if (C06UT.LIZLLL()) {
                        str = "multi";
                    } else {
                        MiddlewareRoomContext middlewareRoomContextLIZIZ4 = C313670CBe.LIZIZ();
                        if (middlewareRoomContextLIZIZ4 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) middlewareRoomContextLIZIZ4.n5.LIZ(middlewareRoomContextLIZIZ4, MiddlewareRoomContext.z8[137])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
                            str = "multi_pk";
                        } else {
                            str = "common";
                        }
                    }
                }
            }
            logMap.put("live_scene_type", str);
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if (filter != null && filter.getMap() != null) {
                String str5 = "";
                if (filter.getMap().containsKey("enter_from_merge")) {
                    String str6 = filter.getMap().get("enter_from_merge");
                    if (str6 == null) {
                        str6 = "";
                    }
                    logMap.put("enter_from_merge", str6);
                }
                if (filter.getMap().containsKey("enter_method")) {
                    String str7 = filter.getMap().get("enter_method");
                    if (str7 == null) {
                        str7 = "";
                    }
                    logMap.put("enter_method", str7);
                }
                if (filter.getMap().containsKey("action_type")) {
                    String str8 = filter.getMap().get("action_type");
                    if (str8 != null) {
                        str5 = str8;
                    }
                    logMap.put("action_type", str5);
                }
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_live_first_screen", logMap, Room.class, C274780Aj3.class);
            new SSettingKey<Boolean>() { // from class: X.06UQ
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue();
            map.remove(Long.valueOf(j));
        }
    }

    public static void LIZIZ(long j, String duration) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        if (LIZ && !TextUtils.isEmpty(duration)) {
            Map<Long, HashMap<String, String>> map = LIZJ;
            HashMap<String, String> map2 = (HashMap) ((LinkedHashMap) map).get(Long.valueOf(j));
            if (map2 == null) {
                map2 = new HashMap<>();
                map.put(Long.valueOf(j), map2);
            }
            map2.put("activity_create", duration);
        }
    }

    public static void LIZJ(long j, String duration) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        if (LIZ && !TextUtils.isEmpty(duration)) {
            Map<Long, HashMap<String, String>> map = LIZJ;
            HashMap<String, String> map2 = (HashMap) ((LinkedHashMap) map).get(Long.valueOf(j));
            if (map2 == null) {
                map2 = new HashMap<>();
                map.put(Long.valueOf(j), map2);
            }
            map2.put("fs_load_start_duration", duration);
        }
    }

    public static void LJ(long j, String duration) {
        Intrinsics.checkNotNullParameter(duration, "duration");
        if (LIZ && !TextUtils.isEmpty(duration)) {
            Map<Long, HashMap<String, String>> map = LIZJ;
            HashMap<String, String> map2 = (HashMap) ((LinkedHashMap) map).get(Long.valueOf(j));
            if (map2 == null) {
                map2 = new HashMap<>();
                map.put(Long.valueOf(j), map2);
            }
            map2.put("room_context_init", duration);
        }
    }

    public static void LIZ(long j, Map map) throws NumberFormatException {
        if (C06UT.LIZJ()) {
            if (!TextUtils.isEmpty((CharSequence) map.get("fs_comp_duration")) && !TextUtils.isEmpty((CharSequence) map.get("p0_comp_duration")) && !TextUtils.isEmpty((CharSequence) map.get("first_frame_duration"))) {
                LJFF(j);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty((CharSequence) map.get("p0_comp_duration")) || TextUtils.isEmpty((CharSequence) map.get("first_frame_duration"))) {
            return;
        }
        LJFF(j);
    }

    public static void LIZLLL(long j, String duration) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(duration, "duration");
        if (LIZ && !TextUtils.isEmpty(duration)) {
            Map<Long, HashMap<String, String>> map = LIZJ;
            HashMap<String, String> map2 = (HashMap) ((LinkedHashMap) map).get(Long.valueOf(j));
            if (map2 == null) {
                map2 = new HashMap<>();
                map.put(Long.valueOf(j), map2);
            }
            map2.put("p0_comp_duration", duration);
            LIZ(j, map2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the P0Widget load duration:::   ");
            sb.append(duration);
            ALogger.w("FSWidget", StringBuilderCache.release(sb));
        }
    }
}
