package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dcp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264081Dcp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C2264131Dcu mobParams) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", mobParams.LIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from", mobParams.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("is_daily", mobParams.LIZJ);
        eventMapBuilderNewBuilder.appendParam("type", mobParams.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("is_overdue", mobParams.LJ);
        eventMapBuilderNewBuilder.appendParam("authority_status", mobParams.LJFF);
        eventMapBuilderNewBuilder.appendParam("position", mobParams.LJI);
        eventMapBuilderNewBuilder.appendParam("is_cover_show", mobParams.LJII);
        eventMapBuilderNewBuilder.appendParam("cover_show_content", mobParams.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("biz_log_extra", mobParams.LJIIIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_data_analysis", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.DetailFeedStatistics", "com.ss.android.ugc.aweme.DetailFeedStatistics", "mobDataAnalysisClick", "(Lcom/ss/android/ugc/aweme/DetailFeedStatistics$DataAnalysisMobParams;)V", "0");
    }

    public static void LIZIZ(String itemId, String popupType, String clickArea) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(popupType, "popupType");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("item_id", itemId);
        eventMapBuilderNewBuilder.appendParam("popup_type", popupType);
        eventMapBuilderNewBuilder.appendParam("click_area", clickArea);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("scheduled_release_detail_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.DetailFeedStatistics", "com.ss.android.ugc.aweme.DetailFeedStatistics", "mobScheduledReleaseDetailPopupClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
