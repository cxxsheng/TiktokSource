package X;

import O.O;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.0jru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301670jru {
    public static void LIZ(String str) {
        CrashlyticsWrapper.logExcludePoorDevice(O.C(" com.ss.android.ugc.aweme.familiar_resources_plugin ", str));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_resource_plugin_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.launch.ResourcePluginInitTask", "com.ss.android.ugc.aweme.familiar.launch.ResourcePluginInitTask", "mobResult", "(Ljava/lang/String;)V", "0");
    }
}
