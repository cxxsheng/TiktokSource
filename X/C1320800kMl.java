package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320800kMl {
    public static final C1320800kMl LIZ = new C1320800kMl();

    public final void LIZ(long j, String enterFrom, String barName) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(barName, "barName");
        LIZIZ(j, enterFrom, barName, null);
    }

    public static void LIZIZ(long j, String enterFrom, String barName, Function1 function1) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(barName, "barName");
        if (barName.length() == 0) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("bar_name", barName);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("main_duration", j);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            function1.invoke(eventMapBuilderNewBuilder);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bar_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.util.BottomBarRelatedBuriedPointUtil", "com.ss.android.ugc.aweme.util.BottomBarRelatedBuriedPointUtil", "barStayTime", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/functions/Function1;)V", "0");
    }

    public static void LIZJ(String enterFrom, String barName, String groupId, String authorId, String str, Function1 function1) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(barName, "barName");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        if (barName.length() == 0) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("bar_name", barName);
        eventMapBuilderNewBuilder.appendParam("group_id", groupId);
        eventMapBuilderNewBuilder.appendParam("author_id", authorId);
        eventMapBuilderNewBuilder.appendParam("template_id", str);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            function1.invoke(eventMapBuilderNewBuilder);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.util.BottomBarRelatedBuriedPointUtil", "com.ss.android.ugc.aweme.util.BottomBarRelatedBuriedPointUtil", "bottomBarClickEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "0");
    }

    public static void LJ(String enterFrom, String barName, String groupId, String authorId, String allTitleShow, String str, String str2, Function1 function1) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(barName, "barName");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(allTitleShow, "allTitleShow");
        if (barName.length() == 0) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("bar_name", barName);
        eventMapBuilderNewBuilder.appendParam("group_id", groupId);
        eventMapBuilderNewBuilder.appendParam("author_id", authorId);
        eventMapBuilderNewBuilder.appendParam("all_title_show", allTitleShow);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", str);
        eventMapBuilderNewBuilder.appendParam("template_id", str2);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            function1.invoke(eventMapBuilderNewBuilder);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.util.BottomBarRelatedBuriedPointUtil", "com.ss.android.ugc.aweme.util.BottomBarRelatedBuriedPointUtil", "bottomBarShowEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "0");
    }
}
