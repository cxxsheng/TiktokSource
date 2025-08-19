package X;

import bytekn.foundation.logger.Log;
import com.bytedance.locallife.aweme.groupon.ai.NearbyClientAiBusiness;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Df, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20016013Df {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(long j, long j2, long j3) {
        long j4;
        long j5;
        Log.INSTANCE.d("AiMobUtil", "mobInitInfo...");
        long j6 = C997103oM.LIZ.LJIIIIZZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        long j7 = -1;
        if (j > 0) {
            j4 = j - j6;
        } else {
            j4 = -1;
        }
        eventMapBuilderNewBuilder.appendParam("commit_used_time", j4);
        if (j2 > 0) {
            j5 = j2 - j6;
        } else {
            j5 = -1;
        }
        eventMapBuilderNewBuilder.appendParam("execute_used_time", j5);
        if (j3 > 0) {
            j7 = j3 - j6;
        }
        eventMapBuilderNewBuilder.appendParam("sdk_ready_used_time", j7);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_client_ai_init_info", mapBuilder);
    }

    public static EventMapBuilder LIZ(NearbyClientAiBusiness nearbyClientAiBusiness, boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
        String version;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("business_name", nearbyClientAiBusiness.getBusinessName());
        eventMapBuilderNewBuilder.appendParam("is_success", Boolean.valueOf(z));
        if (pTYPackageInfo != null && (version = pTYPackageInfo.getVersion()) != null) {
            eventMapBuilderNewBuilder.appendParam("package_version", version);
        }
        if (pTYError != null) {
            eventMapBuilderNewBuilder.appendParam("error_code", pTYError.getCode());
            String summary = pTYError.getSummary();
            if (summary != null) {
                eventMapBuilderNewBuilder.appendParam("error_summary", summary);
            }
        }
        return eventMapBuilderNewBuilder;
    }
}
