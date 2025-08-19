package X;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.perftools.BroadcastKevaHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0ng7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448120ng7 {
    public static ActivityManager LIZ;
    public static final SimpleDateFormat LIZIZ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss_SSS", Locale.CHINA);

    public static void LIZLLL() {
        PluginProperty<Map<String, String>> pluginProperty = LivePluginProperties.LIVE_BROADCAST_CONTINUE_DIALOG_SHOW_COUNT;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, linkedHashMap);
    }

    public static void LIZJ() {
        Keva keva = BroadcastKevaHelper.LIZ;
        Keva keva2 = BroadcastKevaHelper.LIZ;
        keva2.erase("performance_key");
        keva2.erase("device_mem_key");
        keva2.erase("trim_level_key");
    }

    public static void LJIIIIZZ() {
        PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_LAST_START_LIVE_TIMESTAMP;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, 0L);
        PluginProperty<Long> pluginProperty2 = LivePluginProperties.LIVE_LAST_START_LIVE_ROOM_ID;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, 0L);
        PluginProperty<Integer> pluginProperty3 = LivePluginProperties.LIVE_LAST_START_LIVE_PROCESS_ID;
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, 0);
        PluginProperty<String> pluginProperty4 = LivePluginProperties.LIVE_LAST_START_LIVE_SCENE;
        pluginProperty4.getClass();
        C289910BHu.LJ(pluginProperty4, "");
    }

    public static Map LJI() {
        Iterator<String> itKeys;
        boolean z;
        Iterator<String> itKeys2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectLIZ = BroadcastKevaHelper.LIZ("performance_key");
        if (jSONObjectLIZ != null && (itKeys2 = jSONObjectLIZ.keys()) != null) {
            while (itKeys2.hasNext()) {
                String next = itKeys2.next();
                try {
                    linkedHashMap.put(next, jSONObjectLIZ.optString(next, ""));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.mon.exi", "gper", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        JSONObject jSONObjectLIZ2 = BroadcastKevaHelper.LIZ("device_mem_key");
        if (jSONObjectLIZ2 != null && (itKeys = jSONObjectLIZ2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next2 = itKeys.next();
                try {
                    String strOptString = jSONObjectLIZ2.optString(next2, "");
                    if (strOptString != null && strOptString.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        linkedHashMap.put(next2, jSONObjectLIZ2.optString(next2, ""));
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.mon.exi", "gper", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        String strLIZIZ = BroadcastKevaHelper.LIZIZ("trim_level_key");
        if (strLIZIZ != null) {
            linkedHashMap.put("pause_trim_level", strLIZIZ);
        }
        return linkedHashMap;
    }

    public static void LJII(Context context) {
        ApplicationExitInfo applicationExitInfoLJ;
        byte[] processStateSummary;
        LiveMode liveMode;
        if (Build.VERSION.SDK_INT >= 30 && (applicationExitInfoLJ = LJ(context, true)) != null && (processStateSummary = applicationExitInfoLJ.getProcessStateSummary()) != null && processStateSummary.length > 2 && processStateSummary[0] == 66 && processStateSummary[1] == 66) {
            Map<String, String> mapLJFF = LJFF(applicationExitInfoLJ);
            String first = LivePluginProperties.LIVE_LEAST_STRT_LIVE_ROOM_PROCESS_ID.LIZ().getFirst();
            Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(first);
            if (longOrNull != null) {
                long jLongValue = longOrNull.longValue();
                if (jLongValue > 0) {
                    LIZ(context, jLongValue, mapLJFF, applicationExitInfoLJ);
                }
            }
            byte b = processStateSummary[2];
            if (LiveMode.values().length >= b) {
                liveMode = LiveMode.values()[b];
            } else {
                liveMode = LiveMode.UNDEFINED;
            }
            mapLJFF.put("live_mode", liveMode.sceneName);
            mapLJFF.put("report_time", "sdk_init");
            C2359291HGy.LIZLLL().sendLog("ttlive_start_live_exit", mapLJFF, new Object[0]);
            LJIIIIZZ();
        }
    }

    public static Map LJFF(ApplicationExitInfo applicationExitInfo) {
        Object obj;
        Integer num;
        String str = ProfileManager.VERSION;
        int reason = applicationExitInfo.getReason();
        ActivityManager activityManager = null;
        int iIntValue = 0;
        try {
            Method declaredMethod = applicationExitInfo.getClass().getDeclaredMethod("getSubReason", new Class[0]);
            Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, applicationExitInfo, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Integer) {
                num = (Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            } else {
                num = null;
            }
            if (num != null) {
                iIntValue = num.intValue();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.mon.exi", "gp", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (LIZ == null) {
            Object systemService = C442650HHg.LIZ().getSystemService("activity");
            if (systemService instanceof ActivityManager) {
                activityManager = (ActivityManager) systemService;
            }
            LIZ = activityManager;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager2 = LIZ;
        if (activityManager2 != null) {
            activityManager2.getMemoryInfo(memoryInfo);
        }
        linkedHashMap.put("room_id", LivePluginProperties.LIVE_LAST_START_LIVE_ROOM_ID.LIZ().toString());
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, String.valueOf(reason));
        linkedHashMap.put("exit_time", LIZIZ.format(Long.valueOf(applicationExitInfo.getTimestamp())));
        linkedHashMap.put("exit_timestamp", String.valueOf(applicationExitInfo.getTimestamp()));
        String description = applicationExitInfo.getDescription();
        String str2 = "";
        if (description == null) {
            description = "";
        }
        linkedHashMap.put("desc", description);
        String strValueOf = String.valueOf(applicationExitInfo.getStatus());
        if (strValueOf != null) {
            str2 = strValueOf;
        }
        linkedHashMap.put("exit_status", str2);
        linkedHashMap.put("sub_reason", String.valueOf(iIntValue));
        linkedHashMap.put("pss", String.valueOf(applicationExitInfo.getPss()));
        linkedHashMap.put("rss", String.valueOf(applicationExitInfo.getRss()));
        linkedHashMap.put("total_mem", String.valueOf(memoryInfo.totalMem / 1024));
        long timestamp = applicationExitInfo.getTimestamp();
        Long lLIZ = LivePluginProperties.LIVE_LAST_START_LIVE_TIMESTAMP.LIZ();
        Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
        linkedHashMap.put("duration", String.valueOf(timestamp - lLIZ.longValue()));
        linkedHashMap.put(Scene.SCENE_SERVICE, LivePluginProperties.LIVE_LAST_START_LIVE_SCENE.LIZ());
        if (!ActivityManager.isLowMemoryKillReportSupported()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("support_low_mem", obj);
        linkedHashMap.put("importance", String.valueOf(applicationExitInfo.getImportance()));
        if (applicationExitInfo.getPid() != Process.myPid()) {
            str = "0";
        }
        linkedHashMap.put("is_same_process", str);
        linkedHashMap.putAll(LJI());
        return linkedHashMap;
    }

    public static void LJIIIZ(boolean z, LiveMode liveMode) {
        int iOrdinal;
        ActivityManager activityManager;
        if (C944830aaM.LIZ.getValue().booleanValue() && Build.VERSION.SDK_INT >= 30) {
            byte[] bArr = null;
            if (LIZ == null) {
                Object systemService = C442650HHg.LIZ().getSystemService("activity");
                if (systemService instanceof ActivityManager) {
                    activityManager = (ActivityManager) systemService;
                } else {
                    activityManager = null;
                }
                LIZ = activityManager;
            }
            if (z) {
                bArr = new byte[3];
                bArr[0] = 66;
                bArr[1] = 66;
                if (liveMode == null) {
                    iOrdinal = LiveMode.UNDEFINED.ordinal();
                } else {
                    iOrdinal = liveMode.ordinal();
                }
                bArr[2] = (byte) iOrdinal;
            }
            try {
                ActivityManager activityManager2 = LIZ;
                if (activityManager2 != null) {
                    activityManager2.setProcessStateSummary(bArr);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.mon.exi", "uprsta1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static ApplicationExitInfo LJ(Context context, boolean z) {
        Object next;
        Context contextLIZ = context;
        if (contextLIZ == null) {
            contextLIZ = C442650HHg.LIZ();
        }
        if (contextLIZ == null) {
            if (!z) {
                C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_GET_APP_EXIT_INFO_ERROR, null, null, null);
                c944660aa5LIZJ.LJIILIIL(-999);
                c944660aa5LIZJ.LJIIIIZZ("context null", "status_msg");
                c944660aa5LIZJ.LJIILJJIL("context_null");
                c944660aa5LIZJ.LIZ().LIZ();
            }
            return null;
        }
        try {
            Object systemService = contextLIZ.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            String packageName = contextLIZ.getPackageName();
            Integer value = new SSettingKey<Integer>() { // from class: X.04UI
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) systemService).getHistoricalProcessExitReasons(packageName, 0, value.intValue());
            Intrinsics.checkNotNullExpressionValue(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
            Iterator<T> it = historicalProcessExitReasons.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((ApplicationExitInfo) next).getProcessName(), contextLIZ.getPackageName())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) next;
            if (applicationExitInfo == null && !z) {
                C944660aa5 c944660aa5LIZJ2 = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_GET_APP_EXIT_INFO_ERROR, null, null, null);
                c944660aa5LIZJ2.LJIILIIL(-999);
                c944660aa5LIZJ2.LJIILJJIL("not_find");
                c944660aa5LIZJ2.LIZJ(String.valueOf(historicalProcessExitReasons.size()));
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(historicalProcessExitReasons, 10));
                Iterator<T> it2 = historicalProcessExitReasons.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((ApplicationExitInfo) it2.next()).getProcessName());
                }
                c944660aa5LIZJ2.LJIIIIZZ(CollectionsKt___CollectionsKt.joinToString$default(arrayList, "_", null, null, 0, null, null, 62, null), "process_name_list");
                c944660aa5LIZJ2.LIZ().LIZ();
            }
            return applicationExitInfo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.mon.exi", "glasapp2exii", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("NewBroadcastMonitor", th);
            if (!z) {
                C944660aa5 c944660aa5LIZJ3 = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_GET_APP_EXIT_INFO_ERROR, null, null, null);
                c944660aa5LIZJ3.LJIILL(th);
                c944660aa5LIZJ3.LJIILIIL(-999);
                c944660aa5LIZJ3.LJ("is_app_init", "0");
                c944660aa5LIZJ3.LIZ().LIZ();
            }
            return null;
        }
    }

    public static Map LIZIZ(long j, Map map, Room room) throws NumberFormatException {
        String str;
        String str2 = (String) map.get(MiPushCommandMessage.KEY_REASON);
        String str3 = "0";
        if (str2 == null) {
            str2 = "0";
        }
        int i = Integer.parseInt(str2);
        PluginProperty<Map<String, String>> pluginProperty = LivePluginProperties.LIVE_BROADCAST_CONTINUE_DIALOG_SHOW_COUNT;
        String str4 = pluginProperty.LIZ().get(String.valueOf(j));
        if (str4 == null) {
            str4 = "0";
        }
        int i2 = Integer.parseInt(str4) + 1;
        C289910BHu.LJ(pluginProperty, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(String.valueOf(j), String.valueOf(i2))));
        Map mapLJI = LJI();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        Object obj = map.get("exit_timestamp");
        String str5 = "";
        if (obj == null) {
            obj = "";
        }
        linkedHashMap.put("exit_time", obj);
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, String.valueOf(i));
        linkedHashMap.put("room_id", String.valueOf(j));
        linkedHashMap.put("show_count", String.valueOf(i2));
        if (room != null) {
            linkedHashMap.put("duration", String.valueOf(room.getLastPingTime() - room.getCreateTime()));
            linkedHashMap.put("time_after_last_ping", String.valueOf((System.currentTimeMillis() / 1000) - room.getLastPingTime()));
            linkedHashMap.put("room_status", String.valueOf(room.getStatus()));
            if (room.withLinkMic) {
                str3 = ProfileManager.VERSION;
            }
            linkedHashMap.put("with_link_mic", str3);
            linkedHashMap.put("link_mic_layout", String.valueOf(room.getLinkMicLayout()));
            Map<String, String> map2 = room.anchorAbMap;
            if (map2 != null && (str = map2.get("audience_linkmic_continue")) != null) {
                str5 = str;
            }
            linkedHashMap.put("audience_linkmic_continue", str5);
        }
        linkedHashMap.put(Scene.SCENE_SERVICE, LivePluginProperties.LIVE_LAST_START_LIVE_SCENE.LIZ());
        Pair<String, String> pairLIZ = LivePluginProperties.LJI.LIZ();
        if (Intrinsics.areEqual(String.valueOf(j), pairLIZ.getFirst())) {
            linkedHashMap.put("close_room_error_code", pairLIZ.getSecond());
        }
        linkedHashMap.putAll(mapLJI);
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r16, long r17, java.util.Map r19, android.app.ApplicationExitInfo r20) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1448120ng7.LIZ(android.content.Context, long, java.util.Map, android.app.ApplicationExitInfo):void");
    }
}
