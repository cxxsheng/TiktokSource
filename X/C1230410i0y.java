package X;

import bolts.Task;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i0y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230410i0y {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String groupId, final String authorUid, final String fromGroupId, final String tagType, final String enterFrom, final Function1 function1) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorUid, "authorUid");
        Intrinsics.checkNotNullParameter(fromGroupId, "fromGroupId");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Task.call(new Callable() { // from class: X.01xj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String str = enterFrom;
                String str2 = groupId;
                String str3 = authorUid;
                String str4 = fromGroupId;
                String str5 = tagType;
                Function1<EventMapBuilder, Unit> function12 = function1;
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                eventMapBuilderNewBuilder.appendParam("group_id", str2);
                eventMapBuilderNewBuilder.appendParam("author_id", str3);
                eventMapBuilderNewBuilder.appendParam("from_group_id", str4);
                eventMapBuilderNewBuilder.appendParam("tag_type", str5);
                if (function12 != null) {
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    function12.invoke(eventMapBuilderNewBuilder);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.LayerMaskMobEvent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.LayerMaskMobEvent$recommendClickEvent$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(final long j, final String enterFrom, final String groupId, final String authorUid, final String enterMethod, final Function1 function1) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(authorUid, "authorUid");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Task.call(new Callable() { // from class: X.01xi
            @Override // java.util.concurrent.Callable
            public final Object call() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String str = enterFrom;
                String str2 = groupId;
                String str3 = authorUid;
                String str4 = enterMethod;
                long j2 = j;
                Function1<EventMapBuilder, Unit> function12 = function1;
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                eventMapBuilderNewBuilder.appendParam("group_id", str2);
                eventMapBuilderNewBuilder.appendParam("author_id", str3);
                eventMapBuilderNewBuilder.appendParam("enter_method", str4);
                eventMapBuilderNewBuilder.appendParam("item_play_time", j2);
                if (function12 != null) {
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    function12.invoke(eventMapBuilderNewBuilder);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("title_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.LayerMaskMobEvent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.LayerMaskMobEvent$titleToastShowEvent$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }
}
