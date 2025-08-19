package X;

import com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideManage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f56, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117650f56 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, TaskPageWidgetGuideManage.LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("widget_bubble_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.mob.TaskPageWidgetMobUtils", "com.bytedance.android.ug.expore.widget.mob.TaskPageWidgetMobUtils", "mobTaskPageWidgetShowEvent", "()V", "0");
    }

    public static void LIZ(int i, String buttonName) {
        Intrinsics.checkNotNullParameter(buttonName, "buttonName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", i);
        eventMapBuilderNewBuilder.appendParam("button_name", buttonName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dynamic_add_guide_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.mob.TaskPageWidgetMobUtils", "com.bytedance.android.ug.expore.widget.mob.TaskPageWidgetMobUtils", "mobDynamicAddGuideClickEvent", "(ILjava/lang/String;)V", "0");
    }
}
