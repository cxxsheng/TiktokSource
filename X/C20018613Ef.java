package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20018613Ef {
    @JvmStatic
    public static final void LIZ(long j, long j2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_type", "low_memory");
        linkedHashMap.put("free_memory", Long.valueOf(j));
        linkedHashMap.put("gc_num", Long.valueOf(j2));
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        for (String str : linkedHashMap.keySet()) {
            eventMapBuilder.appendParam(str, linkedHashMap.get(str));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_tab_clean_assistant_event", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tabclean.mob.TabFragmentCleanPitayaMobHelper", "com.ss.android.ugc.aweme.homepage.tabclean.mob.TabFragmentCleanPitayaMobHelper", "mobTabFragmentCleanAssistantEvent", "(Ljava/util/Map;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZIZ(String tabId, int i, String tabPosition, String currentTabId, String str, Integer num) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabPosition, "tabPosition");
        Intrinsics.checkNotNullParameter(currentTabId, "currentTabId");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("tab_id", tabId);
        eventMapBuilder.appendParam("tab_position", tabPosition);
        eventMapBuilder.appendParam("current_tab_id", currentTabId);
        eventMapBuilder.appendParam("status", i);
        eventMapBuilder.appendParam("err_code", num);
        eventMapBuilder.appendParam("err_msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hp_tab_recycle_pitaya_event", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tabclean.mob.TabFragmentCleanPitayaMobHelper", "com.ss.android.ugc.aweme.homepage.tabclean.mob.TabFragmentCleanPitayaMobHelper", "mobTabFragmentClean", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
