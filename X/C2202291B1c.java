package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelLaunchState;
import java.util.HashMap;

/* renamed from: X.1B1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202291B1c {
    public static boolean LIZLLL;
    public static final HashMap<String, String> LIZ = new HashMap<>();
    public static String LIZIZ = "";
    public static final HashMap<String, Long> LIZJ = new HashMap<>();
    public static final HashMap<String, String> LJ = new HashMap<>();

    public static void LIZLLL() {
        HashMap<String, Long> map;
        Long l;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        long jLongValue7;
        long jLongValue8;
        if (!LIZLLL && (l = (map = LIZJ).get("FRAGMENT_CREATE")) != null) {
            long jLongValue9 = l.longValue();
            Long l2 = map.get("FRAGMENT_GET");
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = Long.MAX_VALUE;
            }
            long jMin = Math.min(jLongValue, jLongValue9);
            Long l3 = map.get("DATA_LOAD");
            if (l3 != null) {
                jLongValue2 = l3.longValue();
            } else {
                jLongValue2 = jMin;
            }
            Long l4 = map.get("CACHE_DATA_BACK");
            if (l4 != null) {
                jLongValue3 = l4.longValue();
            } else {
                jLongValue3 = jMin;
            }
            Long l5 = map.get("DATA_BACK");
            if (l5 != null) {
                jLongValue4 = l5.longValue();
            } else {
                jLongValue4 = jMin;
            }
            Long l6 = map.get("DATA_HANDLED");
            if (l6 != null) {
                jLongValue5 = l6.longValue();
            } else {
                jLongValue5 = jMin;
            }
            Long l7 = map.get("SKY_LIGHT_INIT");
            if (l7 != null) {
                jLongValue6 = l7.longValue();
            } else {
                jLongValue6 = jMin;
            }
            Long l8 = map.get("SKY_LIGHT_PREFETCH");
            if (l8 != null) {
                jLongValue7 = l8.longValue();
            } else {
                jLongValue7 = jMin;
            }
            Long l9 = map.get("SKY_LIGHT_RENDER_FINISH");
            if (l9 != null) {
                jLongValue8 = l9.longValue();
            } else {
                jLongValue8 = jMin;
            }
            Long l10 = map.get("SKY_LIGHT_SHOW");
            if (l10 != null) {
                long jLongValue10 = l10.longValue();
                Long l11 = map.get("VIDEO_FIRST_FRAME");
                if (l11 != null) {
                    long jLongValue11 = l11.longValue();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Long lLIZ = LIZ(jLongValue9 - jMin);
                    if (lLIZ != null) {
                        eventMapBuilderNewBuilder.appendParam("fragmentPrepare", lLIZ.longValue());
                    }
                    Long lLIZIZ = LIZIZ(jLongValue2 - jMin);
                    if (lLIZIZ != null) {
                        eventMapBuilderNewBuilder.appendParam("dataLoadTime", lLIZIZ.longValue());
                    }
                    Long lLIZ2 = LIZ(jLongValue4 - jLongValue2);
                    if (lLIZ2 != null) {
                        eventMapBuilderNewBuilder.appendParam("requestTime", lLIZ2.longValue());
                    }
                    Long lLIZIZ2 = LIZIZ(jLongValue3 - jMin);
                    if (lLIZIZ2 != null) {
                        eventMapBuilderNewBuilder.appendParam("cacheDataBackTime", lLIZIZ2.longValue());
                    }
                    Long lLIZIZ3 = LIZIZ(jLongValue4 - jMin);
                    if (lLIZIZ3 != null) {
                        eventMapBuilderNewBuilder.appendParam("dataBackTime", lLIZIZ3.longValue());
                    }
                    Long lLIZIZ4 = LIZIZ(jLongValue5 - jMin);
                    if (lLIZIZ4 != null) {
                        eventMapBuilderNewBuilder.appendParam("dataHandleTime", lLIZIZ4.longValue());
                    }
                    Long lLIZ3 = LIZ(jLongValue6 - jLongValue9);
                    if (lLIZ3 != null) {
                        eventMapBuilderNewBuilder.appendParam("skyLightLoadTime", lLIZ3.longValue());
                    }
                    Long lLIZIZ5 = LIZIZ(jLongValue7 - jMin);
                    if (lLIZIZ5 != null) {
                        eventMapBuilderNewBuilder.appendParam("skyLightPrefetchTime", lLIZIZ5.longValue());
                    }
                    Long lLIZ4 = LIZ(jLongValue8 - jMin);
                    if (lLIZ4 != null) {
                        eventMapBuilderNewBuilder.appendParam("skyLightRenderTime", lLIZ4.longValue());
                    }
                    Long lLIZ5 = LIZ(jLongValue10 - jMin);
                    if (lLIZ5 != null) {
                        eventMapBuilderNewBuilder.appendParam("skyLightShowTime", lLIZ5.longValue());
                    }
                    Long lLIZ6 = LIZ(jLongValue11 - jMin);
                    if (lLIZ6 != null) {
                        eventMapBuilderNewBuilder.appendParam("startPlayTime", lLIZ6.longValue());
                    }
                    HashMap<String, String> map2 = LJ;
                    eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map2);
                    eventMapBuilderNewBuilder.appendParam("enter_method", LIZIZ);
                    Long lLIZ7 = LIZ(Math.max(jLongValue10, jLongValue11) - jMin);
                    if (lLIZ7 != null) {
                        eventMapBuilderNewBuilder.appendParam("loadTime", lLIZ7.longValue());
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_channel_load_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelMobHelper", "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelMobHelper", "tryReport", "()V", "0");
                    LIZLLL = true;
                    map.clear();
                    map2.clear();
                }
            }
        }
    }

    public static Long LIZ(long j) {
        if (j >= 0 && j <= 20000) {
            return Long.valueOf(j);
        }
        return null;
    }

    public static Long LIZIZ(long j) {
        if (j >= -20000 && j <= 20000) {
            return Long.valueOf(j);
        }
        return null;
    }

    public static void LIZJ(HotSpotChannelLaunchState hotSpotChannelLaunchState) {
        if (LIZLLL) {
            return;
        }
        HashMap<String, Long> map = LIZJ;
        if (map.containsKey(hotSpotChannelLaunchState.name())) {
            return;
        }
        map.put(hotSpotChannelLaunchState.name(), Long.valueOf(System.currentTimeMillis()));
    }
}
