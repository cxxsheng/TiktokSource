package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0esb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109900esb {
    public static final Map<String, Long> LIZ = new LinkedHashMap();

    public static String LIZIZ(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1825315135) {
                if (iHashCode != -77666213) {
                    if (iHashCode == 1388007839 && str.equals("friend_list")) {
                        return "friends_list";
                    }
                    return "";
                }
                if (str.equals("friend_recommend")) {
                    return "friend_recommend_tab";
                }
                return "";
            }
            if (!str.equals("friend_moment")) {
                return "";
            }
            return "homepage_familiar";
        }
        return "homepage_familiar";
    }

    public static void LIZJ(String enterMethod, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (str == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str3 = null;
        if (Intrinsics.areEqual(str, "friend_moment")) {
            str2 = "exit_friends_post";
        } else {
            if (!Intrinsics.areEqual(str, "friend_list")) {
                return;
            }
            str3 = "homepage_familiar";
            str2 = "exit_friends_list";
        }
        Map<String, Long> map = LIZ;
        Long l = (Long) ((LinkedHashMap) map).get(str);
        if (l != null) {
            linkedHashMap.put("stay_duration_ms", String.valueOf(System.currentTimeMillis() - l.longValue()));
        }
        map.remove(str);
        LIZ(str2, enterMethod, str3, linkedHashMap);
    }

    public static void LIZ(String str, String str2, String str3, Map map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        }
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.multitab.FamiliarTabChangeStatistics", "com.ss.android.ugc.aweme.familiar.multitab.FamiliarTabChangeStatistics", "doMob", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
