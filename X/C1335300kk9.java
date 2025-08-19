package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kk9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335300kk9 {
    public static void LIZ(String enterFrom, String collectType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(collectType, "collectType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("collect_type", collectType);
        eventMapBuilderNewBuilder.appendParam("toast_type", "favourite");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_notice_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.collect.mob.CollectSnackBarMobUtils", "com.ss.android.ugc.aweme.collect.mob.CollectSnackBarMobUtils", "mobFavoriteNoticeClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String enterFrom, String collectType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(collectType, "collectType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("collect_type", collectType);
        eventMapBuilderNewBuilder.appendParam("toast_type", "favourite");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_notice_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.collect.mob.CollectSnackBarMobUtils", "com.ss.android.ugc.aweme.collect.mob.CollectSnackBarMobUtils", "mobFavoriteNoticeShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
