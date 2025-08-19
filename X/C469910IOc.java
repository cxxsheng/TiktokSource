package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469910IOc {
    public final ConcurrentMap<String, ConcurrentMap<String, Object>> LIZ = new ConcurrentHashMap();
    public final ConcurrentMap<String, Object> LIZIZ = new ConcurrentHashMap();
    public final Queue<Map<String, Object>> LIZJ = new ConcurrentLinkedQueue();

    public static Map<String, Object> LIZ(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() instanceof Map) {
                map2.put(entry.getKey(), LIZ((Map) entry.getValue()));
            } else if (entry.getValue() instanceof AtomicInteger) {
                map2.put(entry.getKey(), Integer.valueOf(((AtomicInteger) entry.getValue()).get()));
            } else {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        return map2;
    }

    public static ConcurrentMap<String, Object> LIZLLL(ConcurrentMap<String, Object> concurrentMap, String str) {
        concurrentMap.putIfAbsent(str, new ConcurrentHashMap());
        return (ConcurrentMap) concurrentMap.get(str);
    }

    public static Map LIZJ(int i, String str) {
        try {
            JSONObject jSONObject = new JSONObject(C0IOV.LIZ.LJIIIZ().popLogData(i, str));
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next));
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i("StrategyEvent", "traceId: " + str + ", type: " + i + ", gotten log data: " + map);
            }
            return map;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.str1.str2", "pop1ld", "org/json/JSONException", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("StrategyEvent", "event log parse failed: " + e);
                return null;
            }
            return null;
        }
    }

    public final void LIZIZ(int i, int i2, String str, String str2) {
        ConcurrentMap<String, Object> concurrentMap;
        Object jSONObject;
        if (!TextUtils.isEmpty(str) && !"unknown".equalsIgnoreCase(str)) {
            ((ConcurrentHashMap) this.LIZ).putIfAbsent(str, new ConcurrentHashMap());
            concurrentMap = (ConcurrentMap) ((ConcurrentHashMap) this.LIZ).get(str);
        } else {
            concurrentMap = this.LIZIZ;
        }
        if (i == 2021) {
            if (str2 == null) {
                return;
            }
            try {
                LIZLLL(concurrentMap, "st_preload_decision2").put("info", new JSONObject(str2));
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.str1.str2", "eimp", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LOG_KEY_PRELOAD_DECISION_INFO2:\n");
                sb.append(e);
                TTVideoEngineLog.w("StrategyEvent", StringBuilderCache.release(sb));
                LIZLLL(concurrentMap, "st_preload_decision2").put("info", str2);
                return;
            }
        }
        switch (i) {
            case Constants.ASSEMBLE_PUSH_RETRY_INTERVAL /* 2000 */:
                concurrentMap.putIfAbsent("st_play_task_op", new ConcurrentHashMap());
                ConcurrentMap concurrentMap2 = (ConcurrentMap) concurrentMap.get("st_play_task_op");
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                if (i2 != 6) {
                                    if (i2 != 7) {
                                        switch (i2) {
                                            case 100:
                                                concurrentMap2.put("seek_label", str2);
                                                break;
                                            case 101:
                                                try {
                                                } catch (NumberFormatException e2) {
                                                    e = e2;
                                                }
                                                try {
                                                    concurrentMap2.put("first_block_decision_time", Long.valueOf(Long.parseLong(str2)));
                                                    break;
                                                } catch (NumberFormatException e3) {
                                                    e = e3;
                                                    CatcherTrace.reportThrowable(e, "c.s.tt.str1.str2", "eimp", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("PLAY_TASK_FIRST_BLOCK_DECISION_TIME:\n");
                                                        sb2.append(e);
                                                        TTVideoEngineLog.e("StrategyEvent", StringBuilderCache.release(sb2));
                                                    }
                                                    concurrentMap2.put("first_block_decision_time", str2);
                                                    return;
                                                }
                                            case 102:
                                                try {
                                                    try {
                                                        concurrentMap2.put("first_block_exec_time", Long.valueOf(Long.parseLong(str2)));
                                                        break;
                                                    } catch (NumberFormatException e4) {
                                                        e = e4;
                                                        CatcherTrace.reportThrowable(e, "c.s.tt.str1.str2", "eimp", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                                            StringBuilder sb3 = StringBuilderCache.get();
                                                            sb3.append("PLAY_TASK_FIRST_BLOCK_EXEC_TIME:\n");
                                                            sb3.append(e);
                                                            TTVideoEngineLog.e("StrategyEvent", StringBuilderCache.release(sb3));
                                                        }
                                                        concurrentMap2.put("first_block_exec_time", str2);
                                                        return;
                                                    }
                                                } catch (NumberFormatException e5) {
                                                    e = e5;
                                                }
                                            case 103:
                                                try {
                                                } catch (NumberFormatException e6) {
                                                    e = e6;
                                                }
                                                try {
                                                    concurrentMap2.put("est_play", Long.valueOf(Long.parseLong(str2)));
                                                    break;
                                                } catch (NumberFormatException e7) {
                                                    e = e7;
                                                    CatcherTrace.reportThrowable(e, "c.s.tt.str1.str2", "eimp", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append("EST_PLAYTIME:\n");
                                                        sb4.append(e);
                                                        TTVideoEngineLog.e("StrategyEvent", StringBuilderCache.release(sb4));
                                                    }
                                                    concurrentMap2.put("est_play", str2);
                                                    return;
                                                }
                                            case 104:
                                                concurrentMap2.put("smart_level", str2);
                                                break;
                                        }
                                    } else if (str2 == null) {
                                        TTVideoEngineLog.e("StrategyEvent", "PLAY_TASK_SAFE_FACTOR");
                                        break;
                                    } else {
                                        try {
                                            concurrentMap2.put("safe_factor", new JSONObject(str2));
                                            break;
                                        } catch (JSONException e8) {
                                            CatcherTrace.reportThrowable(e8, "c.s.tt.str1.str2", "eimp", "org/json/JSONException", ProfileManager.VERSION);
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("PLAY_TASK_SAFE_FACTOR:\n");
                                            sb5.append(e8);
                                            TTVideoEngineLog.w("StrategyEvent", StringBuilderCache.release(sb5));
                                            concurrentMap2.put("safe_factor", str2);
                                            return;
                                        }
                                    }
                                } else if (str2 == null) {
                                    TTVideoEngineLog.e("StrategyEvent", "PLAY_TASK_TARGET_BUFFER");
                                    break;
                                } else {
                                    try {
                                        concurrentMap2.put("target_buffer", new JSONObject(str2));
                                        break;
                                    } catch (JSONException e9) {
                                        CatcherTrace.reportThrowable(e9, "c.s.tt.str1.str2", "eimp", "org/json/JSONException", ProfileManager.VERSION);
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("PLAY_TASK_TARGET_BUFFER:\n");
                                        sb6.append(e9);
                                        TTVideoEngineLog.w("StrategyEvent", StringBuilderCache.release(sb6));
                                        concurrentMap2.put("target_buffer", str2);
                                        return;
                                    }
                                }
                            } else if (str2 == null) {
                                TTVideoEngineLog.e("StrategyEvent", "PLAY_TASK_RANGE_DURATION: logInfo is null");
                                break;
                            } else {
                                try {
                                    concurrentMap2.put("range_dur", new JSONObject(str2));
                                    break;
                                } catch (JSONException e10) {
                                    CatcherTrace.reportThrowable(e10, "c.s.tt.str1.str2", "eimp", "org/json/JSONException", ProfileManager.VERSION);
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("PLAY_TASK_RANGE_DURATION:\n");
                                    sb7.append(e10);
                                    TTVideoEngineLog.w("StrategyEvent", StringBuilderCache.release(sb7));
                                    concurrentMap2.put("range_dur", str2);
                                    return;
                                }
                            }
                        } else {
                            concurrentMap2.putIfAbsent("range", new AtomicInteger());
                            ((AtomicInteger) concurrentMap2.get("range")).incrementAndGet();
                            break;
                        }
                    } else {
                        concurrentMap2.putIfAbsent("resume", new AtomicInteger());
                        ((AtomicInteger) concurrentMap2.get("resume")).incrementAndGet();
                        break;
                    }
                } else {
                    concurrentMap2.putIfAbsent("pause", new AtomicInteger());
                    ((AtomicInteger) concurrentMap2.get("pause")).incrementAndGet();
                    break;
                }
                break;
            case 2001:
                if (!TextUtils.isEmpty(str2)) {
                    LIZLLL(this.LIZIZ, "st_preload").put("name", str2);
                    break;
                }
                break;
            case 2002:
                LIZLLL(concurrentMap, "st_buf_dur").put("rebuf_dur_init", Integer.valueOf(i2));
                break;
            case 2003:
                ConcurrentMap<String, Object> concurrentMapLIZLLL = LIZLLL(concurrentMap, "st_buf_dur");
                concurrentMapLIZLLL.put("startup_buf_dur", Integer.valueOf(i2));
                if (str2 != null) {
                    try {
                    } catch (JSONException e11) {
                        e = e11;
                    }
                    try {
                        concurrentMapLIZLLL.put("startup_cache", new JSONObject(str2));
                        break;
                    } catch (JSONException e12) {
                        e = e12;
                        CatcherTrace.reportThrowable(e, "c.s.tt.str1.str2", "eimp", "org/json/JSONException", ProfileManager.VERSION);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("LOG_KEY_STARTUP_CACHE_SIZE:\n");
                        sb8.append(e);
                        TTVideoEngineLog.w("StrategyEvent", StringBuilderCache.release(sb8));
                        concurrentMapLIZLLL.put("startup_cache", str2);
                        return;
                    }
                }
                break;
            case 2004:
                LIZLLL(concurrentMap, "st_preload_personalized").put("preload_personalized_option", Integer.valueOf(i2));
                break;
            case 2005:
                LIZLLL(concurrentMap, "st_preload_personalized").put("watch_duration_label", Integer.valueOf(i2));
                break;
            case 2006:
                LIZLLL(concurrentMap, "st_preload_personalized").put("stall_label", Integer.valueOf(i2));
                break;
            case 2007:
                LIZLLL(concurrentMap, "st_preload_personalized").put("first_frame_label", Integer.valueOf(i2));
                break;
            case 2008:
                LIZLLL(concurrentMap, "st_adaptive_range").put("enabled", Integer.valueOf(i2));
                break;
            case 2009:
                if (str2 == null) {
                    TTVideoEngineLog.e("StrategyEvent", "EVENT_ADAPTIVE_RANGE_BUFFER: logInfo is null");
                    break;
                } else {
                    try {
                        jSONObject = new JSONObject(str2);
                    } catch (JSONException e13) {
                        CatcherTrace.reportThrowable(e13, "c.s.tt.str1.str2", "eimp", "org/json/JSONException", ProfileManager.VERSION);
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("EVENT_ADAPTIVE_RANGE_BUFFER:\n");
                        sb9.append(e13);
                        TTVideoEngineLog.w("StrategyEvent", StringBuilderCache.release(sb9));
                        jSONObject = str2;
                    }
                    LIZLLL(concurrentMap, "st_adaptive_range").put("buffer_log", jSONObject);
                    break;
                }
            case 2010:
                concurrentMap.put("st_remaining_buf_dur", Integer.valueOf(i2));
                break;
            case 2011:
                Map map = (Map) concurrentMap.get("st_buf_dur");
                if (map != null) {
                    Integer num = (Integer) map.get("diff_ret_count");
                    if (num == null) {
                        num = 0;
                    }
                    map.put("diff_ret_count", Integer.valueOf(num.intValue() + i2));
                    break;
                }
                break;
            case 2012:
                try {
                    concurrentMap.put("st_preload_finished_time", Long.valueOf(Long.parseLong(str2)));
                    break;
                } catch (NumberFormatException e14) {
                    CatcherTrace.reportThrowable(e14, "c.s.tt.str1.str2", "eimp", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("EVENT_PLAY_RELATED_PRELOAD_FINISHED:\n");
                        sb10.append(e14);
                        TTVideoEngineLog.e("StrategyEvent", StringBuilderCache.release(sb10));
                    }
                    concurrentMap.put("st_preload_finished_time", str2);
                    return;
                }
            case 2013:
                ConcurrentMap<String, Object> concurrentMapLIZLLL2 = LIZLLL(concurrentMap, "st_band_range");
                concurrentMapLIZLLL2.put("current_bandwidth", Integer.valueOf(i2));
                try {
                    concurrentMapLIZLLL2.put("band_bitrate_ratio", Float.valueOf(Float.parseFloat(str2)));
                    break;
                } catch (NumberFormatException e15) {
                    CatcherTrace.reportThrowable(e15, "c.s.tt.str1.str2", "eimp", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("LOG_KEY_BANDWIDTH_BITRATE_RATIO:\n");
                        sb11.append(e15);
                        TTVideoEngineLog.e("StrategyEvent", StringBuilderCache.release(sb11));
                    }
                    concurrentMapLIZLLL2.put("band_bitrate_ratio", str2);
                    return;
                }
            case 2014:
                ((ConcurrentHashMap) this.LIZIZ).put("st_common", Collections.singletonMap("module_activated", Integer.valueOf(i2)));
                break;
            case 2015:
                if (str2 != null) {
                    try {
                        LIZLLL(concurrentMap, "st_preload_decision").put("info", new JSONObject(str2));
                        break;
                    } catch (JSONException e16) {
                        CatcherTrace.reportThrowable(e16, "c.s.tt.str1.str2", "eimp", "org/json/JSONException", ProfileManager.VERSION);
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("LOG_KEY_PRELOAD_DECISION_INFO:\n");
                        sb12.append(e16);
                        TTVideoEngineLog.w("StrategyEvent", StringBuilderCache.release(sb12));
                        LIZLLL(concurrentMap, "st_preload_decision").put("info", str2);
                        return;
                    }
                }
                break;
            case 2016:
                LIZLLL(concurrentMap, "st_buf_dur").put("lc_version", Integer.valueOf(i2));
                break;
            case 2017:
                LIZLLL(concurrentMap, "st_buf_dur").put("sliding_window", Integer.valueOf(i2));
                break;
            case 2018:
                if (!TextUtils.isEmpty(str2)) {
                    LIZLLL(this.LIZIZ, "st_preload").put(Scene.SCENE_SERVICE, str2);
                    break;
                }
                break;
        }
    }
}
