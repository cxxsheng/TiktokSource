package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21561619Jr {
    public static int LIZ = -1;

    public static void LIZ(String sceneName, String moduleName, String str, String errorMsg, String str2) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("scene_name", sceneName);
        eventMapBuilder.appendParam("module_name", moduleName);
        eventMapBuilder.appendParam("schema", str);
        eventMapBuilder.appendParam("error_msg", errorMsg);
        eventMapBuilder.appendParam("detail_msg", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_schema_route_fail_monitor", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.mob.PadMobController", "com.ss.android.ugc.aweme.pad_impl.mob.PadMobController", "mobSchemaRouteFail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
