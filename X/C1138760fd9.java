package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.commontaskcard.FeedTaskCardModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fd9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138760fd9 {
    public static final Map<String, Long> LIZ = new LinkedHashMap();
    public static final Map<String, Long> LIZIZ = new LinkedHashMap();

    public static void LIZ(int i, String status, Integer num, String str, String str2, boolean z, int i2) {
        Long lValueOf;
        int i3;
        if ((i2 & 4) != 0) {
            if (FeedTaskCardModel.LJFF) {
                i3 = 2;
            } else {
                i3 = 1;
            }
            num = Integer.valueOf(i3);
        }
        Long l = null;
        if ((i2 & 8) != 0) {
            str = null;
        }
        if ((i2 & 16) != 0) {
            str2 = null;
        }
        if ((i2 & 32) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(status, "status");
        String strValueOf = String.valueOf(i);
        int iHashCode = status.hashCode();
        if (iHashCode != -1867169789) {
            if (iHashCode != -1281977283) {
                if (iHashCode == 109757538 && status.equals("start")) {
                    LIZ.put(strValueOf, Long.valueOf(System.currentTimeMillis()));
                    if (i == 3 && str != null) {
                        LIZIZ.put(str, null);
                    }
                }
            } else if (status.equals("failed")) {
                Map<String, Long> map = LIZ;
                LinkedHashMap linkedHashMap = (LinkedHashMap) map;
                if (linkedHashMap.get(strValueOf) == null) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Object obj = linkedHashMap.get(strValueOf);
                Intrinsics.checkNotNull(obj);
                lValueOf = Long.valueOf(jCurrentTimeMillis - ((Number) obj).longValue());
                map.put(strValueOf, null);
                l = lValueOf;
            }
        } else if (status.equals("success")) {
            Map<String, Long> map2 = LIZ;
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) map2;
            if (linkedHashMap2.get(strValueOf) == null) {
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Object obj2 = linkedHashMap2.get(strValueOf);
            Intrinsics.checkNotNull(obj2);
            lValueOf = Long.valueOf(jCurrentTimeMillis2 - ((Number) obj2).longValue());
            map2.put(strValueOf, null);
            if (i == 3 && str != null) {
                LIZIZ.put(str, Long.valueOf(System.currentTimeMillis()));
            }
            l = lValueOf;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("load_type", i);
        eventMapBuilderNewBuilder.appendParam("status", status);
        eventMapBuilderNewBuilder.appendParam("from_type", num);
        eventMapBuilderNewBuilder.appendParam("card_key", str);
        eventMapBuilderNewBuilder.appendParam("is_from_cache", Boolean.valueOf(z));
        if (l != null) {
            eventMapBuilderNewBuilder.appendParam("duration", l.longValue());
        }
        eventMapBuilderNewBuilder.appendParam("error_msg", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_card_load_process", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.commontaskcard.CommonFeedCardReporter", "com.ss.android.ugc.aweme.goldbooster.commontaskcard.CommonFeedCardReporter", "reportFeedCardLoadEvent", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }
}
