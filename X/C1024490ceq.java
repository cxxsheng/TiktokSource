package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ceq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024490ceq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_familiar_folder", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.ReturnGuideStatistics", "com.ss.android.ugc.aweme.feed.statistics.ReturnGuideStatistics", "mobFamiliarFolder", "(Ljava/lang/String;)V", "0");
    }
}
