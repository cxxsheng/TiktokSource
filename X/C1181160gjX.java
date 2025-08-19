package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gjX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181160gjX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(ECSearchParam searchParams) {
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(searchParams, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_search_show_srp_ai_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.common.aisearch.AISearchMobHelper", "com.ss.android.ugc.aweme.search.common.aisearch.AISearchMobHelper", "showSRPAIEntrance", "(Lcom/ss/android/ugc/aweme/search/common/bean/ECSearchParam;)V", "0");
    }

    public static void LIZ(ECSearchParam eCSearchParam, EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("enter_from", eCSearchParam.getEnterFrom());
        eventMapBuilder.appendParam("enter_from_second", eCSearchParam.getEnterFromSecond());
        eventMapBuilder.appendParam("source_btm_token", eCSearchParam.getSourceBtmToken());
        eventMapBuilder.appendParam("previous_page", eCSearchParam.getPreviousPage());
        eventMapBuilder.appendParam("ecom_scene_id", eCSearchParam.getEcomSceneId());
    }
}
