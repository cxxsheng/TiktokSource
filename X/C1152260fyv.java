package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1152260fyv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String schema, String containerType, String errMsg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tag", tag);
        eventMapBuilderNewBuilder.appendParam("schema", schema);
        eventMapBuilderNewBuilder.appendParam("status", 0);
        eventMapBuilderNewBuilder.appendParam("container_type", containerType);
        eventMapBuilderNewBuilder.appendParam("duration", 0L);
        eventMapBuilderNewBuilder.appendParam("err_msg", errMsg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("gold_lynx_show_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.GoldLynxMobHelper", "com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.GoldLynxMobHelper", "mobShowPopupFail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(long j, String tag, String schema, String containerType) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tag", tag);
        eventMapBuilderNewBuilder.appendParam("schema", schema);
        eventMapBuilderNewBuilder.appendParam("status", 1);
        eventMapBuilderNewBuilder.appendParam("container_type", containerType);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("err_msg", "success");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("gold_lynx_show_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.GoldLynxMobHelper", "com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.GoldLynxMobHelper", "mobShowPopupSuccess", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "0");
    }
}
