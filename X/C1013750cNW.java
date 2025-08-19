package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cNW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013750cNW {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(String enterFrom, String showType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(showType, "showType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("show_type", showType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_tab_toast", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.HomepageEditTabMobHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.HomepageEditTabMobHelper", "mobLongPressSortPanelClick", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZJ(String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("longpress_sort_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.HomepageEditTabMobHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.HomepageEditTabMobHelper", "mobLongPressSortPanelShow", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZ(String enterFrom, String tabId, String componentId, Map<String, ? extends Object> map) {
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("tab_id", tabId);
        eventMapBuilder.appendParam("component_id", componentId);
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_success_bubble_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.HomepageEditTabMobHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.HomepageEditTabMobHelper", "mobEditSuccessBubbleShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", ProfileManager.VERSION);
    }
}
