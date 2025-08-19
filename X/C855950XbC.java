package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.DialogMonitorOccasionManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855950XbC {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map map, Map map2) {
        for (Map.Entry entry : map2.entrySet()) {
            if (map.containsKey(entry.getKey())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pop_");
                sb.append((String) entry.getKey());
                map.put(StringBuilderCache.release(sb), entry.getValue());
            } else {
                map.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public static void LIZIZ(String id, String str, String isNewTc, String str2, String str3, String occasion, Long l, Long l2, String clickType, Map extraMob, String str4, String str5) {
        String string;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(isNewTc, "isNewTc");
        Intrinsics.checkNotNullParameter(occasion, "occasion");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("id", id);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C781330Ue8.LIZ("tc_occasion", str, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("is_new_tc", isNewTc);
        C781330Ue8.LIZ("component_id", str2, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        if (!Intrinsics.areEqual(occasion, DialogMonitorOccasionManager.DialogMonitorOccasion.Type.NO_NEED_REPORT.getValue())) {
            eventMapBuilderNewBuilder.appendParam("occasion", occasion);
        }
        String string2 = null;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("show_last_action_time", string);
        if (l2 != null) {
            string2 = l2.toString();
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("last_show_time", string2);
        eventMapBuilderNewBuilder.appendParam("click_type", clickType);
        C781330Ue8.LIZ(MiPushMessage.KEY_EXTRA, str4, eventMapBuilderNewBuilder);
        C781330Ue8.LIZ(MiPushMessage.KEY_TITLE, str5, eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNull(mapBuilder);
        LIZ(mapBuilder, extraMob);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_click", mapBuilder, "com.ss.android.ugc.aweme.homepage.dialog_monitor.report.DialogMonitorMobHelper", "com.ss.android.ugc.aweme.homepage.dialog_monitor.report.DialogMonitorMobHelper", "mobPopViewClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String id, String str, String isNewTc, String str2, String str3, String occasion, Long l, Long l2, String closeType, Map extraMob, String str4, String str5) {
        String string;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(isNewTc, "isNewTc");
        Intrinsics.checkNotNullParameter(occasion, "occasion");
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("id", id);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C781330Ue8.LIZ("tc_occasion", str, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("is_new_tc", isNewTc);
        C781330Ue8.LIZ("component_id", str2, eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        if (!Intrinsics.areEqual(occasion, DialogMonitorOccasionManager.DialogMonitorOccasion.Type.NO_NEED_REPORT.getValue())) {
            eventMapBuilderNewBuilder.appendParam("occasion", occasion);
        }
        String string2 = null;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("show_last_action_time", string);
        if (l2 != null) {
            string2 = l2.toString();
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("last_show_time", string2);
        eventMapBuilderNewBuilder.appendParam("close_type", closeType);
        C781330Ue8.LIZ(MiPushMessage.KEY_EXTRA, str4, eventMapBuilderNewBuilder);
        C781330Ue8.LIZ(MiPushMessage.KEY_TITLE, str5, eventMapBuilderNewBuilder);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNull(mapBuilder);
        LIZ(mapBuilder, extraMob);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_tc_close", mapBuilder, "com.ss.android.ugc.aweme.homepage.dialog_monitor.report.DialogMonitorMobHelper", "com.ss.android.ugc.aweme.homepage.dialog_monitor.report.DialogMonitorMobHelper", "mobPopViewClose", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
