package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BFN, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BFN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String enterFrom, String str, String str2, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("group_id", str);
        }
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("author_id", str2);
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_view_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2feed.helper.PreviewMobHelper", "com.ss.android.ugc.aweme.c2feed.helper.PreviewMobHelper", "mobForHomepageViewShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String enterFrom, String refreshMethod, String str, Map extra) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(refreshMethod, "refreshMethod");
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("refresh_method", refreshMethod);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("item_id", str);
        }
        eventMapBuilderNewBuilder.appendParam("process_id", C2VariableStore.INSTANCE.getProcessId("homepage_square"));
        eventMapBuilderNewBuilder.appendParam("dual_scene_enter_method", C2VariableStore.LJIIJJI("homepage_square"));
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) extra);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_hot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2feed.helper.PreviewMobHelper", "com.ss.android.ugc.aweme.c2feed.helper.PreviewMobHelper", "mobPreviewRefresh", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
