package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FO3, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FO3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String actId) {
        Intrinsics.checkNotNullParameter(actId, "actId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("act_id", actId);
        eventMapBuilderNewBuilder.appendParam("page_type", "xtab");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("campaign_page_downgrade_recover", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.common.CampaignPageDowngradeMobHelper", "com.ss.android.ugc.aweme.specact.common.CampaignPageDowngradeMobHelper", "mobDowngradeRecoverEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
