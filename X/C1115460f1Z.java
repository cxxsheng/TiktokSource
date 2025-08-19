package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f1Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115460f1Z {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String scheme, Long l, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("schema", scheme);
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("success", i);
        eventMapBuilderNewBuilder.appendParam("cost_time", l);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("material_popup_click_result", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.material.MaterialSchemaStat", "com.bytedance.android.ug.legacy.material.MaterialSchemaStat", "statPopupClickResult", "(Ljava/lang/String;ZLjava/lang/Long;)V", "0");
    }

    public static void LIZIZ(int i, long j, String str, HashMap map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("rst_code", i);
        eventMapBuilderNewBuilder.appendParam("cost_time", j);
        eventMapBuilderNewBuilder.appendParam("response_data", str);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("material_launcher_req_cfg", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.material.MaterialSchemaStat", "com.bytedance.android.ug.legacy.material.MaterialSchemaStat", "statRequestConfig", "(IJLjava/util/HashMap;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(int i, int i2, long j, String schema, HashMap map) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("rst_code", i);
        eventMapBuilderNewBuilder.appendParam("schema", schema);
        eventMapBuilderNewBuilder.appendParam("launch_mode", i2);
        eventMapBuilderNewBuilder.appendParam("cost_time", j);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("material_launcher_schema_jump", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.legacy.material.MaterialSchemaStat", "com.bytedance.android.ug.legacy.material.MaterialSchemaStat", "statSchemaJump", "(ILjava/lang/String;ILjava/util/HashMap;J)V", "0");
    }
}
