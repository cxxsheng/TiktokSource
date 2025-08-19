package X;

import android.net.Uri;
import android.os.Bundle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cY2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020270cY2 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("open_result", 0);
            eventMapBuilderNewBuilder.appendParam("failure_reason", "schema is null or empty");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_open_schema", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.route.EnterpriseRouteUtil", "com.ss.android.ugc.aweme.enterprise.route.EnterpriseRouteUtil", "checkSchema", "(Ljava/lang/String;)Z", "0");
            return false;
        }
        if (Uri.parse(str).isHierarchical()) {
            return true;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("open_result", 0);
        eventMapBuilderNewBuilder2.appendParam("failure_reason", "schema is not hierarchical");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enterprise_open_schema", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.enterprise.route.EnterpriseRouteUtil", "com.ss.android.ugc.aweme.enterprise.route.EnterpriseRouteUtil", "checkSchema", "(Ljava/lang/String;)Z", "0");
        return false;
    }

    public static String LIZIZ(Bundle bundle, String str) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : bundle.keySet()) {
            builderBuildUpon.appendQueryParameter(str2, bundle.getString(str2));
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
