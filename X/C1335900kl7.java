package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.panel.api.InflowType;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kl7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335900kl7 {
    public static final C1335900kl7 LIZ = new C1335900kl7();

    public static String LIZIZ(FeedParam feedParam, String str) {
        HashMap<String, String> map;
        String str2;
        if (feedParam != null && (map = feedParam.extra) != null && (str2 = map.get(str)) != null && StringExtKt.isNotNullOrEmpty(str2)) {
            return str2;
        }
        return null;
    }

    public static void LIZJ(String fromDetailPage, String shootSameType, String groupId) {
        Intrinsics.checkNotNullParameter(fromDetailPage, "fromDetailPage");
        Intrinsics.checkNotNullParameter(shootSameType, "shootSameType");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from_detail_page", fromDetailPage);
        eventMapBuilderNewBuilder.appendParam("shoot_same_type", shootSameType);
        eventMapBuilderNewBuilder.appendParam("group_id", groupId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("detail_page_click_shoot_same_for_schema", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.panel.DetailPanelUtils", "com.ss.android.ugc.aweme.panel.DetailPanelUtils", "mobDetailPageClickShootSameForSchema", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(Activity activity, C1281390jLC snapshot, String schema) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicDetailSmartRouterHelper.doScheme(");
        sb.append(schema);
        sb.append(')');
        ToolsLogUtil.d(c432510Gqs, StringBuilderCache.release(sb));
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.setSnapshot(snapshot);
        asyncServiceAsyncSpi.execute(new ALambdaS135S1100000_9(schema, activity, 12));
    }

    public static void LIZLLL(String aid, InflowType inflowType, C1334710kjC mobParams) {
        String str;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(inflowType, "inflowType");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("item_id", aid);
        eventMapBuilderNewBuilder.appendParam("status", mobParams.LIZ);
        eventMapBuilderNewBuilder.appendParam("duration", mobParams.LJFF);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("error_msg", mobParams.LIZJ);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty(PushMessageHelper.ERROR_TYPE, mobParams.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("error_code", mobParams.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("schema_is_empty", mobParams.LJ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParamIfNotEmpty("request_id", mobParams.LJI);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        int i = C1335930klA.LIZ[inflowType.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (i == 4) {
                str = "trends_feed_schema_request";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "music_feed_schema_request";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, mapBuilder, "com.ss.android.ugc.aweme.panel.DetailPanelUtils", "com.ss.android.ugc.aweme.panel.DetailPanelUtils", "mobInflowShootSchema", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/panel/api/InflowType;Lcom/ss/android/ugc/aweme/utils/StepMobParam;)V", "0");
    }

    public static void LJ(long j, long j2, String errorMsg, int i, boolean z, String fromDetailPage) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(fromDetailPage, "fromDetailPage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("success", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam("error_msg", errorMsg);
        eventMapBuilderNewBuilder.appendParam("load_duration", j);
        eventMapBuilderNewBuilder.appendParam("network_load_duration", j2);
        eventMapBuilderNewBuilder.appendParam("from_detail_page", fromDetailPage);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tool_performance_load_shoot_same_schema", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.panel.DetailPanelUtils", "com.ss.android.ugc.aweme.panel.DetailPanelUtils", "mobToolPerformanceLoadShootSameSchema", "(ZILjava/lang/String;JJLjava/lang/String;)V", "0");
    }
}
