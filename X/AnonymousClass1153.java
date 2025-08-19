package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1153, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1153 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("json_parsing_result", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_add_marketing_tool_from_jsb_event_received", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.mob.EnterpriseMobUtil", "com.ss.android.ugc.aweme.enterprise.mob.EnterpriseMobUtil", "sendAddMarketingToolsFromJSBReceivedEvent", "(ILjava/lang/String;)V", "0");
    }

    public static void LIZIZ(String pageName, String enterSource) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(enterSource, "enterSource");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("page_name", pageName);
        eventMapBuilder.appendParam("enter_source", enterSource);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_log_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.mob.EnterpriseMobUtil", "com.ss.android.ugc.aweme.enterprise.mob.EnterpriseMobUtil", "sendEnterpriseBlueVTagClickEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @JvmStatic
    public static final void LIZJ(String pageName, String enterSource) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(enterSource, "enterSource");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("page_name", pageName);
        eventMapBuilder.appendParam("enter_source", enterSource);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_log_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.mob.EnterpriseMobUtil", "com.ss.android.ugc.aweme.enterprise.mob.EnterpriseMobUtil", "sendEnterpriseBlueVTagShowEvent", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LIZLLL(int i, Integer num, Integer num2, Integer num3, String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("is_success", i);
        eventMapBuilder.appendParam("identity", str);
        eventMapBuilder.appendParam("has_permission", num);
        eventMapBuilder.appendParam("marketing_tools_count", num2);
        eventMapBuilder.appendParam("is_star_atlas_enabled", num3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_marketing_tools_request_permission", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.mob.EnterpriseMobUtil", "com.ss.android.ugc.aweme.enterprise.mob.EnterpriseMobUtil", "sendMarketingToolsRequestPermissionEvent", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "0");
    }
}
