package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.01sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C513801sb {
    public static volatile int LIZ;

    public static void LIZ(String businessName, String stage, String url) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(url, "url");
        if (C353101Io.LIZ == 1) {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("business_name", businessName), TuplesKt.to("stage", stage), TuplesKt.to("url", url), TuplesKt.to("index", String.valueOf(LIZ)), TuplesKt.to("level", "20240725"), TuplesKt.to("timestamp", String.valueOf(System.currentTimeMillis())));
            LIZ++;
            if (LIZ > 1000000) {
                LIZ = 0;
            }
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.Any?, kotlin.Any?>");
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("launch_log_monitor", new JSONObject(TypeIntrinsics.asMutableMap(mapMutableMapOf)), "com.ss.android.ugc.aweme.routemonitorapi.LaunchLogMonitorHelper", "com.ss.android.ugc.aweme.routemonitorapi.LaunchLogMonitorHelper", "report", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }
}
