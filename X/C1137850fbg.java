package X;

import Y.ACallableS412S0100000_25;
import bolts.Task;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dylite_assistant.ablity.XTTLogIdInterceptor;
import com.ss.android.ugc.aweme.dylite_assistant.exp.DyliteAssistantPitayaExpV2;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fbg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137850fbg {
    public static boolean LIZ;
    public static int LIZIZ;
    public static int LIZJ;

    public static void LIZ(C1136690fZo assistantModel) {
        Intrinsics.checkNotNullParameter(assistantModel, "assistantModel");
        if (!C016Y.LIZ()) {
            return;
        }
        Task.callInBackground(new ACallableS412S0100000_25(assistantModel, 45));
    }

    public static void LIZIZ(C1136690fZo assistantModel) {
        Intrinsics.checkNotNullParameter(assistantModel, "assistantModel");
        if (!C016Y.LIZ()) {
            return;
        }
        Task.callInBackground(new ACallableS412S0100000_25(assistantModel, 46));
    }

    public static void LIZJ(String str) {
        C1137860fbh c1137860fbhLIZ = DyliteAssistantPitayaExpV2.LIZ();
        if (c1137860fbhLIZ.LIZLLL() > 0) {
            long jCurrentTimeMillis = ((System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ) / 1000) / 60;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str2 = XTTLogIdInterceptor.a;
            if (str2 == null) {
                str2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("log_id", str2);
            eventMapBuilderNewBuilder.appendParam("focus_value_config", Float.valueOf(c1137860fbhLIZ.LIZIZ()));
            eventMapBuilderNewBuilder.appendParam("is_get_focus_value_suc", LIZ ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("request_interval", c1137860fbhLIZ.LJI());
            eventMapBuilderNewBuilder.appendParam("loop_count", LIZIZ);
            eventMapBuilderNewBuilder.appendParam("show_count", LIZJ);
            eventMapBuilderNewBuilder.appendParam("type", str);
            eventMapBuilderNewBuilder.appendParam("cold_start_interval_min", jCurrentTimeMillis);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pitaya_lucky_bag_assistant", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantBizMobHelper", "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantBizMobHelper", "mobPitayaLuckyBagAssistantEvent", "(Ljava/lang/String;)V", "0");
        }
    }

    public static void LIZLLL(String str, C1136690fZo c1136690fZo) {
        String str2;
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            str2 = "sdk_ug_resource_click";
        } else {
            str2 = "sdk_ug_resource_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Map<String, String> mapLJIIIZ = c1136690fZo.LJIIIZ();
        if (mapLJIIIZ != null) {
            for (String str3 : mapLJIIIZ.keySet()) {
                eventMapBuilderNewBuilder.appendParam(str3, mapLJIIIZ.get(str3));
            }
        }
        eventMapBuilderNewBuilder.appendParam("page_type", "feed");
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            eventMapBuilderNewBuilder.appendParam("button_type", str);
            eventMapBuilderNewBuilder.appendParam("button_name", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantBizMobHelper", "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantBizMobHelper", "sendSDKEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/dylite_assistant/model/DyliteAssistantModel;)V", "0");
    }
}
