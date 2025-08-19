package com.bytedance.android.live.broadcast.utils;

import X.C2359291HGy;
import X.C944660aa5;
import X.InterfaceC1485280oe3;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class VideoProbeTraceUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(177));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StatusCode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StatusCode[] $VALUES;
        public static final StatusCode CDN_FAILED;
        public static final StatusCode CDN_SUCCESS;
        public static final StatusCode CREATE_INFO_PHASE;
        public static final StatusCode EXCEED_LIMIT;
        public static final StatusCode LIVECORE_START;
        public static final StatusCode LIVE_CORE_EXCEPTION;
        public static final StatusCode LIVE_CORE_FAIL;
        public static final StatusCode LIVE_CORE_SUCCESS;
        public static final StatusCode READY_TO_START;
        public static final StatusCode RELEASE_BY_CDN;
        public static final StatusCode SPEED_TEST_EXCEPTION;
        public static final StatusCode SPEED_TEST_FAILED;
        public static final StatusCode SPEED_TEST_START;
        public static final StatusCode SPEED_TEST_SUCCESS;
        public static final StatusCode START_LIVE_IN_CDN;
        public static final StatusCode START_LIVE_IN_LAST_RESOLUTION;
        public static final StatusCode START_LIVE_IN_PROBE;
        public static final StatusCode START_LIVE_IN_PROBE_BUT_EXPIRE;
        public static final StatusCode START_LIVE_IN_USER_CHOSEN;
        public static final StatusCode USER_STOP;
        public final int id;
        public final String info;
        public final boolean isLegal;

        public static EnumEntries<StatusCode> getEntries() {
            return $ENTRIES;
        }

        public final int getId() {
            return this.id;
        }

        public final String getInfo() {
            return this.info;
        }

        public final boolean isLegal() {
            return this.isLegal;
        }

        public static StatusCode[] values() {
            return (StatusCode[]) $VALUES.clone();
        }

        static {
            StatusCode statusCode = new StatusCode("CREATE_INFO_PHASE", 0, true, 0, "CREATE_INFO_PHASE");
            CREATE_INFO_PHASE = statusCode;
            StatusCode statusCode2 = new StatusCode("SPEED_TEST_START", 1, true, 1, "SPEED_TEST_START");
            SPEED_TEST_START = statusCode2;
            StatusCode statusCode3 = new StatusCode("SPEED_TEST_SUCCESS", 2, true, 2, "SPEED_TEST_SUCCESS");
            SPEED_TEST_SUCCESS = statusCode3;
            StatusCode statusCode4 = new StatusCode("SPEED_TEST_FAILED", 3, false, 3, "SPEED_TEST_FAILED");
            SPEED_TEST_FAILED = statusCode4;
            StatusCode statusCode5 = new StatusCode("SPEED_TEST_EXCEPTION", 4, false, 4, "SPEED_TEST_EXCEPTION");
            SPEED_TEST_EXCEPTION = statusCode5;
            StatusCode statusCode6 = new StatusCode("LIVECORE_START", 5, true, 5, "LIVECORE_START");
            LIVECORE_START = statusCode6;
            StatusCode statusCode7 = new StatusCode("LIVE_CORE_SUCCESS", 6, true, 6, "LIVE_CORE_SUCCESS");
            LIVE_CORE_SUCCESS = statusCode7;
            StatusCode statusCode8 = new StatusCode("LIVE_CORE_FAIL", 7, false, 7, "LIVE_CORE_FAIL");
            LIVE_CORE_FAIL = statusCode8;
            StatusCode statusCode9 = new StatusCode("USER_STOP", 8, true, 8, "USER_STOP");
            USER_STOP = statusCode9;
            StatusCode statusCode10 = new StatusCode("LIVE_CORE_EXCEPTION", 9, false, 9, "LIVE_CORE_EXCEPTION");
            LIVE_CORE_EXCEPTION = statusCode10;
            StatusCode statusCode11 = new StatusCode("EXCEED_LIMIT", 10, false, 11, "EXCEED_LIMIT");
            EXCEED_LIMIT = statusCode11;
            StatusCode statusCode12 = new StatusCode("RELEASE_BY_CDN", 11, true, 13, "RELEASE_BY_CDN");
            RELEASE_BY_CDN = statusCode12;
            StatusCode statusCode13 = new StatusCode("CDN_SUCCESS", 12, true, 14, "CDN_SUCCESS");
            CDN_SUCCESS = statusCode13;
            StatusCode statusCode14 = new StatusCode("CDN_FAILED", 13, false, 15, "CDN_FAILED");
            CDN_FAILED = statusCode14;
            StatusCode statusCode15 = new StatusCode("READY_TO_START", 14, true, 16, "READY_TO_START");
            READY_TO_START = statusCode15;
            StatusCode statusCode16 = new StatusCode("START_LIVE_IN_CDN", 15, true, 17, "START_LIVE_IN_CDN");
            START_LIVE_IN_CDN = statusCode16;
            StatusCode statusCode17 = new StatusCode("START_LIVE_IN_PROBE", 16, true, 18, "START_LIVE_IN_PROBE");
            START_LIVE_IN_PROBE = statusCode17;
            StatusCode statusCode18 = new StatusCode("START_LIVE_IN_PROBE_BUT_EXPIRE", 17, true, 19, "START_LIVE_IN_PROBE_BUT_EXPIRE");
            START_LIVE_IN_PROBE_BUT_EXPIRE = statusCode18;
            StatusCode statusCode19 = new StatusCode("START_LIVE_IN_USER_CHOSEN", 18, true, 20, "START_LIVE_IN_USER_CHOSEN");
            START_LIVE_IN_USER_CHOSEN = statusCode19;
            StatusCode statusCode20 = new StatusCode("START_LIVE_IN_LAST_RESOLUTION", 19, true, 21, "START_LIVE_IN_LAST_RESOLUTION");
            START_LIVE_IN_LAST_RESOLUTION = statusCode20;
            StatusCode[] statusCodeArr = {statusCode, statusCode2, statusCode3, statusCode4, statusCode5, statusCode6, statusCode7, statusCode8, statusCode9, statusCode10, statusCode11, statusCode12, statusCode13, statusCode14, statusCode15, statusCode16, statusCode17, statusCode18, statusCode19, statusCode20};
            $VALUES = statusCodeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusCodeArr);
        }

        public static StatusCode valueOf(String str) {
            return (StatusCode) Enum.valueOf(StatusCode.class, str);
        }

        public StatusCode(String str, int i, boolean z, int i2, String str2) {
            this.isLegal = z;
            this.id = i2;
            this.info = str2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(Map map) {
        if (map == null) {
            map = new LinkedHashMap();
        }
        LIZ(map);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_take_auto_nettesting_result", map, new Object[0]);
    }

    public static void LIZ(Map map) {
        String currentUserIdStr;
        String serverDeviceId;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        String str = "";
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "";
        }
        map.put("anchor_id", currentUserIdStr);
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext != null && (serverDeviceId = iHostContext.getServerDeviceId()) != null) {
            str = serverDeviceId;
        }
        map.put("device_id", str);
    }

    public static void LJ(StatusCode statusCode, JSONObject jSONObject) {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_VIDEO_PROBE, null, null, null);
        c944660aa5LIZJ.LJ = jSONObject;
        c944660aa5LIZJ.LJFF = true;
        c944660aa5LIZJ.getClass();
        c944660aa5LIZJ.LJIILIIL(1 ^ (statusCode.isLegal() ? 1 : 0));
        c944660aa5LIZJ.LIZJ(statusCode.getInfo());
        c944660aa5LIZJ.LJIILJJIL(statusCode.getInfo());
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LIZJ(StatusCode phase, int i, String msg) throws JSONException {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("live_core_status_code", i);
        jSONObject.put("live_core_status_msg", msg);
        LJ(phase, jSONObject);
    }

    public static void LJI(StatusCode phase, String preScheduleKey, String resolutionKey, String resolutionSource) throws JSONException {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(preScheduleKey, "preScheduleKey");
        Intrinsics.checkNotNullParameter(resolutionKey, "resolutionKey");
        Intrinsics.checkNotNullParameter(resolutionSource, "resolutionSource");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("preScheduleKey", preScheduleKey);
        jSONObject.put("resolutionKey", resolutionKey);
        jSONObject.put("resolutionSource", resolutionSource);
        LJ(phase, jSONObject);
    }

    public static void LIZLLL(String curResolutionKey, String cdnResolutionKey, String lastResolutionKey, boolean z, String probeRecommendResolution, String configExpireTime, Boolean bool) throws JSONException {
        Intrinsics.checkNotNullParameter(curResolutionKey, "curResolutionKey");
        Intrinsics.checkNotNullParameter(cdnResolutionKey, "cdnResolutionKey");
        Intrinsics.checkNotNullParameter(lastResolutionKey, "lastResolutionKey");
        Intrinsics.checkNotNullParameter(probeRecommendResolution, "probeRecommendResolution");
        Intrinsics.checkNotNullParameter(configExpireTime, "configExpireTime");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("curResolutionKey", curResolutionKey);
        jSONObject.put("cdnResolutionKey-createInfoResolutionKey", cdnResolutionKey);
        jSONObject.put("isUseCdn", bool);
        jSONObject.put("lastResolutionKey", lastResolutionKey);
        jSONObject.put("probeRecommendResolution", probeRecommendResolution);
        jSONObject.put("hasChangeResolution", z);
        jSONObject.put("configExpireTime", configExpireTime);
        LJ(StatusCode.READY_TO_START, jSONObject);
    }

    public static void LJFF(StatusCode phase, String preScheduleKey, String scheduleSpeedTestUrl, int i, String speedTestKey, String speedTestUrl, String logId) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(preScheduleKey, "preScheduleKey");
        Intrinsics.checkNotNullParameter(scheduleSpeedTestUrl, "scheduleSpeedTestUrl");
        Intrinsics.checkNotNullParameter(speedTestKey, "speedTestKey");
        Intrinsics.checkNotNullParameter(speedTestUrl, "speedTestUrl");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("preScheduleKey", preScheduleKey);
        jSONObject.put("scheduleSpeedTestUrl", scheduleSpeedTestUrl);
        jSONObject.put("expireTime", String.valueOf(i));
        jSONObject.put("speedTestKey", speedTestKey);
        jSONObject.put("speedTestUrl", speedTestUrl);
        jSONObject.put("speed_test_log_id", logId);
        LJ(phase, jSONObject);
    }
}
