package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotDetailPageType;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotPageState;
import java.util.HashMap;

/* renamed from: X.0e37, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077980e37 {
    public static final HashMap<String, Long> LIZ = new HashMap<>();
    public static boolean LIZIZ;
    public static HotSpotDetailPageType LIZJ;
    public static String LIZLLL;

    public static void LIZ(HotSpotPageState hotSpotPageState, boolean z) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        long jLongValue7;
        long jLongValue8;
        boolean z2;
        long jLongValue9;
        long jLongValue10;
        long jLongValue11;
        long jLongValue12;
        long jLongValue13;
        long jLongValue14;
        if (LIZIZ) {
            return;
        }
        HashMap<String, Long> map = LIZ;
        Long l = map.get(hotSpotPageState.getState());
        if (l == null || l.longValue() < 0) {
            map.put(hotSpotPageState.getState(), Long.valueOf(System.currentTimeMillis()));
            if (z) {
                LIZIZ = true;
                Long l2 = map.get(HotSpotPageState.INTERCEPTOR_START.getState());
                if (l2 != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                Long l3 = map.get(HotSpotPageState.CALL_START_ACTIVITY.getState());
                if (l3 != null) {
                    jLongValue2 = l3.longValue();
                } else {
                    jLongValue2 = 0;
                }
                Long l4 = map.get(HotSpotPageState.ACTIVITY_CREATE.getState());
                if (l4 != null) {
                    jLongValue3 = l4.longValue();
                } else {
                    jLongValue3 = 0;
                }
                Long l5 = map.get(HotSpotPageState.FRAGMENT_VIEW_CREATED.getState());
                if (l5 != null) {
                    jLongValue4 = l5.longValue();
                } else {
                    jLongValue4 = 0;
                }
                Long l6 = map.get(HotSpotPageState.DATA_REQUEST.getState());
                if (l6 != null) {
                    jLongValue5 = l6.longValue();
                } else {
                    jLongValue5 = 0;
                }
                Long l7 = map.get(HotSpotPageState.DATA_BACK.getState());
                if (l7 != null) {
                    jLongValue6 = l7.longValue();
                } else {
                    jLongValue6 = 0;
                }
                Long l8 = map.get(HotSpotPageState.DATA_SET.getState());
                if (l8 != null) {
                    jLongValue7 = l8.longValue();
                } else {
                    jLongValue7 = 0;
                }
                Long l9 = map.get(HotSpotPageState.FIRST_FRAME.getState());
                if (l9 != null) {
                    jLongValue8 = l9.longValue();
                } else {
                    jLongValue8 = 0;
                }
                if (jLongValue > 0) {
                    Long lValueOf = Long.valueOf(jLongValue2 - jLongValue);
                    long jLongValue15 = lValueOf.longValue();
                    if (0 <= jLongValue15 && jLongValue15 < 20001) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    String strName = null;
                    if (!z2) {
                        lValueOf = null;
                    }
                    long jLongValue16 = -1;
                    if (lValueOf != null) {
                        jLongValue9 = lValueOf.longValue();
                    } else {
                        jLongValue9 = -1;
                    }
                    Long lValueOf2 = Long.valueOf(jLongValue3 - jLongValue);
                    long jLongValue17 = lValueOf2.longValue();
                    if (0 <= jLongValue17 && jLongValue17 < 20001) {
                        jLongValue10 = lValueOf2.longValue();
                    } else {
                        jLongValue10 = -1;
                    }
                    Long lValueOf3 = Long.valueOf(jLongValue4 - jLongValue);
                    long jLongValue18 = lValueOf3.longValue();
                    if (0 <= jLongValue18 && jLongValue18 < 20001) {
                        jLongValue11 = lValueOf3.longValue();
                    } else {
                        jLongValue11 = -1;
                    }
                    Long lValueOf4 = Long.valueOf(jLongValue5 - jLongValue);
                    long jLongValue19 = lValueOf4.longValue();
                    if (0 <= jLongValue19 && jLongValue19 < 20001) {
                        jLongValue12 = lValueOf4.longValue();
                    } else {
                        jLongValue12 = -1;
                    }
                    Long lValueOf5 = Long.valueOf(jLongValue6 - jLongValue);
                    long jLongValue20 = lValueOf5.longValue();
                    if (0 <= jLongValue20 && jLongValue20 < 20001) {
                        jLongValue13 = lValueOf5.longValue();
                    } else {
                        jLongValue13 = -1;
                    }
                    Long lValueOf6 = Long.valueOf(jLongValue7 - jLongValue);
                    long jLongValue21 = lValueOf6.longValue();
                    if (0 <= jLongValue21 && jLongValue21 < 20001) {
                        jLongValue14 = lValueOf6.longValue();
                    } else {
                        jLongValue14 = -1;
                    }
                    Long lValueOf7 = Long.valueOf(jLongValue8 - jLongValue);
                    long jLongValue22 = lValueOf7.longValue();
                    if (0 <= jLongValue22 && jLongValue22 < 20001) {
                        jLongValue16 = lValueOf7.longValue();
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("paramPrepareTime", jLongValue9);
                    eventMapBuilderNewBuilder.appendParam("activityStartTime", jLongValue10);
                    eventMapBuilderNewBuilder.appendParam("pageInitTime", jLongValue11);
                    eventMapBuilderNewBuilder.appendParam("dataRequestTime", jLongValue12);
                    eventMapBuilderNewBuilder.appendParam("dataBackTime", jLongValue13);
                    eventMapBuilderNewBuilder.appendParam("dataSetTime", jLongValue14);
                    eventMapBuilderNewBuilder.appendParam("startPlayTime", jLongValue16);
                    HotSpotDetailPageType hotSpotDetailPageType = LIZJ;
                    if (hotSpotDetailPageType != null) {
                        strName = hotSpotDetailPageType.name();
                    }
                    eventMapBuilderNewBuilder.appendParam("page", strName);
                    eventMapBuilderNewBuilder.appendParam("previousPage", LIZLLL);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_page_load_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.utils.HotSpotVisitDurationUtil", "com.ss.android.ugc.aweme.hotspot.utils.HotSpotVisitDurationUtil", "tryReportTime", "()V", "0");
                }
            }
        }
    }
}
