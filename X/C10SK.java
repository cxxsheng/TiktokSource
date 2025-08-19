package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10SK, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10SK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, int i2, String enterFrom, String uid, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(uid, "uid");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("relation_tag", String.valueOf(i));
        eventMapBuilderNewBuilder.appendParam("author_fans_num", i2);
        eventMapBuilderNewBuilder.appendParam("is_out", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("output_sort_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.ProfilePostTabFilterUtils", "com.ss.android.ugc.aweme.profile.tab.ProfilePostTabFilterUtils", "showOutputSortIcon", "(Ljava/lang/String;Ljava/lang/String;IIZ)V", "0");
    }

    public static void LIZ(String enterFrom, String uid, int i, int i2, String sortMethod, Boolean bool, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(sortMethod, "sortMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("relation_tag", String.valueOf(i));
        eventMapBuilderNewBuilder.appendParam("author_fans_num", i2);
        eventMapBuilderNewBuilder.appendParam("sort_method", sortMethod);
        eventMapBuilderNewBuilder.appendParam("bubble_show", Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_out", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("output_sort_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.ProfilePostTabFilterUtils", "com.ss.android.ugc.aweme.profile.tab.ProfilePostTabFilterUtils", "clickOutputSortIcon", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/Boolean;Z)V", "0");
    }
}
