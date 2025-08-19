package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05fJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1450605fJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String enterFrom, String enterMethod, String aid, Map map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(aid, "aid");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("watch_later_add_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.mob.WatchLaterMobHelper", "com.ss.android.ugc.aweme.watchlater.mob.WatchLaterMobHelper", "mobAddShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
