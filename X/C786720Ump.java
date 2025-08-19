package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ump, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786720Ump {
    public static Disposable LIZ;

    public static void LIZ(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("experiment_state", "loading_default");
        eventMapBuilderNewBuilder.appendParam("event_type", event);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("task_page_plugin_load_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskpage.loading.LoadingExperimentMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskpage.loading.LoadingExperimentMobHelper", "sendPluginDownEvent", "(Ljava/lang/String;)V", "0");
    }
}
