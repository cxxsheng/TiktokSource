package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;

/* renamed from: X.0F9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389580F9d {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, String str2, String str3, String str4, Long l, Map map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        eventMapBuilderNewBuilder.appendParam("notice_id", str);
        eventMapBuilderNewBuilder.appendParam("notice_name", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder.appendParam("pop_id", str4);
        if (l != null) {
            eventMapBuilderNewBuilder.appendParam("trigger_show_duration", l.longValue());
        }
        eventMapBuilderNewBuilder.appendParam("platform", "android");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("msg_notice_pop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeTracker", "com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeTracker", "trackMsgNoticePopShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/util/Map;)V", "0");
    }

    public static void LIZ(String str, String str2, String str3, Map map, Map map2, String str4, Map map3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (map3 != null) {
            for (Map.Entry entry : map3.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        eventMapBuilderNewBuilder.appendParam("notice_id", str);
        eventMapBuilderNewBuilder.appendParam("notice_name", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder.appendParam("pop_id", str4);
        eventMapBuilderNewBuilder.appendParam("click_target_status", map);
        eventMapBuilderNewBuilder.appendParam("is_click_target_change", map2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("msg_notice_pop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeTracker", "com.ss.android.ugc.aweme.homepage.commonsubscribe.util.CommonSubscribeTracker", "trackMsgNoticePopClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "0");
    }
}
