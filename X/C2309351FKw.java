package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.activitytab.event.ActivityTabBubbleUpdateResult;
import com.ss.android.ugc.aweme.activitytab.event.ActivityTabLabelUpdateResult;
import com.ss.android.ugc.aweme.activitytab.event.ActivityTabUiResUpdateResult;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309351FKw extends C409901bq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String tabId, String activityId, String tabType, ActivityTabBubbleUpdateResult result, C2309311FKs c2309311FKs) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(result, "result");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("tab_type", tabType);
        eventMapBuilderNewBuilder.appendParam("activity_id", activityId);
        eventMapBuilderNewBuilder.appendParam("fail_code", result.getCode());
        eventMapBuilderNewBuilder.appendParam("fail_message", result.name());
        String json = GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), c2309311FKs);
        json.toString();
        eventMapBuilderNewBuilder.appendParam("event_content", json);
        C409901bq.LIZ("homepage_activity_bubble_update_failed", eventMapBuilderNewBuilder.builder());
    }

    public static void LIZJ(String tabId, String activityId, String tabType, ActivityTabLabelUpdateResult result, C1FL7 c1fl7) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(result, "result");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("tab_type", tabType);
        eventMapBuilderNewBuilder.appendParam("activity_id", activityId);
        eventMapBuilderNewBuilder.appendParam("fail_code", result.getCode());
        eventMapBuilderNewBuilder.appendParam("fail_message", result.name());
        String json = GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), c1fl7);
        json.toString();
        eventMapBuilderNewBuilder.appendParam("event_content", json);
        C409901bq.LIZ("homepage_activity_label_update_failed", eventMapBuilderNewBuilder.builder());
    }

    public static void LIZLLL(String tabId, String activityId, String tabType, ActivityTabUiResUpdateResult result, C2309301FKr c2309301FKr) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(result, "result");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("tab_type", tabType);
        eventMapBuilderNewBuilder.appendParam("activity_id", activityId);
        eventMapBuilderNewBuilder.appendParam("fail_code", result.getCode());
        eventMapBuilderNewBuilder.appendParam("fail_message", result.name());
        String json = GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), c2309301FKr);
        json.toString();
        eventMapBuilderNewBuilder.appendParam("event_content", json);
        C409901bq.LIZ("homepage_activity_tab_bar_update_failed", eventMapBuilderNewBuilder.builder());
    }
}
