package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0W1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820880W1z {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", "friend_recommend_list");
        eventMapBuilderNewBuilder.appendParam("action_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_range_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.utils.RecommendDialogHelper", "com.ss.android.ugc.aweme.setting.utils.RecommendDialogHelper", "mobRecommendRangeSetting", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
