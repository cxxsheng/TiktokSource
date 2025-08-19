package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15j0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20640715j0 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String clickLocation, String confirmTabId, String enterFrom, String enterMethod, String tabId) {
        Intrinsics.checkNotNullParameter(clickLocation, "clickLocation");
        Intrinsics.checkNotNullParameter(confirmTabId, "confirmTabId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_location", clickLocation);
        eventMapBuilderNewBuilder.appendParam("confirm_tab_id", confirmTabId);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_tab_edit_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceMobHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceMobHelper", "mobBottom2TabEditPanelClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
