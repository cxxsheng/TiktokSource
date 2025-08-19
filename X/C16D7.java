package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.utils.TradeDouDurationManager;

/* renamed from: X.16D7, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16D7 {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static int LJ;
    public static int LJFF;
    public static int LJI;

    public static void LIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("create_time", LIZIZ - LIZ);
        eventMapBuilderNewBuilder.appendParam("network_time", LIZJ - LIZIZ);
        eventMapBuilderNewBuilder.appendParam("anima_dismiss_time", LIZLLL - LIZJ);
        eventMapBuilderNewBuilder.appendParam("total_duration", LIZLLL - LIZ);
        eventMapBuilderNewBuilder.appendParam("net_server_total_duration_nopreload", LJI);
        eventMapBuilderNewBuilder.appendParam("net_server_total_duration_preload", LJFF);
        eventMapBuilderNewBuilder.appendParam("dot_start_time", LIZ);
        eventMapBuilderNewBuilder.appendParam("aweme_count", LJ);
        eventMapBuilderNewBuilder.appendParam("dot_create_fragment_time", LIZIZ);
        eventMapBuilderNewBuilder.appendParam("dot_network_get_time", LIZJ);
        eventMapBuilderNewBuilder.appendParam("dot_loading_dismiss_time", LIZLLL);
        String str = TradeDouDurationManager.LIZ;
        eventMapBuilderNewBuilder.appendParam("scene_type", 10);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trade_dou_discount_inner_list_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.TradeDouInnerListDurationManager", "com.ss.android.ugc.aweme.feed.utils.TradeDouInnerListDurationManager", "mobInnerListTimePerformance", "(I)V", "0");
    }
}
