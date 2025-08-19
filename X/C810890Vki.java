package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810890Vki {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String enterFrom, String str, int i, String componentId, String type, String clickType, String modifiedByClassName, Map map) {
        Set<Map.Entry> setEntrySet;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(modifiedByClassName, "modifiedByClassName");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("biz_id", str);
        eventMapBuilder.appendParam("component_id", componentId);
        eventMapBuilder.appendParam("component_type", type);
        eventMapBuilder.appendParam("click_type", clickType);
        eventMapBuilder.appendParam("modified_by", modifiedByClassName);
        eventMapBuilder.appendParam("tab_order", i);
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                eventMapBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_tab_component_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.PinTopTabMob", "com.ss.android.ugc.aweme.homepage.edit.mob.PinTopTabMob", "mobEditTabComponentClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V", "0");
    }
}
