package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16W2, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16W2 {
    @JvmStatic
    public static final void LIZ(int i, int i2, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("code", i2);
        eventMapBuilderNewBuilder.appendParam("msg", msg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("longpress_edit_tab_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.HomepageEditPanelCheckHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.HomepageEditPanelCheckHelper", "checkLongpressEditTabCheck", "(IILjava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZIZ(int i, int i2, String tabId, String componentId, String msg) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("component_id", componentId);
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("code", i2);
        eventMapBuilderNewBuilder.appendParam("msg", msg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pin_top_bubble_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.HomepageEditPanelCheckHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.HomepageEditPanelCheckHelper", "checkPinTopBubbleCheck", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V", ProfileManager.VERSION);
    }
}
